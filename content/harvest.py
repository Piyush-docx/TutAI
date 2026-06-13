#!/usr/bin/env python3
"""
DIKSHA NCERT Content Harvester
--------------------------------
1. Searches DIKSHA for NCERT English-medium eTextbooks (Classes 1-8)
2. Reads full metadata (gets artifactUrl = direct PDF link)
3. Downloads PDFs  →  content/raw_pdf/<class>/<subject>/<chapter>.pdf
4. Converts PDFs   →  content/markdown/<class>/<subject>/<chapter>.md
"""

import os, re, time, json, requests
from markitdown import MarkItDown

# Regional language suffixes that appear in chapter names — skip these
REGIONAL_SUFFIXES = re.compile(
    r'\((Bodo|Gujarati|Konkani|Maithili|Sindhi|Urdu|Tamil|Telugu|Kannada|Malayalam|'
    r'Odia|Bengali|Punjabi|Marathi|Assamese|Manipuri|Sanskrit|Nepali|Kashmiri)\)\s*$',
    re.IGNORECASE
)

# ── Config ────────────────────────────────────────────────────────────────────
BASE_DIR   = os.path.dirname(os.path.abspath(__file__))
PDF_DIR    = os.path.join(BASE_DIR, "raw_pdf")
MD_DIR     = os.path.join(BASE_DIR, "markdown")
MANIFEST   = os.path.join(BASE_DIR, "manifest.json")

SEARCH_URL = "https://diksha.gov.in/api/content/v1/search"
READ_URL   = "https://diksha.gov.in/api/content/v1/read"

HEADERS = {
    "User-Agent": "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36",
    "Content-Type": "application/json",
    "Accept": "application/json",
}

CLASSES   = [f"Class {i}" for i in range(1, 9)]
SUBJECTS  = ["Mathematics", "English", "Hindi", "Science", "Social Science", "EVS"]

# Map subject → folder slug
SUBJECT_SLUG = {
    "Mathematics":    "math",
    "English":        "english",
    "Hindi":          "hindi",
    "Science":        "science",
    "Social Science": "social",
    "EVS":            "evs",
}

# ── Helpers ───────────────────────────────────────────────────────────────────

def safe_filename(name: str) -> str:
    return "".join(c if c.isalnum() or c in "-_ " else "_" for c in name).strip().replace(" ", "_")[:80]

def search_chapters(grade: str, subject: str) -> list:
    """Return list of content items (chapters) for a given grade+subject."""
    payload = {
        "request": {
            "filters": {
                "primaryCategory": ["eTextbook"],
                "board": ["NCERT"],
                "medium": ["English"],
                "gradeLevel": [grade],
                "subject": [subject],
                "language": ["English"],
            },
            "limit": 100,
            "fields": ["identifier", "name", "subject", "gradeLevel", "mimeType",
                       "artifactUrl", "downloadUrl", "language", "medium"],
        }
    }
    try:
        r = requests.post(SEARCH_URL, headers=HEADERS, json=payload, timeout=20)
        r.raise_for_status()
        items = r.json().get("result", {}).get("content", [])
        # Filter out regional language editions — their names end with (LanguageName)
        filtered = [i for i in items if not REGIONAL_SUFFIXES.search(i.get("name", ""))]

        # Deduplicate: if a "Chapter N- Title" exists, drop the bare "Title" duplicate.
        # Build a set of normalised titles from chapter-prefixed names.
        chapter_titles = set()
        for i in filtered:
            m = re.match(r'^Chapter\s+\d+[-.\s]+(.+)$', i.get("name",""), re.IGNORECASE)
            if m:
                chapter_titles.add(m.group(1).strip().lower())

        deduped = []
        for i in filtered:
            name = i.get("name","")
            is_chapter_prefixed = bool(re.match(r'^Chapter\s+\d+', name, re.IGNORECASE))
            bare_title = name.strip().lower()
            # Keep if it's chapter-prefixed, OR if its bare title isn't covered by a chapter-prefixed entry
            if is_chapter_prefixed or bare_title not in chapter_titles:
                deduped.append(i)

        return deduped
    except Exception as e:
        print(f"    [search error] {grade} {subject}: {e}")
        return []

def read_metadata(identifier: str) -> dict:
    """Fetch full metadata for one content item to get artifactUrl."""
    try:
        r = requests.get(f"{READ_URL}/{identifier}", headers=HEADERS, timeout=15)
        r.raise_for_status()
        return r.json().get("result", {}).get("content", {})
    except Exception as e:
        print(f"    [read error] {identifier}: {e}")
        return {}

