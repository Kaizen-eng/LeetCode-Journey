# 🚀 LeetCode 2716 – Minimize String Length

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-2716-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-String-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-Bit%20Manipulation-purple?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Day-503-ff69b4?style=for-the-badge" />
</p>

## 📌 Problem Statement

Given a string `s`, repeatedly perform the following operation:

- Select an index `i` where another occurrence of `s[i]` exists.
- Remove the character at index `i`.

Return the minimum possible length of the resulting string.

**Key Observation:** Every distinct character must remain at least once. Therefore, the answer is simply the number of distinct characters in the original string.

## 💡 Approach 1 – Sorting + Duplicate Counting

### 🧠 Intuition

1. Convert the string into a character array.
2. Sort the array so that identical characters become adjacent.
3. Traverse the sorted array.
4. Count a character only when it differs from the previous character.

### ☕ Java & 🐍 Python

- `Arrays.sort()` – Sorts the character array in Java.
- `sorted()` – Returns sorted characters in Python.
- Compare adjacent characters to identify duplicates.

### ⏱️ Complexity Analysis

| Complexity | Value |
|---|---|
| Time | O(n log n) |
| Auxiliary Space | O(n) |

## ⚡ Approach 2 – Bitmasking

### 🧠 Intuition

Since the input contains only lowercase English letters, there are just 26 possible characters.

We can represent each character using one bit in an integer.

1. Initialize `mask = 0`.
2. Calculate the character's bit position using `ch - 'a'`.
3. Set that bit using `mask |= (1 << position)`.
4. Duplicate characters simply set an already-existing bit.
5. Count the set bits to obtain the number of distinct characters.

### ☕ Java & 🐍 Python

- Java: `Integer.bitCount(mask)`
- Python: `mask.bit_count()`

### ⏱️ Complexity Analysis

| Complexity | Value |
|---|---|
| Time | O(n) |
| Auxiliary Space | O(1) |

## 📊 Approach Comparison

| Feature | Sorting | Bitmasking |
|---|---|---|
| Time Complexity | O(n log n) | O(n) |
| Auxiliary Space | O(n) | O(1) |
| Technique | Sorting | Bit Manipulation |
| Best For | Learning duplicate detection | Fixed character alphabets |

## 🎯 Key Takeaways

- Sorting makes duplicate characters adjacent.
- Bitmasking efficiently tracks the presence of characters.
- A fixed alphabet allows us to use a constant-size representation.
- Sometimes understanding the mathematical observation eliminates the need to simulate the entire problem.

## 🏁 Final Verdict

Both approaches produce the correct answer.

However, Bitmasking is the more efficient solution for this problem because the character set is limited to 26 lowercase English letters.

---

<p align="center">
  <b>🚀 DAY 503 COMPLETE | KEEP LEARNING. KEEP BUILDING. KEEP GROWING. 💜</b>
</p>
