# 📝 Day 490 – Learning Notes

## 🧮 Problem
**1880. Check if Word Equals Summation of Two Words**

**Difficulty:** Easy

**Topics:** String, Math

## 💡 Core Concept

Each lowercase letter represents a digit:

`digit = character - 'a'`

| Character | Digit |
|---|---:|
| a | 0 |
| b | 1 |
| c | 2 |
| d | 3 |
| ... | ... |
| z | 25 |

## ⚙️ Arithmetic Conversion

```java
value = value * 10 + (ch - 'a');
```

- Multiplication by 10 shifts existing digits left.
- Character subtraction produces the corresponding digit.
- Addition appends the new digit.

## 🔍 Important Example

```text
Word: "acb"

a → 0
c → 2
b → 1

0 → 2 → 21

Final Value = 21
```

## ⚠️ Edge Cases

1. Words containing only `a` produce zero.
2. A single-character word maps directly to its digit.
3. Leading zeroes do not affect the numeric value.
4. Different words can represent the same numeric value.

## ⏱️ Complexity

- Time: O(N + M + K)
- Auxiliary Space: O(1)

## 🎯 What I Learned

- Using character arithmetic instead of lookup tables.
- Constructing numbers without intermediate strings.
- Applying decimal place shifting through multiplication.
- Reusing a helper function to avoid duplicate logic.

**Key Formula:**

`value = value * 10 + digit`

**Day 490: Another small problem, another big step forward! 🚀**
