# 🟢 LeetCode 1704 — Determine if String Halves Are Alike

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-1704-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-String-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Day-489-purple?style=for-the-badge" />
</p>

## 📌 Problem Statement

Given a string `s` of even length, split it into two halves, `a` and `b`.

Two strings are considered **alike** if they contain the same number of vowels.

The vowels are:

`a, e, i, o, u, A, E, I, O, U`

Return `true` if both halves contain an equal number of vowels; otherwise, return `false`.

## 💡 Approach — Two Counter Traversal

We divide the string into two equal halves using its midpoint:

`mid = s.length() / 2`

- Initialize two counters: `a_count` and `b_count`.
- Traverse the first half and count its vowels.
- Traverse the second half and count its vowels.
- Compare both counters to determine whether the halves are alike.

### 🔍 Vowel Detection

**Java:**
```java
"aeiouAEIOU".indexOf(c) != -1
```

**Python:**
```python
char.lower() in "aeiou"
```

Both approaches efficiently identify vowels without requiring additional data structures.

## 🧪 Example Walkthrough

**Example 1:**

```text
Input:  s = "book"
Output: true
```

First half: `"bo"` → 1 vowel (`o`)

Second half: `"ok"` → 1 vowel (`o`)

Both halves contain the same number of vowels.

**Example 2:**

```text
Input:  s = "textbook"
Output: false
```

First half: `"text"` → 1 vowel (`e`)

Second half: `"book"` → 2 vowels (`o`, `o`)

The vowel counts are different.

## ⚙️ Complexity Analysis

Let `n` be the length of the input string.

| Complexity | Value | Explanation |
|---|---|---|
| Time | O(n) | Each character is visited exactly once. |
| Auxiliary Space | O(1) | Only two counters and a midpoint variable are used. |

## 🎯 Key Takeaways

- String traversal and character comparison.
- Splitting a string using its midpoint.
- Efficient vowel detection using built-in string operations.
- Maintaining independent counters for two segments.
- Achieving linear time complexity with constant auxiliary space.

## 💻 Solutions

- `Solution.java` — Java implementation.
- `Solution.py` — Python implementation.
- `Notes.md` — Approach, logic, examples, and complexity analysis.

---

<p align="center">
  <b>🟢 Day 489 — Another problem solved, another step forward!</b>
</p>

<p align="center">
  <i>Consistency beats complexity. Keep learning, keep building! 🚀</i>
</p>
