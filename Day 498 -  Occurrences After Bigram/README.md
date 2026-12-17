<h1 align="center">🚀 LeetCode 1078 — Occurrences After Bigram</h1>

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-1078-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-String-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Approach-Linear%20Traversal-purple?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Day-498-yellow?style=for-the-badge" />
</p>

## 📌 Problem Statement

Given a string `text` and two words `first` and `second`, find every occurrence of the pattern:

`first second third`

Return an array containing all words `third` that immediately follow the given bigram.

Each valid occurrence must be included in the result.

## 💡 Approach: Linear Traversal

We use string splitting and a simple linear traversal to identify matching consecutive word pairs.

**Algorithm:**

1. Split the input string into individual words using `split()`.
2. Initialize an empty list to store the resulting words.
3. Traverse the array while ensuring that the next two positions remain within bounds.
4. Check whether the current word matches `first` and the next word matches `second`.
5. If both conditions are satisfied, add the following word to the result.
6. Return the collected words.

## 💻 Implementations

- ☕ Java — `Solution.java`
- 🐍 Python — `Solution.py`

Both implementations follow the same linear traversal strategy.

## 🧪 Example

**Input:**
```text
text = "alice is a good girl she is a good student"
first = "a"
second = "good"
```

**Output:**
```text
["girl", "student"]
```

**Explanation:**

The bigram `"a good"` occurs twice:

- `"a good girl"` → `girl`
- `"a good student"` → `student`

Therefore, the resulting array contains `["girl", "student"]`.

## ⚙️ Complexity Analysis

Let `n` represent the number of words in the input text.

| Complexity | Value | Explanation |
|:---|:---|:---|
| Time | O(n) | Each word is traversed at most once. |
| Space | O(n) | Stores the split words and resulting occurrences. |

## 🎯 Key Concepts

- String Manipulation
- Array Traversal
- Consecutive Pattern Matching
- Conditional Filtering
- Dynamic Result Collection

## 🏆 Takeaway

This problem demonstrates how a simple traversal can efficiently identify consecutive word patterns without requiring complex data structures.

**One pass. Two comparisons. Every valid occurrence.**

---

<p align="center">
  <b>✨ Day 498 — Another Problem Solved! ✨</b>
  <br>
  <i>Consistency is built one problem at a time.</i>
</p>
