# DSA Learning & Practice (Java · Maven)

Structured Data Structures & Algorithms practice repository (Scaler curriculum + LeetCode verification) implemented in **Java** using **Maven** and **JUnit 5**.

Follows the standard Maven layout (`src/main/java` + `src/test/java`). Each DSA problem lives in a single self-contained file under `src/test/java/` containing both the solution and its JUnit 5 `@Test` cases, with separate **English** and **Tanglish** explanation comments.

## Progress

| Module | Topic | Solved | Status |
| :--- | :--- | :---: | :--- |
| Module 1 (Intermediate 1) | [Prefix Sum](src/test/java/Module1/Intermediate1/arrays/PrefixSum/) | 5 | In Progress (Range Sum + LC #303 + Even/Odd-Indexed Sum ✅) |
| Module 1 (Intermediate 1) | Carry Forward | 0 | Upcoming |
| Module 1 (Intermediate 1) | Subarrays | 0 | Upcoming |

## Project Structure

```text
DSALearningAndPracticeFromScaler/
├── pom.xml
├── src/
│   ├── main/java/                                         # Standard Maven main source folder
│   └── test/java/
│       └── Module1/
│           └── Intermediate1/
│               └── arrays/
│                   └── PrefixSum/
│                       ├── PrefixSum_BruteForceApproach.java
│                       ├── PrefixSum_OptimizedApproach.java
│                       ├── LeetCode303_RangeSumQueryImmutable.java
│                       ├── EvenIndexedSumInRange.java
│                       └── OddIndexedSumInRange.java
└── README.md
```

## Running Tests

```bash
# Run Prefix Sum test classes
mvn test -Dtest="PrefixSum_BruteForceApproach,PrefixSum_OptimizedApproach,LeetCode303_RangeSumQueryImmutable,EvenIndexedSumInRange,OddIndexedSumInRange"
```
