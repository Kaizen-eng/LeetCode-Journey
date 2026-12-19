# 🚀 LeetCode 1961 — Check If String Is a Prefix of Array

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-1961-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Day-500-gold?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-Greedy-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Technique-String%20Traversal-purple?style=for-the-badge" />
</p>

<p align="center">
  <b>🎯 Day 500 — Five Hundred Days of Consistency, Logic & Growth!</b>
</p>

---

## 🧩 Problem Statement

Given a string `s` and an array of strings `words`, determine whether `s` can be constructed by concatenating the first `k` strings of `words`, where `k` is a positive integer no greater than `words.length`.

Return `true` if `s` is a prefix string of `words`; otherwise, return `false`.

🔗 **LeetCode:** [1961. Check If String Is a Prefix of Array](https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/)

---

## 💡 Approach — Greedy + String Traversal

We use a greedy character-by-character comparison to determine whether the initial words construct the target string.

### ⚙️ Algorithm

1. Initialize a pointer `index = 0` to track the current position in `s`.
2. Traverse the `words` array from left to right.
3. Compare each character of the current word with `s[index]`.
4. If the index exceeds the target length or a character mismatch occurs, return `false`.
5. Increment the pointer after every successful comparison.
6. Once an entire word is processed, check whether `index == s.length()`.
7. If the target is matched exactly, return `true`.
8. If all words are exhausted without an exact match, return `false`.

### 🔍 Why Greedy?

- We must use words in their original order.
- Every selected word must belong to the initial consecutive sequence.
- There is no need for backtracking or additional data structures.
- A single pointer is sufficient to track the matching progress.

---

## 🧪 Example

**Input:**
```text
s = "apple"
words = ["ap", "p", "le", "pie"]
```

**Traversal:**

| Word | Matched String | Status |
|---|---|---|
| `"ap"` | `"ap"` | ✅ |
| `"p"` | `"app"` | ✅ |
| `"le"` | `"apple"` | ✅ |

**Output:**
```text
true
```

The first three words concatenate to form `"apple"` exactly.

---

## 💻 Implementations

| Language | Solution |
|---|---|
| ☕ Java | [Solution.java](./Solution.java) |
| 🐍 Python | [Solution.py](./Solution.py) |

---

## 📊 Complexity Analysis

Let:
- `N` = Length of the target string `s`.
- `M` = Total number of characters across all strings in `words`.

| Complexity | Value | Explanation |
|---|---|---|
| Time | O(min(N, M)) | Each character is examined at most once, with at most one additional comparison when the concatenation exceeds the target. |
| Auxiliary Space | O(1) | Only a pointer is maintained. |

---

## 🧠 Key Takeaways

- Greedy traversal simplifies ordered string matching.
- Character-by-character comparison avoids unnecessary string concatenation.
- Early termination improves efficiency.
- Exact length matching is essential to satisfy the prefix requirement.

---

## 🏆 Day 500 Milestone

**500 DAYS. 500 COMMITMENTS TO LEARNING. ONE STEP CLOSER TO MASTERY.**

Consistency beats perfection. Every problem solved is another opportunity to sharpen our logic, strengthen our fundamentals, and grow as developers.

<p align="center">
  <b>🔥 Keep Learning. Keep Building. Keep Growing. 🔥</b>
</p>

<p align="center">
  Made with 💙, logic, and consistency.
</p>
