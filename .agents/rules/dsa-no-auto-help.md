# DSA Workspace Rules & Standard Prototype

## 1. Strict No-Auto-Help Rule (While Solving)
- **Do NOT automatically give hints, approaches, optimizations, or solutions** while the user is solving a DSA problem.
- **Only help when the user explicitly asks** (e.g., syntax error, hint, debugging, review, complexity check, or updating notes/GitHub).
- When focusing on Brute Force, do NOT spoil or jump to the optimized approach until the user says they are ready or have solved it.

## 2. Project Structure (Maven)
- Keep the standard Maven layout intact (`src/main/java/` + `src/test/java/`).
- Place each DSA problem and its JUnit 5 `@Test` cases together in a single self-contained file under `src/test/java/` (use `Assertions` from JUnit 5 — do not mix with TestNG).
- Do **not** nest extra `Scaler/DSA/LearningAndPractice/` folders inside `src/test/java/`.

## 3. Code Comment Standard (When Asked to Document)
- Write **separate** comment blocks for **English** and **Tanglish** (`(English):` and `(Tanglish):`).
- Include: Idea, TC, SC, Constraints, and TLE explanation (with `~10^8 ops/sec` math + thumb rule when brute force hits TLE).

## 4. Notion Hierarchy & Handwritten Notebook Prototype
Follow this exact 1-to-1 structure in Notion:
`Scaler → DSA → Learning & Practice (Java) → Module → Level → Topic → SubTopic`

- **Style:** Handwritten-notebook style for mobile (NO spreadsheet tables).
- **Problem Note Page:**
  - Path & status callout
  - Problem (in own words) + small example
  - Constraints & TLE callout box
  - Approach sections with **English** and **Tanglish** separate
  - Dry run on paper
  - Mistakes & edge cases checklist
  - Exact verbatim Java code inside a collapsed `<toggle>` block
- **Lecture Notes:**
  - Keep a separate `Lecture Notes` folder inside each topic folder.
  - Read every PDF page via `page_image` (not just raw text) so handwritten diagrams, tables, formulas, and code are accurate.
  - Rewrite cleanly into mobile-friendly Notion notes (with `<table-of-contents />`) — never blind copy-paste.
- **LeetCode:**
  - Keep a separate `LeetCode` folder inside each topic folder for verified LeetCode submissions (stats, problem, constraints, mistakes, English + Tanglish notes, and verbatim Java code toggle).

## 5. Mandatory Double-Check Before Finishing
- **GitHub / Maven:** Run `mvn test -Dtest=<ClassName>` to verify compilation and tests pass before committing/pushing.
- **Notion:** Always `notion-fetch` the updated page(s) after writing and verify:
  - Zero literal `&lt;` / `&gt;` inside `<code>` tags
  - Zero `$...$` math syntax inside headings (`#`–`####`)
  - Zero same-line `$$...$$` display math (use clean code blocks or inline text instead)
  - Verbatim match with local `.java` code inside the toggle
  - Clean links in the parent index page
