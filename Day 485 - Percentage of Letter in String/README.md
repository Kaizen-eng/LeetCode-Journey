# ✦ LeetCode 2278 — Percentage of Letter in String

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-2278-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-String-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Day-485-purple?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Language-Java%20%7C%20Python-yellow?style=for-the-badge" />
</p>

---

## 🧩 Problem Statement

Given a string `s` and a character `letter`, return the percentage of characters in `s` that equal `letter`, rounded down to the nearest whole percent.

🔗 **Problem Link:** [LeetCode 2278 — Percentage of Letter in String](https://leetcode.com/problems/percentage-of-letter-in-string/)

## 💡 Approach — Linear Traversal & Counting

The idea is simple: traverse the string, count how many times the target character appears, and calculate its percentage.

### ✦ Algorithm

1. Initialize a counter `count = 0`.
2. Traverse every character in the string.
3. If the current character matches `letter`, increment the counter.
4. Calculate the percentage using:

   `percentage = (count * 100) / n`

5. Return the calculated percentage.

### ☕ Java Implementation

```java
class Solution {
    public int percentageLetter(String s, char letter) {
        int count = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == letter) {
                count++;
            }
        }

        int percentage = (count * 100) / n;

        return percentage;
    }
}
```

### 🐍 Python Implementation

```python
class Solution:
    def percentageLetter(self, s: str, letter: str) -> int:
        count = 0

        for i in s:
            if i == letter:
                count += 1

        percentage = (count / len(s)) * 100

        return int(percentage)
```

## 🔍 Example Walkthrough

**Input:**

```text
s = "foobar"
letter = "o"
```

**Calculation:**

- Total characters = 6
- Occurrences of `'o'` = 2
- Percentage = (2 / 6) × 100
- Result = 33

**Output:**

```text
33
```

## ⚡ Complexity Analysis

| Complexity | Value | Explanation |
|---|---|---|
| Time | O(n) | One traversal of the string |
| Space | O(1) | Only a constant number of variables |

## 🧠 Important Learning

**Integer Division in Java:**

Java performs integer division when both operands are integers.

```java
2 / 6        // 0
(2 * 100) / 6  // 33
```

Multiplying before dividing preserves the required percentage calculation without floating-point operations.

**Python Division:**

Python's `/` performs floating-point division, while `//` performs floor division.

Both approaches produce the required result for this problem.

---

<p align="center">
  <b>✦ DAY 485 — ANOTHER PROBLEM SOLVED! ✦</b>
  <br/>
  <i>Count accurately. Calculate smartly. Keep moving forward.</i>
</p>
