# 📝 Day 485 — Learning Notes
## LeetCode 2278: Percentage of Letter in String

### ✦ 1. Core Observation

We need to calculate the percentage of occurrences of a particular character in a string.

The mathematical formula is:

\[
\text{Percentage} = \frac{\text{Count}}{\text{String Length}} \times 100
\]

Since the answer must be rounded down, we discard the fractional portion.

### ✦ 2. Traversal Strategy

- Start with `count = 0`.
- Iterate through the string.
- Compare every character with the target character.
- Increment the counter whenever a match is found.

### ✦ 3. Java — Integer Division Trap

An important language-specific observation from today's problem!

```java
int count = 2;
int n = 6;

System.out.println((count / n) * 100);      // 0
System.out.println((count * 100) / n);      // 33
```

**Why?**

When both operands are integers, Java performs integer division and discards the decimal portion immediately.

Therefore, multiplication must happen before division.

### ✦ 4. Python — Division Behaviour

```python
count = 2
n = 6

print((count / n) * 100)    # 33.333...
print((count * 100) // n)  # 33
```

- `/` performs floating-point division.
- `//` performs floor division.
- `int()` truncates a positive floating-point number toward zero.

Both calculation styles give the expected result here.

### ✦ 5. Complexity Analysis

| Metric | Complexity |
|---|---|
| Time Complexity | O(n) |
| Auxiliary Space | O(1) |

We traverse the string exactly once and maintain only a counter and a few variables.

### ✦ 6. Edge Cases

| Input | Expected Output |
|---|---:|
| `"foobar"`, `'o'` | 33 |
| `"jjjjj"`, `'k'` | 0 |
| `"aaaa"`, `'a'` | 100 |
| `"abcde"`, `'a'` | 20 |

### ✦ 7. Today's Takeaway

**Never overlook the order of arithmetic operations when working with integer division.**

A mathematically correct expression can produce an unexpected result depending on the programming language and operand types.

---

<p align="center">
  <b>✦ LEARN • PRACTICE • OPTIMIZE • REPEAT ✦</b>
</p>
