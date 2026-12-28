# DSA Learning & Practice (Java · Maven)

Structured Data Structures & Algorithms practice repository (Scaler curriculum) implemented in **Java** using **Maven** and **JUnit 5**.

Follows the standard Maven layout (`src/main/java` + `src/test/java`). Each DSA problem lives in a single self-contained file under `src/test/java/` containing both the solution and its JUnit 5 `@Test` cases, with separate **English** and **Tanglish** explanation comments.

## Progress

| Module | Topic | Solved | Status |
| :--- | :--- | :---: | :--- |
| Module 1 (Intermediate 1) | [Prefix Sum](src/test/java/Module1/Intermediate1/arrays/PrefixSum/) | 1 | In Progress (Brute Force done) |
| Module 1 (Intermediate 1) | Carry Forward | 0 | Upcoming |
| Module 1 (Intermediate 1) | Subarrays | 0 | Upcoming |

## Project Structure

```text
DSALearningAndPracticeFromScaler/
├── pom.xml
├── src/
│   ├── main/java/                         # Standard Maven main source folder
│   └── test/java/
│       └── Module1/
│           └── Intermediate1/
│               └── arrays/
│                   └── PrefixSum/
│                       └── PrefixSum.java # Solution + JUnit 5 @Test cases
└── README.md
```

## Running Tests

```bash
# Run a specific problem's tests
mvn test -Dtest=PrefixSum
```