def download_file(url: str, dest: str) -> bool:
    if os.path.exists(dest) and os.path.getsize(dest) > 1024:
        return True  # already downloaded
    try:
        r = requests.get(url, headers={"User-Agent": HEADERS["User-Agent"]}, timeout=60, stream=True)
        if r.status_code == 200:
            with open(dest, "wb") as f:
                for chunk in r.iter_content(65536):
                    f.write(chunk)
            return os.path.getsize(dest) > 1024
        print(f"    [http {r.status_code}] {url}")
        return False
    except Exception as e:
        print(f"    [dl error] {e}")
        return False

def convert_pdf(pdf_path: str, md_path: str) -> bool:
    if os.path.exists(md_path) and os.path.getsize(md_path) > 100:
        return True
    try:
        import warnings, logging
        logging.getLogger("pdfminer").setLevel(logging.ERROR)
        warnings.filterwarnings("ignore")
        result = MarkItDown().convert(pdf_path)
        with open(md_path, "w", encoding="utf-8") as f:
            f.write(result.text_content)
        return True
    except Exception as e:
        print(f"    [convert error] {e}")
        return False

# ── Main ──────────────────────────────────────────────────────────────────────

def main():
    md_engine = MarkItDown()
    manifest  = []
    total_dl  = 0
    total_cv  = 0

    for grade in CLASSES:
        grade_slug = grade.lower().replace(" ", "")  # "class1"

        for subject in SUBJECTS:
            subj_slug = SUBJECT_SLUG.get(subject, subject.lower())

            chapters = search_chapters(grade, subject)
            if not chapters:
                continue

            print(f"\n[{grade}] {subject} → {len(chapters)} chapters found")

            pdf_dir = os.path.join(PDF_DIR, grade_slug, subj_slug)
            md_dir  = os.path.join(MD_DIR,  grade_slug, subj_slug)
            os.makedirs(pdf_dir, exist_ok=True)
            os.makedirs(md_dir,  exist_ok=True)

            for ch in chapters:
                ch_name = ch.get("name", "unknown")
                ch_id   = ch.get("identifier", "")
                mime    = ch.get("mimeType", "")

                # Only process PDFs
                if "pdf" not in mime.lower():
                    # Try reading full metadata — sometimes mimeType missing in search
                    meta = read_metadata(ch_id)
                    mime = meta.get("mimeType", "")
                    if "pdf" not in mime.lower():
                        print(f"  [skip non-pdf] {ch_name} ({mime})")
                        continue
                    artifact_url = meta.get("artifactUrl") or meta.get("downloadUrl", "")
                else:
                    artifact_url = ch.get("artifactUrl") or ch.get("downloadUrl", "")

                if not artifact_url:
                    # Fetch full metadata to get url
                    meta = read_metadata(ch_id)
                    artifact_url = meta.get("artifactUrl") or meta.get("downloadUrl", "")

                if not artifact_url:
                    print(f"  [no url] {ch_name}")
                    continue

                fname    = safe_filename(ch_name)
                pdf_path = os.path.join(pdf_dir, f"{fname}.pdf")
                md_path  = os.path.join(md_dir,  f"{fname}.md")

                # Download
                print(f"  ↓ {ch_name}", end=" ", flush=True)
                dl_ok = download_file(artifact_url, pdf_path)
                if dl_ok:
                    total_dl += 1
                    print("✓ pdf", end=" ", flush=True)
                else:
                    print("✗ pdf")
                    continue

                # Convert
                cv_ok = convert_pdf(pdf_path, md_path)
                if cv_ok:
                    total_cv += 1
                    print("✓ md")
                else:
                    print("✗ md")

                manifest.append({
                    "class":    grade,
                    "subject":  subject,
                    "chapter":  ch_name,
                    "id":       ch_id,
                    "pdf":      os.path.relpath(pdf_path, BASE_DIR),
                    "markdown": os.path.relpath(md_path,  BASE_DIR),
                    "source":   artifact_url,
                })

                time.sleep(0.5)

    # Save manifest
    with open(MANIFEST, "w", encoding="utf-8") as f:
        json.dump({"total": len(manifest), "entries": manifest}, f, indent=2, ensure_ascii=False)

    print(f"\n{'='*55}")
    print(f"Downloaded : {total_dl}")
    print(f"Converted  : {total_cv}")
    print(f"Manifest   : {MANIFEST}")
    print(f"Markdown   : {MD_DIR}")

if __name__ == "__main__":
    main()
