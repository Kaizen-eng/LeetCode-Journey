# 🟠 LeetCode Day 493 — Maximum Repeating Substring

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-1668-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Day-493-blueviolet?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-String-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-Dynamic%20Programming-purple?style=for-the-badge" />
</p>

## 📌 Problem Statement

Given two strings `sequence` and `word`, return the maximum integer `k` such that `word` repeated `k` times is a substring of `sequence`.

A substring is a contiguous sequence of characters within a string.

## 💡 Example

**Input:**
```text
sequence = "ababc"
word = "ab"
```

**Output:**
```text
2
```

**Explanation:**

- `"ab"` occurs in `sequence`.
- `"abab"` occurs in `sequence`.
- `"ababab"` does not occur in `sequence`.

Therefore, the maximum repeating count is `2`.

## 🚀 Approaches Implemented

| # | Approach | Technique | Time Complexity | Space Complexity |
|---|---|---|---|---|
| 1 | Repeated Concatenation | Brute Force | O(kn + k²m) | O(km) |
| 2 | Maximum-Bound Search | Reverse Brute Force | O(k(n+km)) | O(km) |
| 3 | Dynamic Programming | Bottom-Up DP | O(nm) | O(n) |
| 4 | Greedy Matching | Direct String Matching | O(n²) | O(1) |

Here:
- `n` = Length of sequence.
- `m` = Length of word.
- `k` = Maximum repetition count.

Complexities are conservative bounds assuming straightforward substring searching and slicing.

## 🧠 Key Learning

- String concatenation and substring searching.
- Java `contains()` and Python `in`.
- Java `repeat()` and Python string multiplication.
- Dynamic Programming and recurrence relations.
- Greedy string matching.
- Time and space complexity optimization.

## 📂 Repository Structure

```text
Day-493/
│
├── README.md
├── Notes.md
│
├── Solution.java
├── Solution2.java
│
├── Solution.py
└── Solution2.py
```

## 🎯 Key Takeaway

Different approaches can solve the same problem, but understanding their trade-offs helps us write better algorithms.

**Four approaches. Two languages. One problem. Continuous improvement.**

---

<p align="center">
  <b>🔥 493 Days of Consistency | One Problem at a Time! 🔥</b>
</p>

<p align="center">
  <i>Learn • Practice • Optimize • Repeat</i>
</p>
