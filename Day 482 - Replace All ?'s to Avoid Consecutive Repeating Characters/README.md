# 🧩 LeetCode 1576 — Replace All ?'s to Avoid Consecutive Repeating Characters

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-1576-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-String-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Approach-Greedy-purple?style=for-the-badge" />
</p>

<p align="center">
  <b>🚀 Day 482 of My LeetCode Journey</b>
</p>

---

## 📌 Problem Overview

Given a string `s` containing lowercase English letters and question marks (`?`), replace every question mark with a lowercase English letter such that no two adjacent characters are equal.

Return any valid resulting string.

🔗 **Problem Link:** [LeetCode 1576](https://leetcode.com/problems/replace-all-s-to-avoid-consecutive-repeating-characters/)

---

## 💡 Example Walkthrough

**Example 1:**

```text
Input:  s = "?zs"
Output: "azs"
```

Explanation:
- Replace `?` with `a`.
- No adjacent characters are equal.

**Example 2:**

```text
Input:  s = "ubv?w"
Output: "ubvaw"
```

Explanation:
- Replace `?` with `a`.
- The resulting string contains no consecutive repeating characters.

**Example 3:**

```text
Input:  s = "j?qg??b"
Output: "jaqgacb"
```

Explanation:
- Each question mark is replaced with a character different from its immediate neighbours.

---

## 🧠 Approach — Greedy Algorithm

The key observation is that each question mark only depends on its immediate neighbours.

We can greedily select the first lowercase English letter that differs from both the left and right neighbours.

### 🔍 Algorithm

1. Convert the input string into a mutable character array.
2. Traverse the array from left to right.
3. Whenever a `?` is encountered:
   - Try lowercase letters from `a` to `z`.
   - Check whether the candidate differs from the left neighbour.
   - Check whether it differs from the right neighbour.
4. Replace the question mark with the first valid candidate.
5. Return the modified string.

### ⚡ Why Greedy Works

At most two characters are forbidden for any question mark: its immediate left and right neighbours.

Since there are 26 lowercase English letters, at least one valid replacement always exists.

Furthermore, processing from left to right ensures that previously replaced characters are already available when evaluating the next position.

---

## 💻 Implementations

| Language | Approach | Time Complexity |
|---|---|---|
| Java | Greedy + Character Array | O(n) |
| Python | Greedy + List | O(n) |

### ☕ Java

See [`Solution.java`](Solution.java).

### 🐍 Python

See [`Solution.py`](Solution.py).

---

## 🧪 Dry Run

**Input:**

```text
s = "a?c"
```

| Index | Current Character | Left | Right | Replacement |
|---|---|---|---|---|
| 0 | a | — | ? | a |
| 1 | ? | a | c | b |
| 2 | c | b | — | c |

**Output:**

```text
"abc"
```

The replacement `b` differs from both adjacent characters.

---

## 📊 Complexity Analysis

Let `n` be the length of the input string.

| Complexity | Value | Explanation |
|---|---|---|
| Time | O(26 × n) = O(n) | At most 26 candidates are checked per question mark. |
| Auxiliary Space | O(1) | Only a fixed alphabet is considered. |
| Total Space | O(n) | Mutable character array / list. |

---

## 🎯 Key Takeaways

- Greedy selection can solve local constraint problems efficiently.
- Only immediate neighbours need to be checked.
- Previously modified characters can guide future decisions.
- A fixed-size alphabet guarantees a valid replacement.

---

<p align="center">
  <b>✨ Another problem solved. Another step forward.</b>
  <br/>
  <b>Consistency over perfection. Progress over excuses. 🚀</b>
</p>

<p align="center">
  <b>LeetCode Day 482 | Keep Learning. Keep Building. 💻</b>
</p>
