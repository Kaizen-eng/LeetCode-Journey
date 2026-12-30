# 🚀 LeetCode Day 511 — Kth Distinct String in an Array

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-2053-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-HashMap-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-Array-purple?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Day-511-ff69b4?style=for-the-badge" />
</p>

---

## 📌 Problem Statement

Given an array of strings `arr` and an integer `k`, return the **kth distinct string** present in the array.

A string is considered distinct if it appears exactly once in the array.

The distinct strings must be considered in their **original order of appearance**.

If there are fewer than `k` distinct strings, return an empty string `""`.

🔗 **LeetCode Problem:** [2053. Kth Distinct String in an Array](https://leetcode.com/problems/kth-distinct-string-in-an-array/)

---

## 💡 Approach — Frequency Counting + Two-Pass Traversal

We use a HashMap to count the frequency of every string and then traverse the original array to locate the kth distinct string.

### 🔹 Step 1 — Build the Frequency Map

- Traverse the array.
- Store each string as a key in the HashMap.
- Increment its frequency whenever it appears.

### 🔹 Step 2 — Identify the Kth Distinct String

- Traverse the original array again.
- Check whether each string has a frequency of exactly `1`.
- Decrement `k` whenever a distinct string is encountered.
- Return the string when `k` becomes `0`.

### 🔹 Step 3 — Handle the Remaining Case

If the traversal finishes without finding the kth distinct string, return `""`.

---

## 🧪 Example Walkthrough

**Input:**
```text
arr = ["d", "b", "c", "b", "c", "a"]
k = 2
```

**Frequency Map:**
```text
d → 1
b → 2
c → 2
a → 1
```

**Distinct Strings in Original Order:**
```text
["d", "a"]
```

**Output:**
```text
"a"
```

---

## ⚡ Complexity Analysis

Let:
- `n` = Number of strings in the array.
- `L` = Maximum length of a string.

| Complexity | Value | Explanation |
|:---|:---|:---|
| Time | O(n × L) | Two array traversals with string hashing and comparisons |
| Space | O(n × L) | HashMap stores up to n strings |

*Expected HashMap operations are O(1), excluding string hashing and equality costs.*

---

## 🛠️ Implementations

| Language | File |
|:---|:---|
| ☕ Java | `Solution.java` |
| 🐍 Python | `Solution.py` |
| 📝 Notes | `Notes.md` |

---

## 🎯 Key Takeaways

- Frequency counting helps identify strings occurring exactly once.
- The original array preserves the required ordering.
- A second traversal avoids depending on HashMap iteration order.
- No sorting or additional distinct-string collection is necessary.

---

<p align="center">
  <b>✨ Count Smart. Traverse Once More. Find the Answer. ✨</b>
</p>

<p align="center">
  <b>Day 511 — Consistency Builds Competence! 🚀</b>
</p>
