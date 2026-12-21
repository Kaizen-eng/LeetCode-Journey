# 🐰 LeetCode Day 502 — 2586. Count the Number of Vowel Strings in Range

\<p align="center">
\<img src="[https://img.shields.io/badge/LeetCode-2586-orange?style=for-the-badge&logo=leetcode](https://img.shields.io/badge/LeetCode-2586-orange?style=for-the-badge\&logo=leetcode)" />   
\<img src="[https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge](https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge)" />   
\<img src="[https://img.shields.io/badge/Topic-Strings-blue?style=for-the-badge](https://img.shields.io/badge/Topic-Strings-blue?style=for-the-badge)" />   
\<img src="[https://img.shields.io/badge/Topic-Arrays-purple?style=for-the-badge](https://img.shields.io/badge/Topic-Arrays-purple?style=for-the-badge)" />   
\<img src="[https://img.shields.io/badge/Day-502-ff69b4?style=for-the-badge](https://img.shields.io/badge/Day-502-ff69b4?style=for-the-badge)" /> \</p>
\<p align="center">   

\<b>502 Days of Consistency. One Problem at a Time. 🚀\</b> \</p>

---

## 📌 Problem Statement

Given a 0-indexed array of strings `words` and two integers `left` and `right`, return the number of strings in the inclusive range `[left, right]` that start and end with a vowel.

The vowels are:

`a, e, i, o, u`

All strings contain lowercase English letters.

🔗 **LeetCode:** [2586. Count the Number of Vowel Strings in Range](https://leetcode.com/problems/count-the-number-of-vowel-strings-in-range/)

---

## 💡 Approach — Single Pass Traversal

We use a simple iteration to examine every word within the given range.

### ⚙️ Algorithm

1. Initialize a counter `count = 0`.
2. Iterate from `left` to `right` (inclusive).
3. Retrieve the current word.
4. Check whether its first and last characters are vowels.
5. If both conditions are satisfied, increment `count`.
6. Return the final count.

### 🔍 Vowel Validation

A helper function checks whether a character belongs to the vowel set:

`aeiou`

Using this check keeps the implementation clean and reusable.

---

## 🧪 Example Walkthrough

**Example 1:**

```text
Input:
words = ["are", "amy", "u"]
left = 0
right = 2

Output: 2
```

| Index | Word | Starts with vowel | Ends with vowel | Count |
| ----- | ---- | ----------------- | --------------- | ----- |
| 0     | are  | ✅                 | ✅               | 1     |
| 1     | amy  | ✅                 | ❌               | 1     |
| 2     | u    | ✅                 | ✅               | 2     |

**Example 2:**

```text
Input:
words = ["hey", "aeo", "mu", "ooo", "artro"]
left = 1
right = 4

Output: 3
```

Valid words: `aeo`, `ooo`, `artro`.

---

## 💻 Implementations

| Language  | Solution                       |
| --------- | ------------------------------ |
| ☕ Java    | [Solution.java](Solution.java) |
| 🐍 Python | [Solution.py](Solution.py)     |

---

## 📊 Complexity Analysis

Let `N = right - left + 1`.

| Complexity      | Value | Explanation                                            |
| --------------- | ----- | ------------------------------------------------------ |
| Time            | O(N)  | Each word is checked exactly once.                     |
| Auxiliary Space | O(1)  | Only a counter and a few temporary variables are used. |

---

## 🎯 Key Takeaways

- Practice inclusive range traversal.
- Understand character-based string validation.
- Use simple helper functions for reusable checks.
- Avoid unnecessary data structures.
- A single pass is sufficient to solve this problem optimally.

---

\<p align="center">
&#x20; \<b>✨ Day 502 — Another Quest Conquered! ✨\</b>
&#x20; \<br/>
&#x20; \<i>Consistency isn't about solving everything perfectly. It's about showing up and getting better every day.\</i>
\</p>

\<p align="center">
&#x20; 🐰 Happy Coding! Keep Building. Keep Growing. 🚀
\</p>
