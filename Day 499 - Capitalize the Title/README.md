# 🏆 LeetCode Day 499 — 2129. Capitalize the Title

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-2129-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Day-499-purple?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-String-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Approaches-2-cyan?style=for-the-badge" />
</p>

## 📌 Problem Statement

Given a string `title` consisting of one or more words separated by a single space, capitalize the title according to these rules:

- If a word contains fewer than 3 characters, convert all its letters to lowercase.
- Otherwise, capitalize only the first character and convert the remaining characters to lowercase.

Return the formatted title.

## 💡 Approach 1 — Lowercase + Traversal + StringBuilder

**My Approach | Character-by-Character Construction**

1. Convert the entire input string into lowercase.
2. Initialize a `StringBuilder` to construct the result.
3. Traverse the lowercase string and identify word boundaries using spaces.
4. Calculate the length of each word.
5. If the word length is at least 3, capitalize its first character.
6. Append the processed characters and spaces to the result.

**Key Idea:** Normalize the entire string first, then process individual words through traversal.

### Complexity Analysis

| Complexity | Value |
|---|---|
| Time | O(n) |
| Auxiliary Space | O(n) |

## ⚡ Approach 2 — Single-Pass Character Array

**Luna's Approach | In-Place Array Transformation**

1. Convert the input string into a character array.
2. Traverse the array while identifying word boundaries.
3. Convert each character to lowercase during traversal.
4. Calculate the length of the current word.
5. If its length is at least 3, capitalize its first character.
6. Convert the modified character array back into a string.

**Key Idea:** Combine lowercase conversion and capitalization into one traversal without creating an additional result builder.

### Complexity Analysis

| Complexity | Value |
|---|---|
| Time | O(n) |
| Auxiliary Space | O(n) |

## 🧪 Example

**Input:**
```text
title = "capiTalIze tHe titLe"
```

**Output:**
```text
"Capitalize The Title"
```

**Explanation:**

- `capitalize` → `Capitalize`
- `tHe` → `The`
- `titLe` → `Title`

Every word with at least 3 characters has only its first letter capitalized.

## 📂 Repository Structure

```text
Day-499/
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

## 🎯 Key Learnings

- String normalization using lowercase conversion.
- Character manipulation and word-boundary detection.
- Efficient string construction using `StringBuilder`.
- Character-array transformations.
- Comparing multiple approaches to solve the same problem.

## 🚀 Takeaway

Two different approaches, two programming languages, and one common objective.

The goal isn't just to solve a problem — it's to understand how different techniques can reach the same optimal time complexity.

**499 Days of consistency. One step closer to 500!** 🔥

---

<p align="center">
  <b>Consistency • Logic • Growth</b><br/>
  <i>One problem at a time. One day at a time.</i> 💜
</p>
