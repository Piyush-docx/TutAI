#!/usr/bin/env python3
"""
Convert markdown content to concept-based JSON format.
This script helps migrate Class 1-5 image-heavy content to text-based concepts.
"""

import json
import re
import sys
from pathlib import Path
from typing import List, Dict, Any

class MarkdownToConceptConverter:
    """Convert markdown curriculum to semantic concept format."""

    def __init__(self, class_num: int, subject: str):
        self.class_num = class_num
        self.subject = subject
        self.concept_counter = 0

    def extract_chapter_info(self, filepath: str) -> Dict[str, Any]:
        """Extract chapter number and title from filename."""
        filename = Path(filepath).stem
        # Expected: "Chapter_6-_Time" or "Chapter_12-_Money"
        match = re.match(r'Chapter_(\d+)[_\-]+(.+)', filename)
        if match:
            chapter_num, title = match.groups()
            return {
                "chapter_number": int(chapter_num),
                "title": title.replace('_', ' ').strip()
            }
        return {"chapter_number": 0, "title": "Unknown"}

    def clean_text(self, text: str) -> str:
        """Clean extracted text from markdown."""
        # Remove table formatting
        text = re.sub(r'\|[-\s]+\|', '', text)
        text = re.sub(r'\|', ' ', text)
        # Remove excessive underscores (worksheet blanks)
        text = re.sub(r'_{5,}', '[blank]', text)
        # Remove extra whitespace
        text = ' '.join(text.split())
        return text.strip()

    def create_concept_template(self, concept_id: str, title: str,
                               explanation: str, chapter_num: int) -> Dict[str, Any]:
        """Create a concept template to be filled in."""
        return {
            "id": concept_id,
            "title": title,
            "difficulty": "easy",  # To be updated based on analysis
            "age_group": f"{5 + self.class_num}-{6 + self.class_num}",
            "explanation": explanation,
            "examples": [
                {
                    "type": "real_world",
                    "text": "[Add real-world example]",
                    "key_concept": "[Identify key concept]"
                }
            ],
            "learning_objectives": [
                "[Add learning objective]"
            ],
            "practice_exercises": [
                {
                    "type": "classification",
                    "question": "[Add practice question]",
                    "answer": "[Expected answer]",
                    "explanation": "[Why this is correct]"
                }
            ],
            "common_misconceptions": [],
            "related_concepts": [],
            "vocabulary": [
                {
                    "term": "[Key term]",
                    "definition": "[Student-friendly definition]"
                }
            ]
        }

    def markdown_to_concepts(self, markdown_content: str, chapter_info: Dict[str, Any]) -> Dict[str, Any]:
        """
        Convert markdown content to concepts structure.

        This is a template-based approach that creates structured concepts
        ready for manual enrichment with examples and exercises.
        """
        self.concept_counter += 1
        concept_id = f"{self.subject.lower()}_{self.class_num:02d}_{chapter_info['chapter_number']:02d}_{self.concept_counter:03d}"

        # Extract first meaningful text as basis for concept
        lines = [line.strip() for line in markdown_content.split('\n') if line.strip()]
        explanation = self.clean_text(' '.join(lines[:10]))  # First 10 lines

        concept = self.create_concept_template(
            concept_id,
            chapter_info['title'],
            explanation[:200] + "...",  # Truncate for template
            chapter_info['chapter_number']
        )

        return concept

    def create_chapter_json(self, markdown_content: str, chapter_info: Dict[str, Any]) -> Dict[str, Any]:
        """Create full chapter JSON structure."""
        chapter_json = {
            "metadata": {
                "class": self.class_num,
                "subject": self.subject,
                "chapter": chapter_info['title'],
                "chapter_number": chapter_info['chapter_number'],
                "curriculum": "NCERT 2024",
                "grade_level": f"Class {self.class_num}",
                "content_format_version": "1.0"
            },
            "concepts": [
                self.markdown_to_concepts(markdown_content, chapter_info)
            ],
            "assessment": {
                "learning_outcomes": [
                    f"Student can understand and apply concepts from {chapter_info['title']}"
                ],
                "difficulty_progression": ["easy", "medium", "hard"],
                "time_on_topic": "20-30 minutes",
                "status": "TEMPLATE - Needs enrichment with examples and exercises"
            }
        }
        return chapter_json


def main():
    """Process markdown files and convert to concept JSON."""
    if len(sys.argv) < 3:
        print("Usage: python markdown_to_concepts.py <class_num> <markdown_file> [output_dir]")
        print("Example: python markdown_to_concepts.py 1 Chapter_6_Time.md ./concepts/")
        sys.exit(1)

    class_num = int(sys.argv[1])
    markdown_file = sys.argv[2]
    output_dir = sys.argv[3] if len(sys.argv) > 3 else "./concepts/"

    # Read markdown
    try:
        with open(markdown_file, 'r', encoding='utf-8') as f:
            content = f.read()
    except FileNotFoundError:
        print(f"Error: File {markdown_file} not found")
        sys.exit(1)

    # Determine subject from path
    subject = "Math" if "/math/" in markdown_file.lower() else "English"

    # Convert
    converter = MarkdownToConceptConverter(class_num, subject)
    chapter_info = converter.extract_chapter_info(markdown_file)
    concept_json = converter.create_chapter_json(content, chapter_info)

    # Output
    Path(output_dir).mkdir(parents=True, exist_ok=True)
    output_file = Path(output_dir) / f"Class_{class_num}_{chapter_info['title']}.json"

    with open(output_file, 'w', encoding='utf-8') as f:
        json.dump(concept_json, f, indent=2, ensure_ascii=False)

    print(f"✓ Converted: {markdown_file}")
    print(f"✓ Output: {output_file}")
    print(f"✓ Status: TEMPLATE - Enrich with examples, exercises, and vocabulary")


if __name__ == "__main__":
    main()
