# 📝 LeetCode 2506 — Notes

## 🔍 Core Observation

Two strings are similar if and only if their sets of distinct characters are identical.

Character order and frequency are irrelevant.

Example:

```text
"abca" → {a, b, c}
"cba"  → {a, b, c}
```

Both strings have the same character signature.

## 💡 Bitmasking Insight

Each lowercase English character gets one bit position.

```text
a → 0
b → 1
c → 2
...
z → 25
```

Set a bit using:

```java
mask |= (1 << (ch - 'a'));
```

Repeated characters do not affect the final mask.

## 🔄 Dry Run

Input:

```text
words = ["aba", "aabb", "abcd", "bac", "aabc"]
```

| Word | Character Set | Mask (binary) | Frequency Before |
|---|---|---|---|
| aba | {a,b} | 11 | 0 |
| aabb | {a,b} | 11 | 1 |
| abcd | {a,b,c,d} | 1111 | 0 |
| bac | {a,b,c} | 111 | 0 |
| aabc | {a,b,c} | 111 | 1 |

Count progression:

```text
aba   → count = 0
aabb  → count = 1
abcd  → count = 1
bac   → count = 1
aabc  → count = 2
```

Final Answer: **2**

## 🧮 Mathematical Insight

If a particular character signature appears K times, the number of pairs is:

\[
\frac{K(K-1)}{2}
\]

This is because every occurrence can pair with every other occurrence exactly once.

## ⚡ Complexity

Bitmasking + HashMap:

- Time: O(N × L)
- Space: O(N)

Character Set + HashMap:

- Expected Time: O(N × L)
- Space: O(N × L)

## 🏁 Important Takeaways

1. Use bitmasking when the character domain is small and fixed.
2. Use sets when clarity and flexibility matter more.
3. HashMap frequency counting avoids nested pair comparisons.
4. Count existing frequencies before updating the current signature.

**Remember:** Similarity is about character presence, not character repetition!
