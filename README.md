# Java Algorithms

A collection of algorithms in Java: classic exercises, LeetCode solutions and timed katas, each one covered by unit tests.

**Stack:** Java 21 · Maven (via wrapper) · JUnit 6 (Jupiter API) · AssertJ

## Structure

```
src/main/java/fotistsiou/java/algorithms/
├── classics/    classic exercises, one package each
├── leetcode/    LeetCode solutions, one package per pattern
│   └── <pattern>/p<4-digit number>_<name>/
└── katas/       self-made timed Java exercises
src/test/java/…  same structure, one <ClassName>Test per class
```

## Running the tests

```bash
./mvnw test          # macOS / Linux / Git Bash
mvnw.cmd test        # Windows cmd / PowerShell
```

No local Maven installation is needed: the wrapper downloads the Maven version pinned in `.mvn/wrapper/maven-wrapper.properties`. You only need a JDK 21.

## Conventions (LeetCode)

- **One package per pattern:** `arrayshashing`, `twopointers`, `slidingwindow`, `stack`, `binarysearch`, …
- **One package per problem:** `p<number>_<name>`, e.g. `p0001_twosum`.
- **One class per approach**, named after the approach:
  - Solve session → first working solution, e.g. `TwoSumBruteForce`
  - Improve session → optimized solution, e.g. `TwoSumHashMap`
- **Header comment in every solution:** title, link, pattern, Big-O (time / space), date, session.
- Progress is tracked in the [LeetCode Log](https://claude.ai/artifact/AgKbDJD9fChCT2ghVFrd2x).

## Classics

| Exercise | Entry point |
|---|---|
| Chinese Remainder Theorem | `ChineseRemainderTheorem.age(r3, r5, r7)` |
| Factorial Number | `FactorialNumber.factorial(n)` |
| Fibonacci Number (memoization) | `FibonacciNumber.fibonacci(n)` |
| Heron Triangle Area | `new HeronTriangleArea(a, b, c).getArea()` |
| Integer Bounds | `IntegerBounds.maxInt()`, `minInt()`, `describe(input)` |
| Perfect Square | `PerfectSquare.nextPerfectSquare(n)` |
| Prime Numbers (n-th prime) | `HundredthPrime.nthPrime(n)` |
| Reverse Array | `ReverseArray.reverseElements(matrix)` |
| Symmetric Matrix | `SymmetricMatrix.isSymmetric(matrix)` |

Each class still has its original `main()`, which calls the method above.

## LeetCode

| # | Problem | Pattern | Approaches |
|---|---|---|---|
| 1 | [Two Sum](https://leetcode.com/problems/two-sum/) | Arrays & Hashing | `TwoSumBruteForce` — O(n²) / O(1) |
