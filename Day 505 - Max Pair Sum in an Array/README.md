# 🚀 LeetCode Day 505 — 2815. Max Pair Sum in an Array

\<p align="center">
      \<img src="[https://img.shields.io/badge/LeetCode-2815-orange?style=for-the-badge&logo=leetcode](https://img.shields.io/badge/LeetCode-2815-orange?style=for-the-badge\&logo=leetcode)" />
      \<img src="[https://img.shields.io/badge/Day-505-purple?style=for-the-badge](https://img.shields.io/badge/Day-505-purple?style=for-the-badge)" />
      \<img src="[https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge](https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge)" />
      \<img src="[https://img.shields.io/badge/Topic-Greedy-blue?style=for-the-badge](https://img.shields.io/badge/Topic-Greedy-blue?style=for-the-badge)" />
      \<img src="[https://img.shields.io/badge/Topic-Array-informational?style=for-the-badge](https://img.shields.io/badge/Topic-Array-informational?style=for-the-badge)" />
      \<img src="[https://img.shields.io/badge/Topic-Digit%20Manipulation-orange?style=for-the-badge](https://img.shields.io/badge/Topic-Digit%20Manipulation-orange?style=for-the-badge)" /> 
\</p>

## 📌 Problem Statement

Given an integer array `nums`, find the maximum sum of a pair of numbers such that the largest digit in both numbers is equal.

Return the maximum possible pair sum, or `-1` if no valid pair exists.

🔗 **LeetCode:** [2815. Max Pair Sum in an Array](https://leetcode.com/problems/max-pair-sum-in-an-array/)

---

## 💡 Approach: Greedy + Digit Extraction

The key observation is that we only need to remember the **largest number for each possible maximum digit**.

Since a digit can only range from `0` to `9`, we can efficiently maintain these values using a fixed-size array of length 10.

### ⚙️ Algorithm

1. Initialize an array `maxValues` of size 10 with `-1`.
2. Traverse every number in `nums`.
3. Extract its largest digit using modulo and division.
4. Check whether a previous number with the same largest digit exists.
5. If it exists, calculate the pair sum and update the maximum answer.
6. Update the stored maximum number for that digit.
7. Return the answer.

### 🔍 Example

**Input:**

```text
nums = [51, 71, 17, 24, 42]
```

| Number | Largest Digit |
| ------ | ------------: |
| 51     |             5 |
| 71     |             7 |
| 17     |             7 |
| 24     |             4 |
| 42     |             4 |

Valid pairs:

- `71 + 17 = 88`
- `24 + 42 = 66`

**Output: `88`**

---

## 🧠 Complexity Analysis

Let `n` be the number of elements and `d` be the maximum number of digits in an element.

| Complexity | Value    | Explanation                                   |
| ---------- | -------- | --------------------------------------------- |
| Time       | O(n × d) | Extracting the largest digit for every number |
| Space      | O(1)     | Fixed-size array containing 10 elements       |

---

## 💻 Implementations

- `Solution.java` — Java implementation using Greedy + Digit Extraction.
- `Solution.py` — Python implementation using Greedy + Digit Extraction.

---

## 🎯 Key Takeaway

Instead of maintaining every number belonging to a particular digit group, storing only the largest number in each group is sufficient to maximize the pair sum.

**Small optimization, big impact!**

---

\<p align="center">
&#x20; \<b>🔥 505 Days of Consistency. One Problem at a Time. 🔥\</b>
\</p>

\<p align="center">
&#x20; \<i>Learn. Practice. Optimize. Repeat.\</i> 💻🚀
\</p>
