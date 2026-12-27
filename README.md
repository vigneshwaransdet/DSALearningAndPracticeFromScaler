# DSA Learning & Practice (Java · Maven)

Structured Data Structures & Algorithms practice repository (Scaler curriculum) implemented in **Java** using **Maven**, with unit test support for both **JUnit 5** and **TestNG**.

## Project Structure

```text
DSALearningAndPracticeFromScaler/
├── pom.xml
├── src/
│   ├── main/java/
│   │   └── arrays/                # Topic-wise Java solutions
│   └── test/java/
│       └── arrays/                # Unit tests (@Test using JUnit 5 or TestNG)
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

> Currently contains `[SAMPLE] Two Sum` (`SampleTwoSum.java` + `SampleTwoSumTest.java`) to verify the Maven + JUnit 5/TestNG + GitHub + Notion workflow. It can be removed once real practice starts.
