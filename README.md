# DSA Learning & Practice (Java · Maven)

Structured Data Structures & Algorithms practice repository (Scaler curriculum) implemented in **Java** using **Maven**, with unit test support for both **JUnit 5** and **TestNG**.

Follows the standard Maven layout (`src/main/java` + `src/test/java`). Each DSA problem lives in a single self-contained file under `src/test/java/` containing both the solution and its `@Test` cases.

## Project Structure

```text
DSALearningAndPracticeFromScaler/
├── pom.xml
├── src/
│   ├── main/java/                 # Standard Maven main source folder
│   └── test/java/
│       └── arrays/
│           └── SampleTwoSumTest.java   # Solution + @Test cases in one file
└── README.md
```

### Planned Topic Packages
- `arrays` — Intro & Arrays
- `hashing` — Hashing
- `twopointers` — Two Pointers & Sliding Window
- `recursion` — Recursion & Backtracking
- `sorting` — Sorting & Binary Search
- `linkedlist` — Linked List
- `stackqueue` — Stack & Queue
- `trees` — Trees & Heaps
- `graphs` — Graphs
- `dp` — Dynamic Programming

## Running Tests

```bash
mvn test
```

> Currently contains `[SAMPLE] Two Sum` (`SampleTwoSumTest.java`) to verify the Maven + JUnit 5/TestNG + GitHub + Notion workflow. It can be removed once real practice starts.
