# 🧠 Day 495 — Problem Notes

## 1374. Generate a String With Characters That Have Odd Counts

**Difficulty:** Easy  
**Topic:** String Construction  
**Date:** December 14, 2026

### 🔍 Core Observation

The problem requires every character appearing in the generated string to have an odd frequency.

We can achieve this using only two characters.

### 💡 Mathematical Insight

**When n is odd:**

A single character repeated `n` times already satisfies the condition.

**When n is even:**

An even number cannot be represented as one odd frequency.

Instead, divide it into two odd frequencies:

`n = (n - 1) + 1`

Both values are odd when `n` is even.

Therefore:

- `'a'` appears `n - 1` times.
- `'b'` appears once.

### 📌 Important Observations

1. We don't need all 26 lowercase English letters.
2. Two consecutive alphabetic characters are sufficient.
3. No sorting is necessary.
4. No frequency array or hashmap is necessary.
5. The solution is based entirely on parity.

### ⚡ Approaches Explored

| Approach | Technique |
|---|---|
| 1 | Direct String Construction |
| 2 | Iterative StringBuilder Construction |
| 3 | Python List Construction |
| 4 | Python String Repetition |

### 🎯 What We Learned

A simple mathematical observation can turn a seemingly complicated frequency problem into a straightforward construction problem.

**Remember:** When working with frequency constraints, think about the mathematical properties of the required counts before implementing a frequency-tracking algorithm.

---

**LeetCode Day 495 — COMPLETED!** 🔥
