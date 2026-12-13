<h1 align="center">🚀 LeetCode Day 494</h1>

<h2 align="center">1592. Rearrange Spaces Between Words</h2>

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-1592-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-String-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Approach-Simulation-purple?style=for-the-badge" />
</p>

<p align="center">
  <b>☕ Java | 🐍 Python</b>
</p>

---

## 📌 Problem Statement

Given a string `text` containing words and spaces, rearrange all the spaces so that:

- The spaces between every pair of adjacent words are distributed as evenly as possible.
- If there are extra spaces, place them at the end of the resulting string.
- If there is only one word, place all spaces at the end.

The resulting string must have the same length as the original string.

---

## 💡 Approach: String Construction & Space Distribution

Instead of modifying the original string, we construct a new string using the extracted words and calculated spaces.

### 🔍 Algorithm

1. Count the total number of spaces in the input string.
2. Extract all individual words.
3. Calculate the number of gaps between words.
4. Divide the total spaces by the number of gaps to obtain spaces per gap.
5. Calculate the remaining spaces using the modulo operator.
6. Construct a new string by appending each word followed by evenly distributed spaces.
7. Append all remaining spaces at the end.

### ⚡ Mathematical Logic

Let:

- `S` = Total number of spaces.
- `W` = Total number of words.
- `G` = Number of gaps between words.

**Number of gaps:**

`G = W - 1`

**Spaces per gap:**

`SpacesPerGap = S / G`

**Remaining spaces:**

`ExtraSpaces = S % G`

Integer division automatically discards the decimal portion.

### ⚠️ Edge Case

When there is only one word:

- No gaps exist between words.
- All available spaces are appended after the word.

---

## ☕ Java Solution

Uses `StringBuilder` for efficient string construction.

## 🐍 Python Solution

Uses a list and `join()` for efficient string construction.

---

## 📊 Complexity Analysis

Let `N` represent the length of the input string.

| Complexity | Value | Explanation |
|:---|:---|:---|
| Time | O(N) | Counting, splitting and constructing the result |
| Space | O(N) | Storing extracted words and the resulting string |

---

## 🧪 Example

**Input:**
```text
text = "  this   is  a sentence "
```

**Output:**
```text
"this   is   a   sentence"
```

**Explanation:**

- Total spaces = 9
- Total words = 4
- Number of gaps = 3
- Spaces per gap = 9 / 3 = 3
- Remaining spaces = 9 % 3 = 0

Therefore, each gap receives 3 spaces.

---

## 🎯 Key Takeaways

- String manipulation and construction.
- Counting and distributing characters.
- Integer division and modulo operations.
- Handling edge cases.
- Efficient string building techniques.

---

<p align="center">
  <b>✨ 494 Days of Consistency. One Problem at a Time. ✨</b>
</p>

<p align="center">
  <b>Keep Learning. Keep Building. Keep Growing. 💙</b>
</p>
