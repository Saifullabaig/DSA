# Data Structures and Algorithms

My Java solutions to about 390 data structures and algorithms problems, mostly from
[LeetCode](https://leetcode.com/), plus some from
[GeeksforGeeks](https://www.geeksforgeeks.org/), HackerRank, InterviewBit and Coding Ninjas.
I wrote them while working through a structured DSA course and my own practice, from 2022 to 2024.

The repo is a solution archive, not a buildable project. Each file is a standalone
answer that you can paste into the judge it came from.

## How the repo is organised

| Folder | What it contains |
| --- | --- |
| [`assignments/`](assignments) | The bulk of the work: one file per problem from course assignments and daily practice. It covers arrays, strings, linked lists, stacks and queues, trees and BSTs, heaps, graphs, backtracking, greedy, dynamic programming and a few SQL questions. The folder is flat, so search by problem name. |
| [`lectures/`](lectures) | Problems solved during lectures, grouped by the technique being taught. |
| [`mindmap/`](mindmap) | A topic-by-topic drill list. Each subfolder practises one pattern on easy and medium problems. |
| [`tests/`](tests) | Timed assessments. `tests/week-*` are weekly HackerRank-style tests and `tests/tgp/test-*` are numbered mock tests. The two files at the top of `tests/` are standalone HackerRank tests. |

## Topic index

| Topic | # problems | Folder |
| --- | ---: | --- |
| Assignments (mixed topics) | 267 | [`assignments/`](assignments) |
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
| **Total** | **390** | |

The same problem sometimes appears in more than one section, for example once as a drill
and again as an assignment. Each copy is the solution I wrote at that point.

## Conventions

- **File name = problem slug.** `two-sum.java` is
  `https://leetcode.com/problems/two-sum/`. Problems from other sites use their own slug,
  and many of those files end with a comment linking to the original problem.
- **Class name.** LeetCode answers use the judge's required `class Solution` (or the design
  class, such as `LRUCache` or `MinStack`). GeeksforGeeks answers often keep the site's
  driver code.
- **No packages or build files.** Many files declare the same class name, so the tree does
  not compile as one project. This is expected.
- **Alternative approaches** to the same problem get a suffix, for example
  `merge-k-sorted-lists-1.java` / `-2.java` or
  `longest-substring-without-repeating-characters-hashmap.java`. A numeric suffix can also
  be part of the real slug (`house-robber-2`, `n-queens-2`), so check the problem title.
- **SQL** answers (MySQL) use the `.sql` extension.
- Names are lowercase kebab-case throughout.

## How to use it

1. Find a problem by name, using GitHub's file finder (press `t`) or
   `find . -name '*rotting-oranges*'`.
2. Open the problem on the judge using the slug in the file name.
3. Paste the file into the editor and submit.

To run a single file locally with JDK 11 or later:

```bash
java assignments/two-sum.java   # only works for files that have a main method
```

Most LeetCode-style files have no `main`, so add a small driver or use the judge.

## License

[MIT](LICENSE). Copyright for the problem statements stays with the sites that published
them. This repo only contains my solutions.
