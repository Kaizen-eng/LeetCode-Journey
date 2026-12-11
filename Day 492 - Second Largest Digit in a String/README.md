# 🐰 LeetCode Day 492 — Second Largest Digit in a String

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-1796-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Day-492-purple?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-String-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-HashSet-yellow?style=for-the-badge" />
</p>

## 📌 Problem Statement

Given an alphanumeric string `s`, return the **second-largest numerical digit** that appears in `s`.

The returned digit must be distinct from the largest digit.

If the second-largest distinct digit does not exist, return `-1`.

🔗 **Problem Link:** [LeetCode 1796 — Second Largest Digit in a String](https://leetcode.com/problems/second-largest-digit-in-a-string/)

## 💡 Example

**Example 1:**

Input: `s = "dfa12321afd"`

Output: `2`

Explanation: The distinct digits are `1`, `2`, and `3`. The second-largest digit is `2`.

**Example 2:**

Input: `s = "abc1111"`

Output: `-1`

Explanation: Only one distinct digit exists.

## 🧠 Approaches Implemented

### 1️⃣ HashSet + Sorting (Python)

- Extract all numerical digits.
- Store distinct digits using a Set.
- Sort them in descending order.
- Return the second element if available.

### 2️⃣ HashSet + Tracking (Java)

- Store distinct digits using a HashSet.
- Traverse the Set to identify the largest and second-largest digits.
- Return the second-largest digit.

### 3️⃣ Direct Traversal — Optimized (Java)

- Maintain two variables: `largest` and `secondLargest`.
- Update them while traversing the string.
- Avoid additional data structures.

### 4️⃣ Direct Traversal — Optimized (Python)

- Traverse the string once.
- Extract digits and update the two tracking variables.
- Handle duplicates through conditional checks.

## ⚙️ Complexity Analysis

| Approach | Time Complexity | Space Complexity |
|---|---|---|
| Python — Set + Sorting | O(n) | O(1) |
| Java — HashSet + Tracking | O(n) | O(1) |
| Java — Direct Traversal | O(n) | O(1) |
| Python — Direct Traversal | O(n) | O(1) |

*Note: Space complexity is O(1) because there are only 10 possible distinct decimal digits (0–9).*

## 🛠️ Technologies Used

- Java ☕
- Python 🐍
- String Traversal
- HashSet
- Sorting
- Conditional Logic

## 🎯 Key Takeaways

- Understanding duplicate handling.
- Working with distinct numerical elements.
- Using HashSet for uniqueness.
- Optimizing solutions through direct traversal.
- Comparing approaches across Java and Python.

---

<p align="center">
  <b>✨ Day 492 Completed! ✨</b>
  <br>
  One problem at a time, one improvement at a time! 🚀
  <br>
  <b>Consistency Builds Excellence. 💜</b>
</p>
