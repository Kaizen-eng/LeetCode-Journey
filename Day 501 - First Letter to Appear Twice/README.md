# 🚀 LeetCode Day 501 — 2351. First Letter to Appear Twice

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-2351-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-String-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-Hashing-purple?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Day-501-ff69b4?style=for-the-badge" />
</p>

## 📌 Problem Statement

Given a string `s` consisting of lowercase English letters, return the **first letter to appear twice**.

A character appears twice before another character if its second occurrence comes first.

**Example:**

```text
Input:  s = "abccbaacz"
Output: "c"
```

**Explanation:** The character `'c'` is the first character whose second occurrence is encountered while traversing the string from left to right.

## 💡 Approach 1 — Brute Force

### Intuition

For every character, compare it with all previously encountered characters.

- Traverse the string using an outer loop.
- Check previous characters using an inner loop.
- If a match is found, immediately return that character.

### Complexity Analysis

| Complexity | Value |
|---|---|
| Time | O(n²) |
| Space | O(1) |

## ⚡ Approach 2 — Hashing (Optimized)

### Intuition

Instead of repeatedly searching previous characters, maintain a set of encountered characters.

1. Initialize an empty set called `seen`.
2. Traverse the string from left to right.
3. If the current character already exists in `seen`, return it.
4. Otherwise, add the character to the set.

### Complexity Analysis

| Complexity | Value |
|---|---|
| Time | O(n) average |
| Space | O(1) |

**Why O(1) space?**

The input contains only lowercase English letters, meaning the set can store at most 26 distinct characters.

## ☕ Java Optimization — Boolean Array

Java uses a Boolean array of size 26.

Each character maps to an index using:

```java
int index = ch - 'a';
```

If `seen[index]` is already `true`, the repeated character has been found.

This eliminates hashing overhead and provides constant-time array access.

## 🐍 Python Optimization — Hash Set

Python uses a built-in set to track previously encountered characters.

Set membership checking takes O(1) average time.

## 📊 Approach Comparison

| Feature | Brute Force | Optimized |
|---|---|---|
| Technique | Nested Loops | Hashing |
| Time | O(n²) | O(n) average |
| Auxiliary Space | O(1) | O(1) |
| Traversals | Repeated comparisons | Single pass |

## 🧪 Test Cases

| Input | Expected Output |
|---|---|
| `"abccbaacz"` | `"c"` |
| `"abcdd"` | `"d"` |
| `"aabbcc"` | `"a"` |
| `"zxyzz"` | `"z"` |

## 🎯 Key Takeaways

- Understand how to identify the earliest second occurrence.
- Use hashing to eliminate unnecessary comparisons.
- Leverage fixed character ranges with arrays.
- Recognize when a theoretically variable data structure has constant-bounded space.

## 🏆 Day 501 Achievement

Another problem solved. Another concept strengthened. Another step forward in the journey of becoming a better problem solver.

**501 Days. Consistency Over Perfection. Progress Over Excuses.**

<p align="center">
  <b>💻 Code. Learn. Improve. Repeat. 🚀</b>
</p>
