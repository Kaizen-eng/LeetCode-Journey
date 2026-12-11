# 🧠 Day 492 — Learning Notes
## LeetCode 1796: Second Largest Digit in a String

### 🎯 Core Concept

Find the second-largest distinct numerical digit in a given alphanumeric string.

The main challenge is handling duplicate digits without affecting the result.

---

### 1️⃣ HashSet Approach

**Concept:** Use a Set to eliminate duplicates.

Steps:
1. Traverse the string.
2. Extract numerical characters.
3. Convert them into integers.
4. Insert them into a HashSet.
5. Find the largest and second-largest values.

**Advantages:**
- Automatically handles duplicates.
- Easy to understand.
- Separates duplicate elimination from maximum tracking.

**Complexity:**
- Time: O(n)
- Space: O(1), since the Set can contain at most 10 digits.

---

### 2️⃣ Direct Traversal Approach

**Concept:** Find both maximum values without using an additional collection.

Maintain two variables:

- `largest = -1`
- `secondLargest = -1`

For every numerical digit:

**Case 1:** If the current digit is greater than `largest`:

- Move the previous largest into `secondLargest`.
- Update `largest`.

**Case 2:** If the current digit is smaller than `largest` but greater than `secondLargest`:

- Update `secondLargest`.

**Important condition:**

`digit < largest && digit > secondLargest`

This prevents duplicate occurrences of the largest digit from being incorrectly considered the second-largest digit.

**Complexity:**
- Time: O(n)
- Space: O(1)

---

### 🔍 Important Java Concept

`ch - '0'`

Converts a numerical character into its integer value.

Example:

`'7' - '0' = 7`

### 🔍 Important Python Concept

`int(ch)`

Converts a numerical character into an integer.

Example:

`int('7') = 7`

### 🔍 Important Set Concept

A Set stores only unique elements.

Example:

Input digits: `[1, 2, 3, 1, 2, 1]`

Distinct digits: `{1, 2, 3}`

---

### 🧪 Edge Cases

| Input | Expected Output | Reason |
|---|---:|---|
| `"dfa12321afd"` | 2 | Second-largest is 2 |
| `"abc1111"` | -1 | Only one distinct digit |
| `"abc987654"` | 8 | Second-largest is 8 |
| `"1234567890"` | 8 | Largest is 9 |
| `"999888777"` | 8 | Duplicate largest ignored |
| `"abcdef"` | -1 | No numerical digits |

---

### ⚖️ Approach Comparison

| Feature | Set Approach | Direct Traversal |
|---|---|---|
| Duplicate Handling | Automatic | Conditional |
| Additional Data Structure | Yes | No |
| Time Complexity | O(n) | O(n) |
| Space Complexity | O(1) | O(1) |
| Implementation | Straightforward | Optimized |

### 💎 Final Learning

The biggest lesson from today's problem:

**We don't always need an additional data structure to handle duplicates.**

Sometimes, maintaining the right variables and conditions is enough to achieve the same result with a simpler memory footprint.

---

<p align="center">
  <b>🐰 DAY 492 — LEARN, OPTIMIZE, REPEAT! 🚀</b>
</p>
