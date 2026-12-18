# 📝 Day 499 — Notes
## LeetCode 2129: Capitalize the Title

**Difficulty:** Easy  
**Topic:** String  
**Languages:** Java & Python

---

## 🧠 Core Concept

The problem requires formatting individual words based on their lengths.

**Rules:**
- Word length less than 3 → Entire word lowercase.
- Word length 3 or greater → First character uppercase, remaining characters lowercase.

## 1️⃣ Approach 1 — Lowercase + Traversal

**Workflow:**

```text
Input String
     |
     v
Convert Entire String to Lowercase
     |
     v
Traverse Characters
     |
     v
Identify Word Boundaries
     |
     v
Calculate Word Length
     |
     v
Length >= 3?
   /     \
 Yes      No
  |        |
Capitalize Keep Lowercase
  |        |
  +----+---+
       |
       v
Append to StringBuilder
       |
       v
Return Result
```

**Important Variables:**
- `lower` → Stores the lowercase input.
- `result` → Builds the final string.
- `start` → Tracks the starting index of each word.
- `length` → Determines whether capitalization is required.

**Useful Java Methods:**

| Method | Purpose |
|---|---|
| `toLowerCase()` | Converts a string to lowercase |
| `charAt()` | Accesses a character |
| `Character.toUpperCase()` | Converts a character to uppercase |
| `StringBuilder.append()` | Appends characters efficiently |

## 2️⃣ Approach 2 — Single-Pass Character Array

**Workflow:**

```text
Input String
     |
     v
Convert to Character Array
     |
     v
Traverse Each Word
     |
     v
Convert Characters to Lowercase
     |
     v
Find Word Length
     |
     v
Length >= 3?
   /     \
 Yes      No
  |        |
Capitalize Keep Lowercase
  |        |
  +----+---+
       |
       v
Convert Array to String
       |
       v
Return Result
```

**Important Variables:**
- `chars` → Mutable character array.
- `i` → Traversal pointer.
- `start` → Beginning index of the current word.
- `n` → Total string length.

**Useful Java Methods:**

| Method | Purpose |
|---|---|
| `toCharArray()` | Converts a string into a character array |
| `Character.toLowerCase()` | Converts a character to lowercase |
| `Character.toUpperCase()` | Converts a character to uppercase |
| `new String(chars)` | Creates a string from the modified array |

## ⚖️ Approach Comparison

| Feature | Approach 1 | Approach 2 |
|---|---|---|
| Initial lowercase conversion | Entire string | During traversal |
| Data structure | StringBuilder | Character array |
| Word detection | Lookahead | Word boundaries |
| Extra result builder | Yes | No |
| Time complexity | O(n) | O(n) |
| Auxiliary space | O(n) | O(n) |

## ⏱️ Complexity Analysis

Let `n` represent the total number of characters in the input string.

**Approach 1:**
- Time: O(n) — Lowercase conversion and traversal process the input linearly.
- Space: O(n) — Lowercase string and result builder.

**Approach 2:**
- Time: O(n) — Each character is processed a constant number of times.
- Space: O(n) — Character array.

## 🔍 Important Observations

1. Always normalize the characters to lowercase before applying capitalization.
2. Word length determines whether capitalization is allowed.
3. A word containing exactly 3 characters must be capitalized.
4. Spaces must be preserved in the resulting string.
5. Java strings are immutable, making character arrays useful for modifications.
6. ASCII conversion is possible for English letters, but built-in character methods improve readability.

## 💎 Key Takeaway

Both approaches achieve linear time complexity.

Approach 1 focuses on constructing a new result through traversal, whereas Approach 2 combines character normalization and capitalization in a mutable character array.

**Different implementations. Same logic. Better understanding.**

🔥 Day 499 completed!
