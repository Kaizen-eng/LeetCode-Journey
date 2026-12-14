<h1 align="center">🔥 LeetCode Day 495 🔥</h1>

<h2 align="center">1374. Generate a String With Characters That Have Odd Counts</h2>

<p align="center">
  <img src="https://img.shields.io/badge/Day-495-blueviolet?style=for-the-badge" />
  <img src="https://img.shields.io/badge/LeetCode-1374-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-String-blue?style=for-the-badge" />
</p>

<p align="center">
  <b>Consistency Over Intensity | One Problem at a Time 🚀</b>
</p>

---

### 📌 Problem Description

Given an integer `n`, return a string containing exactly `n` lowercase English letters such that each character in the string appears an odd number of times.

### 💡 Approach 1: String Construction

We can solve this problem using just two characters: `'a'` and `'b'`.

**Observations:**

- If `n` is odd, simply return a string containing `n` occurrences of `'a'`.
- If `n` is even, return `n - 1` occurrences of `'a'` followed by one `'b'`.

This guarantees that every character appearing in the resulting string has an odd frequency.

**Example:**

| n | Generated String | Character Frequencies |
|---|---|---|
| 3 | `"aaa"` | a = 3 |
| 5 | `"aaaaa"` | a = 5 |
| 6 | `"aaaaab"` | a = 5, b = 1 |
| 8 | `"aaaaaaab"` | a = 7, b = 1 |

### 💻 Approach 2: StringBuilder Construction (Java)

Instead of directly constructing the result, we can:

1. Initialize a `StringBuilder`.
2. Append `'a'` exactly `n` times.
3. If `n` is even, replace the final character with `'b'`.
4. Return the resulting string.

This provides an iterative construction approach.

---

### ☕ Java Solutions

**Approach 1 — Direct Construction**

```java
class Solution {
    public String generateTheString(int n) {
        if (n % 2 == 0) {
            return "a".repeat(n - 1) + "b";
        }

        return "a".repeat(n);
    }
}
```

**Approach 2 — StringBuilder**

```java
class Solution {
    public String generateTheString(int n) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            sb.append('a');
        }

        if (n % 2 == 0) {
            sb.setCharAt(n - 1, 'b');
        }

        return sb.toString();
    }
}
```

---

### 🐍 Python Solutions

**Approach 1 — Direct Construction**

```python
class Solution:
    def generateTheString(self, n: int) -> str:
        if n % 2 == 0:
            return "a" * (n - 1) + "b"

        return "a" * n
```

**Approach 2 — List Construction**

```python
class Solution:
    def generateTheString(self, n: int) -> str:
        result = ['a'] * n

        if n % 2 == 0:
            result[-1] = 'b'

        return ''.join(result)
```

---

### ⚡ Complexity Analysis

| Approach | Time Complexity | Auxiliary Space |
|---|---|---|
| Java — Direct Construction | O(n) | O(n) |
| Java — StringBuilder | O(n) | O(n) |
| Python — Direct Construction | O(n) | O(n) |
| Python — List Construction | O(n) | O(n) |

*Space complexity accounts for the generated output representation.*

---

### 🎯 Key Takeaways

- Understanding odd and even numbers simplifies string construction.
- Only two distinct characters are sufficient.
- No frequency counter or hashmap is necessary.
- Mathematical observations can eliminate unnecessary operations.

---

<p align="center">
  <b>✨ Day 495 Completed! ✨</b>
</p>

<p align="center">
  <i>Five more days. One legendary milestone. Keep building! 🚀</i>
</p>
