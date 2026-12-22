# Data Structures and Algorithms

<picture><source media="(prefers-color-scheme: dark)" srcset=".github/assets/banner-dark.svg"><img src=".github/assets/banner-light.svg" width="100%" alt="Problems in the five largest topic folders, one block each. Graphs has by far the most, followed by stacks, binary search, sorting and bit manipulation."></picture>

About 390 problems I've solved in Java, mostly LeetCode with some GeeksforGeeks, HackerRank, InterviewBit and Coding Ninjas, each with a short note on the approach and its complexity.

Java · mostly LeetCode · MIT license

## How I practise

I wrote these between 2022 and 2024, first while working through a structured DSA course and then as my own daily practice. The routine was simple: learn a technique in a lecture, drill it on a run of easy and medium problems until the pattern felt obvious, then mix it back in with everything else in the assignments and timed tests.

Later I went back through every file and added a header that says, in a few lines, what the idea is and what it costs. Writing the approach out in plain words is the part that actually made things stick, and it means I can skim the repo before an interview instead of re-reading code.

This is a solution archive, not a buildable project. Each file is a standalone answer you can paste into the judge it came from.

On every push, [a small script](scripts/CheckSyntax.java) checks that every Java file parses. It doesn't check that they pass the judge.

## What every file looks like

Every solution starts with (or, for GeeksforGeeks files that keep the site's driver code, contains) a header like this:

```java
/**
 * Problem: Two Sum (https://leetcode.com/problems/two-sum/)
 * Approach: One pass with a value -> index map: for each number, check whether its complement
 *           target - nums[i] was already seen; if so return both indices, otherwise store the
 *           current number.
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public int[] twoSum(int[] nums, int target) {
        // ...
    }
}
```

The `Problem:` line links to the original wherever one exists. When I solved a problem more than one way, the header says which approach each file or class takes.

## Topic index

| Topic | Problems | Folder |
| --- | ---: | --- |
| Assignments (mixed topics) | 266 | [`assignments/`](assignments) |
| Graphs (BFS/DFS, topo sort, shortest paths, MST, DSU) | 36 | [`lectures/graphs/`](lectures/graphs) |
| Bit manipulation | 7 | [`lectures/bit-wise/`](lectures/bit-wise) |
| Common patterns (two pointers, sliding window, prefix XOR) | 5 | [`lectures/patterns/`](lectures/patterns) |
| Binary search (lectures) | 3 | [`lectures/binary-search/`](lectures/binary-search) |
| Arrays (lectures) | 2 | [`lectures/arrays/`](lectures/arrays) |
| Stacks and monotonic stacks | 13 | [`mindmap/stacks/`](mindmap/stacks) |
| Sorting | 7 | [`mindmap/arrays/sorting/`](mindmap/arrays/sorting) |
| Binary search (drills) | 6 | [`mindmap/arrays/binary-search/`](mindmap/arrays/binary-search) |
| Hashing | 6 | [`mindmap/arrays/hashing/`](mindmap/arrays/hashing) |
| Simple array manipulation | 5 | [`mindmap/arrays/simple-array/`](mindmap/arrays/simple-array) |
| Prefix sums | 4 | [`mindmap/arrays/prefix-sum/`](mindmap/arrays/prefix-sum) |
| Strings | 2 | [`mindmap/strings/`](mindmap/strings) |
| Mock tests | 21 | [`tests/tgp/`](tests/tgp) |
| Weekly and HackerRank tests | 6 | [`tests/`](tests) |
| **Total** | **389** | |

The assignments folder is the bulk of the work and covers arrays, strings, linked lists, stacks and queues, trees and BSTs, heaps, graphs, backtracking, greedy, dynamic programming and two SQL questions. It also has my notes from a [time complexity quiz](assignments/time-complexity.md), which I don't count as a problem. A handful of problems show up in two places (say, once as a drill and again as an assignment). I kept both, since each is what I wrote at that point.

## A few I'd point you to

If you only open five files, make it these:

| Problem | Technique | Complexity |
| --- | --- | --- |
| [LRU Cache](assignments/lru-cache.java) | Hash map plus doubly linked list with sentinel nodes | O(1) per operation |
| [Sliding Window Maximum](assignments/sliding-window-maximum.java) | Monotonic deque of indices | O(n) |
| [Find Median from Data Stream](assignments/find-median-from-data-stream.java) | Two heaps, one per half | O(log n) per insert |
| [Accounts Merge](lectures/graphs/accounts-merge.java) | Disjoint set union over accounts | about O(N log N) |
| [Sudoku Solver](assignments/sudoku-solver.java) | Backtracking with row, column and box checks | exponential worst case |

## How the repo is organised

| Folder | What's in it |
| --- | --- |
| [`assignments/`](assignments) | One file per problem from course assignments and daily practice. The folder is flat, so search by name. |
| [`lectures/`](lectures) | Problems solved in lectures, grouped by the technique being taught. |
| [`mindmap/`](mindmap) | A topic-by-topic drill list. Each subfolder practises one pattern on easy and medium problems. |
| [`tests/`](tests) | Timed assessments: `tests/week-*` are weekly HackerRank-style tests, `tests/tgp/test-*` are numbered mock tests, and the two files at the top level are standalone HackerRank tests. |

## Finding a problem

File names are the problem's slug in lowercase kebab-case, so `two-sum.java` is `https://leetcode.com/problems/two-sum/`.

1. On GitHub, press `t` and type part of the name. Locally:

   ```bash
   find . -name '*rotting-oranges*'
   ```

2. To browse by technique instead, search the headers. For example, every solution that uses a monotonic stack or deque:

   ```bash
   grep -rl "Approach:.*[Mm]onotonic" .
   ```

3. Open the problem on the judge from the `Problem:` link and paste the file in.

A few naming quirks:

- **Alternative approaches** get a suffix, like `merge-k-sorted-lists-1.java` and `-2.java`, or `longest-substring-without-repeating-characters-hashmap.java`. A number can also be part of the real slug (`house-robber-2`, `n-queens-2`), so check the title in the header.
- **Class names** follow the judge. LeetCode files use `class Solution` (or the design class, such as `LRUCache` or `MinStack`). GeeksforGeeks files often keep the site's driver code. Two files hold a second version under its own name (`SolutionBfs`, `SolutionRecursive`), so rename that class to `Solution` to submit it.
- **SQL** answers (MySQL) use the `.sql` extension.
- **No packages or build files.** Plenty of files declare the same class name, so the tree doesn't compile as one project. That's expected.

## Running one locally

32 files keep a `main` method (mostly GeeksforGeeks driver code). In 24 of them it's in the first class, so they run directly with JDK 11 or later by feeding the judge's input format on stdin:

```bash
printf '1\n3\n4\n1 2 3\n4 5 1\n' | java assignments/knapsack.java   # prints 3
```

The other 8 (mostly HackerRank) declare a helper class first, so copy the file to a name that matches its main class and compile it with `javac`. Most LeetCode-style files have no `main`, so either add a small driver or just use the judge.

## License

[MIT](LICENSE). The problem statements belong to the sites that published them. This repo only has my solutions.
