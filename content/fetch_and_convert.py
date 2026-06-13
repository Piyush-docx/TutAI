#!/usr/bin/env python3
"""
Download NCERT textbook PDFs for Classes 1-8 and convert to Markdown using markitdown.
PDFs are saved to content/raw_pdf/, markdown to content/markdown/.
"""

import os
import time
import requests
from markitdown import MarkItDown

# NCERT PDF URL pattern:
# https://ncert.nic.in/textbook/pdf/<code>.zip  (zip of chapters)
# or direct chapter PDFs:
# https://ncert.nic.in/textbook/pdf/<code><chapter>.pdf
#
# Code format: 2-letter subject + class number
# e.g. iemh1 = Math Class 1, iehe1 = English Class 1
#
# Full book PDFs (single file per textbook) follow:
# https://ncert.nic.in/textbook/pdf/<code>0<dd>.pdf  where dd = 00 means full book

BOOKS = [
    # (class, subject_label, ncert_code, full_book_suffix)
    # Math
    ("class1", "math",    "iemh1", "101"),
    ("class2", "math",    "iemh2", "201"),
    ("class3", "math",    "iemh3", "301"),
    ("class4", "math",    "iemh4", "401"),
    ("class5", "math",    "iemh5", "501"),
    ("class6", "math",    "hemh1", "601"),
    ("class7", "math",    "hemh2", "701"),
    ("class8", "math",    "hemh3", "801"),
    # English
    ("class1", "english", "ieel1",  "101"),
    ("class2", "english", "ieel2",  "201"),
    ("class3", "english", "ieel3",  "301"),
    ("class4", "english", "ieel4",  "401"),
    ("class5", "english", "ieel5",  "501"),
    ("class6", "english", "feel1",  "601"),
    ("class7", "english", "feel2",  "701"),
    ("class8", "english", "feel3",  "801"),
    # Hindi
    ("class1", "hindi",   "iehl1",  "101"),
    ("class2", "hindi",   "iehl2",  "201"),
    ("class3", "hindi",   "iehl3",  "301"),
    ("class4", "hindi",   "iehl4",  "401"),
    ("class5", "hindi",   "iehl5",  "501"),
    ("class6", "hindi",   "fhhl1",  "601"),
    ("class7", "hindi",   "fhhl2",  "701"),
    ("class8", "hindi",   "fhhl3",  "801"),
    # EVS (Class 3-5 only)
    ("class3", "evs",     "ieev3",  "301"),
    ("class4", "evs",     "ieev4",  "401"),
    ("class5", "evs",     "ieev5",  "501"),
    # Science (Class 6-8)
    ("class6", "science", "hesc1",  "601"),
    ("class7", "science", "hesc2",  "701"),
    ("class8", "science", "hesc3",  "801"),
    # Social Science (Class 6-8)
    ("class6", "social",  "hess1",  "601"),
    ("class7", "social",  "hess2",  "701"),
    ("class8", "social",  "hess3",  "801"),
]

BASE_DIR  = os.path.dirname(os.path.abspath(__file__))
PDF_DIR   = os.path.join(BASE_DIR, "raw_pdf")
MD_DIR    = os.path.join(BASE_DIR, "markdown")

HEADERS = {
    "User-Agent": "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36"
}

def pdf_url(code: str, suffix: str) -> str:
    # NCERT full-book URL: https://ncert.nic.in/textbook/pdf/<code><suffix>.pdf
    return f"https://ncert.nic.in/textbook/pdf/{code}{suffix}.pdf"

def download_pdf(url: str, dest: str) -> bool:
    if os.path.exists(dest):
        print(f"  [skip] already exists: {os.path.basename(dest)}")
        return True
    try:
        r = requests.get(url, headers=HEADERS, timeout=60, stream=True)
        if r.status_code == 200 and "pdf" in r.headers.get("Content-Type", "").lower():
            with open(dest, "wb") as f:
                for chunk in r.iter_content(chunk_size=65536):
                    f.write(chunk)
            size_kb = os.path.getsize(dest) // 1024
            print(f"  [ok]   {os.path.basename(dest)} ({size_kb} KB)")
            return True
        else:
            print(f"  [fail] HTTP {r.status_code} — {url}")
            return False
    except Exception as e:
        print(f"  [err]  {url} — {e}")
        return False

def convert_to_md(pdf_path: str, md_path: str) -> bool:
    if os.path.exists(md_path):
        print(f"  [skip] already converted: {os.path.basename(md_path)}")
        return True
    try:
        md = MarkItDown()
        result = md.convert(pdf_path)
        with open(md_path, "w", encoding="utf-8") as f:
            f.write(result.text_content)
        size_kb = os.path.getsize(md_path) // 1024
        print(f"  [ok]   {os.path.basename(md_path)} ({size_kb} KB)")
        return True
    except Exception as e:
        print(f"  [err]  convert {os.path.basename(pdf_path)} — {e}")
        return False

def main():
    md_inst = MarkItDown()
    total = len(BOOKS)
    ok_dl = 0
    ok_cv = 0

    for i, (cls, subject, code, suffix) in enumerate(BOOKS, 1):
        name = f"{cls}_{subject}"
        print(f"\n[{i}/{total}] {name}")

        # folder per class
        pdf_class_dir = os.path.join(PDF_DIR, cls)
        md_class_dir  = os.path.join(MD_DIR,  cls)
        os.makedirs(pdf_class_dir, exist_ok=True)
        os.makedirs(md_class_dir,  exist_ok=True)

        pdf_path = os.path.join(pdf_class_dir, f"{name}.pdf")
        md_path  = os.path.join(md_class_dir,  f"{name}.md")

        url = pdf_url(code, suffix)
        print(f"  URL: {url}")

        if download_pdf(url, pdf_path):
            ok_dl += 1
            if convert_to_md(pdf_path, md_path):
                ok_cv += 1

        time.sleep(1)  # be polite to ncert.nic.in

    print(f"\n{'='*50}")
    print(f"Downloaded: {ok_dl}/{total}  |  Converted: {ok_cv}/{total}")
    print(f"Markdown files → {MD_DIR}")

if __name__ == "__main__":
    main()
