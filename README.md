# LeetCode Java Solutions

**428 accepted solutions: 321 Medium, 103 Hard, and 4 Easy.**

Accepted Java submissions recovered from the December 3–4, 2026 practice sessions, organized as a Java 17 Maven project.

## Browse

- [Problem index](INDEX.md): problem number, topic module, original source, and accepted submission link.
- [Manifest](manifest.json): entry classes, source paths, submission evidence, and SHA-256 hashes.
- `submissions/`: untouched Java source as displayed by LeetCode's accepted-submission view.
- Topic modules: compilable versions with a separate package for each problem, such as `io.github.xplore.leetcode.p0752`.

## Modules

| Module | Focus |
|---|---|
| `arrays-strings` | Arrays, strings, scanning, sorting, and greedy algorithms |
| `dynamic-programming` | Dynamic programming and related state-space problems |
| `graphs` | Graphs, connectivity, shortest paths, and grid traversal |
| `trees` | Binary trees, BSTs, tries, and tree traversal |
| `linked-lists` | Linked-list algorithms |
| `data-structures` | Stateful designs, iterators, calendars, and randomized structures |
| `math-search` | Math, bit manipulation, binary search, and combinatorial search |

Each problem belongs to one primary module; many problems naturally span several topics.

## Build and verify

Requires JDK 17+ and Maven. Import the root `pom.xml` in IntelliJ IDEA, Eclipse, or VS Code.

```sh
mvn verify
# Build just one module and its dependencies:
mvn -pl graphs -am verify
```

For source-integrity checks, compilation of every solution, and dependency-free regression tests, use Python 3 with your JDK:

```sh
python3 tools/verify.py
```

GitHub Actions runs both commands on pushes and pull requests.

## Use a solution

```java
import io.github.xplore.leetcode.p0752.Solution;

int moves = new Solution().openLock(new String[]{"8888"}, "0009");
// moves == 1
```

LeetCode signatures and algorithms are preserved. Buildable copies add a package declaration and imports and expose the entry class publicly. Problems using LeetCode-provided types include local equivalents in their own packages. These types intentionally remain independent because different problems define incompatible `Node` structures.

`SolBase.rand7()` uses Java's random-number generator as a local substitute for the judge-provided API. The accepted solution using that API is unchanged.

## Provenance and regeneration

The `export/` checkpoint files contain recovered source and submission metadata. Run `python3 tools/build_project.py` to regenerate the modules, manifest, and index. Original source hashes are verified by `tools/verify.py`.

The accepted status records LeetCode's judge result for each original submission. Local regression checks cover selected algorithms and integration edge cases; they do not reproduce LeetCode's private test suite.

Problem statements and editorials are not included; use the LeetCode links in the index.
