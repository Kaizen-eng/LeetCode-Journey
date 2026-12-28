# 🟣 LeetCode 2259 – Remove Digit From Number to Maximize Result

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-2259-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Day-509-purple?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Difficulty-Medium-yellow?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-Greedy-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-String-green?style=for-the-badge" />
</p>

## 🧩 Problem Statement

Given a string `number` representing a positive integer and a character `digit`, remove exactly one occurrence of `digit` such that the resulting number is maximized.

Return the resulting string.

**Problem Link:** [LeetCode 2259](https://leetcode.com/problems/remove-digit-from-number-to-maximize-result/)

---

## 💡 Approach: Greedy + String Traversal

Instead of generating every possible resulting number, we can make an optimal greedy decision.

**Key Observation:**

- Traverse the string from left to right.
- Whenever the current character matches `digit`, remember its index.
- If the next character is greater than `digit`, remove the current occurrence immediately.
- If no such occurrence exists, remove the last occurrence of `digit`.

Why?

Removing a digit earlier allows the larger digits that follow it to shift towards the beginning, producing a larger number.

If the next character is not greater, removing a later occurrence is at least as good.

---

## 🔍 Example Walkthrough

**Input:**
```text
number = "1231"
digit = '1'
```

Possible removals:

| Removed occurrence | Result |
|---|---|
| First '1' | 231 |
| Last '1' | 123 |

**Output:**
```text
"231"
```

---

## ⚡ Complexity Analysis

| Complexity | Value | Explanation |
|---|---|---|
| Time | O(n) | Single traversal of the string |
| Auxiliary Space | O(1) | Only an index variable is maintained |
| Output Space | O(n) | A new resulting string is constructed |

---

## 🚀 Key Takeaways

- Greedy algorithms can eliminate unnecessary comparisons.
- String traversal can solve optimization problems efficiently.
- Choosing the correct occurrence matters more than generating every possibility.
- A simple local decision can lead to a globally optimal result.

---

<p align="center">
  <b>✨ Day 509 — One Greedy Decision, Maximum Result! ✨</b>
</p>

<p align="center">
  <i>Consistency beats complexity. One problem at a time! 💜</i>
</p>
