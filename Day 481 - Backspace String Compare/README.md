
<h1 align="center">🚀 LeetCode Day 481</h1>

<h2 align="center">844. Backspace String Compare</h2>

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-844-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-Stack-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-Two%20Pointers-purple?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Language-Java%20%7C%20Python-yellow?style=for-the-badge" />
</p>

<p align="center">
  <b>481 Days of Consistency. One Problem at a Time. 💡</b>
</p>

---

## 📌 Problem Overview

Given two strings `s` and `t`, determine whether they are equal after processing all backspace characters (`#`).

A backspace character removes the previous character if one exists.

If a backspace is encountered when the string is empty, it is simply ignored.

### 🧪 Examples

**Example 1:**

```text
Input:
s = "ab#c"
t = "ad#c"

Output: true

Explanation:
s → "ac"
t → "ac"
```

**Example 2:**

```text
Input:
s = "ab##"
t = "c#d#"

Output: true

Explanation:
s → ""
t → ""
```

**Example 3:**

```text
Input:
s = "a#c"
t = "b"

Output: false

Explanation:
s → "c"
t → "b"
```

---

## 🧠 Approaches Implemented

### 1️⃣ Stack Simulation

**Core Idea:**

Simulate the behavior of a text editor using a Stack.

- Push normal characters.
- Pop the most recent character when `#` is encountered.
- Ignore backspaces when the Stack is empty.
- Compare the resulting strings.

**Complexity Analysis:**

| Complexity | Value |
|---|---|
| Time | O(n + m) |
| Space | O(n + m) |

### 2️⃣ Two Pointers — Reverse Traversal

**Core Idea:**

Traverse both strings from right to left using two pointers.

Maintain separate backspace counters to identify deleted characters without constructing additional strings.

- Encounter `#` → Increase the skip counter.
- Encounter a normal character with pending skips → Skip it.
- Otherwise → Compare the valid characters.

**Complexity Analysis:**

| Complexity | Value |
|---|---|
| Time | O(n + m) |
| Space | O(1) |

---

## 💻 Implementations

### Java
- `SolutionStack.java`
- `SolutionTwoPointers.java`

### Python
- `SolutionStack.py`
- `SolutionTwoPointers.py`

---

## 📊 Approach Comparison

| Feature | Stack | Two Pointers |
|---|---|---|
| Traversal | Forward | Backward |
| Extra Data Structure | Stack | None |
| Time Complexity | O(n + m) | O(n + m) |
| Auxiliary Space | O(n + m) | O(1) |
| Optimization | Simulation | Space Optimization |

---

## ⚡ Key Learnings

- Understanding Stack-based string simulation.
- Using reverse traversal to process backspaces efficiently.
- Applying two pointers to eliminate additional memory usage.
- Understanding the difference between time and auxiliary space complexity.
- Recognizing how traversal direction can simplify a problem.

---

## 🎯 Edge Cases

- Consecutive backspaces: `"ab##"`
- Backspace at the beginning: `"##abc"`
- Completely empty resulting strings.
- Strings with different lengths.
- Multiple backspaces deleting multiple characters.
- Identical strings after processing despite different original inputs.

---

## 🏆 Today's Achievement

**Two Approaches. Two Languages. Four Implementations.**

```text
Problem       : 844. Backspace String Compare
Day           : 481
Difficulty    : Easy
Languages     : Java & Python
Approaches    : Stack & Two Pointers
Total Solutions: 4
```

<p align="center">
  <b>Consistency builds skill. Optimization builds mastery. 🚀</b>
</p>

<p align="center">
  ⭐ Keep Learning | Keep Building | Keep Growing ⭐
</p>
