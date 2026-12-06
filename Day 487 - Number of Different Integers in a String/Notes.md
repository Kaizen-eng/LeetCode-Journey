
# 📝 Day 487 — Problem Notes

## 1805. Number of Different Integers in a String

**Difficulty:** Easy

**Topics:** String, HashSet, Two Pointers

---

## 🔍 Understanding the Problem

We are given a string containing:
- Lowercase English letters.
- Numeric digits.

Our task is to extract every consecutive digit sequence and count how many unique numerical values exist.

### Important Observation

Leading zeros do not change the numerical value.

Examples:

```text
00123  → 123
00034  → 34
00000  → 0
00001  → 1
```

Therefore, we need to normalize every extracted number before comparing it.

---

## 🔹 Approach 1: HashSet + String Normalization

### Logic

1. Initialize a HashSet.
2. Traverse the input string.
3. When a digit is encountered, record its starting index.
4. Continue until a non-digit character or the end of the string.
5. Extract the digit sequence.
6. Remove leading zeros using regex.
7. Insert the normalized string into the HashSet.
8. Return the set size.

### Java Normalization

```java
num.replaceFirst("^0+(?!$)", "");
```

The negative lookahead ensures that at least one zero remains when the entire number is zero.

### Python Normalization

```python
num.lstrip('0') or '0'
```

### Complexity

- Time: O(n)
- Space: O(n)

---

## 🔹 Approach 2: HashSet + Manual Normalization

### Logic

1. Initialize a HashSet.
2. Traverse the string using an index.
3. Skip non-digit characters.
4. Record the starting position of each digit sequence.
5. Move forward until the sequence ends.
6. Advance another pointer past all leading zeros.
7. If every digit was zero, retain the final zero.
8. Extract the normalized substring.
9. Insert it into the HashSet.

### Core Idea

Instead of regex or built-in trimming methods, we manually locate the first significant digit.

This gives us direct control over normalization.

### Complexity

- Time: O(n)
- Space: O(n)

---

## ⚖️ Approach Comparison

| Feature | Approach 1 | Approach 2 |
|---|---|---|
| Data Structure | HashSet | HashSet |
| Normalization | Regex / Built-in | Manual |
| Traversal | Two Pointers | Two Pointers |
| Time | O(n) | O(n) |
| Space | O(n) | O(n) |
| Readability | Concise | Explicit |

---

## 🧪 Edge Cases

| Input | Expected Output |
|---|---:|
| `"a1b01c001"` | 1 |
| `"a000b000"` | 1 |
| `"abc"` | 0 |
| `"123abc456"` | 2 |
| `"a00012b12"` | 1 |
| `"000000"` | 1 |
| `"1a2b3c"` | 3 |

---

## 💡 Key Takeaways

1. Leading zeros must be removed before comparison.
2. An all-zero sequence must remain `"0"`.
3. String comparison avoids integer overflow.
4. HashSet automatically handles duplicates.
5. Two pointers make consecutive digit extraction straightforward.

---

## 🚀 Final Learning

**Normalize → Store → Count**

A simple pattern that combines string processing and hashing to solve the problem efficiently.
