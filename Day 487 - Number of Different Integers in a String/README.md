
<h1 align="center">💜 LeetCode Day 487 💜</h1>

<h3 align="center">1805. Number of Different Integers in a String</h3>

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-1805-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-String-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-HashSet-purple?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Day-487-ff69b4?style=for-the-badge" />
</p>

---

## 🧩 Problem Statement

Given a string `word` consisting of lowercase English letters and digits, return the number of **different integers** that appear in `word`.

An integer is formed by a consecutive sequence of digits.

Two integers are considered different if their numerical values are different, regardless of leading zeros.

### Example 1

**Input:**
```text
word = "a123bc34d8ef34"
```

**Output:**
```text
3
```

**Explanation:**

The integers are 123, 34, 8, and 34.

There are 3 different integers.

### Example 2

**Input:**
```text
word = "leet1234code234"
```

**Output:**
```text
2
```

### Example 3

**Input:**
```text
word = "a1b01c001"
```

**Output:**
```text
1
```

**Explanation:**

All three integers represent the same numerical value: 1.

---

## 💡 Approaches

### 🔹 Approach 1: HashSet + String Normalization

- Traverse the string and identify consecutive digit sequences.
- Extract each complete number.
- Remove leading zeros using string normalization.
- Store normalized strings inside a HashSet.
- Return the size of the HashSet.

**Key Idea:** Identical numerical values have identical normalized string representations.

### 🔹 Approach 2: HashSet + Manual Normalization

- Traverse the string using two pointers.
- Identify the beginning and end of every digit sequence.
- Skip leading zeros manually.
- Preserve one zero when the entire number consists of zeros.
- Insert the normalized substring into a HashSet.
- Return the number of unique elements.

**Key Idea:** Normalize digit sequences manually without using regular expressions.

---

## ☕ Java Solutions

| Approach | Implementation |
|---|---|
| Approach 1 | `Solution.java` |
| Approach 2 | `Solution.java` |

## 🐍 Python Solutions

| Approach | Implementation |
|---|---|
| Approach 1 | `Solution.py` |
| Approach 2 | `Solution.py` |

---

## 📊 Complexity Analysis

Both approaches have the same complexity.

| Complexity | Value | Explanation |
|---|---|---|
| Time | O(n) | Every character is processed a constant number of times overall. |
| Space | O(n) | HashSet and extracted number strings. |

Where `n` is the length of the input string.

---

## 🧠 Key Learnings

- Consecutive digit extraction using two pointers.
- String normalization and leading-zero removal.
- HashSet for maintaining unique values.
- Avoiding integer overflow by treating numbers as strings.
- Efficient parsing of mixed alphanumeric strings.

---

## 🎯 Takeaway

Sometimes the smartest solution isn't about converting everything into numbers.

A little string manipulation combined with a HashSet can solve the problem cleanly and efficiently.

---

<p align="center">
  <b>✨ 487 Days of Consistency. One Problem at a Time. ✨</b>
</p>

<p align="center">
  <b>Keep Learning. Keep Building. Keep Growing. 💜</b>
</p>
