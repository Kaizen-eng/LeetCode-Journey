# 📝 LeetCode 2716 – Minimize String Length
## 📅 Day 503 – Learning Notes

### 🔍 Core Observation

The minimum resulting string contains exactly one occurrence of every distinct character.

Therefore:

`Answer = Number of Distinct Characters`

Example:

```text
Input:  s = "aaabc"

Distinct characters: a, b, c

Output: 3
```

---

## 🧩 Approach 1 – Sorting + Duplicate Counting

### Algorithm

1. Convert the string into a character array.
2. Sort the array.
3. Initialize the count to 1.
4. Traverse from index 1.
5. Increment the count whenever the current character differs from the previous character.

### Example

```text
Input: "programming"

Sorted: "aggimmnoprr"

Unique characters: a, g, i, m, n, o, p, r

Output: 8
```

### Complexity

- Time: O(n log n)
- Auxiliary Space: O(n)

### Important Detail

The count starts at 1 because the given string is non-empty under the problem constraints.

---

## ⚡ Approach 2 – Bitmasking

### Algorithm

1. Initialize an integer mask to zero.
2. Calculate the bit position of each character.
3. Set the corresponding bit.
4. Count the set bits.

### Character Mapping

| Character | Bit Position |
|---|---:|
| a | 0 |
| b | 1 |
| c | 2 |
| ... | ... |
| z | 25 |

### Example

```text
Input: "aaabc"

a → bit 0
a → bit 0 (already set)
a → bit 0 (already set)
b → bit 1
c → bit 2

Unique set bits = 3

Output: 3
```

### Essential Operations

```java
mask |= (1 << (ch - 'a'));
Integer.bitCount(mask);
```

```python
mask |= (1 << (ord(ch) - ord('a')))
mask.bit_count()
```

### Complexity

- Time: O(n)
- Auxiliary Space: O(1)

---

## 🧠 Important Concepts Learned

1. Sorting-based duplicate detection.
2. Adjacent element comparison.
3. Bitwise OR (`|`).
4. Left shift (`<<`).
5. Bit counting.
6. Constant-space character tracking.

## ⚖️ Final Comparison

| Metric | Sorting | Bitmasking |
|---|---|---|
| Time | O(n log n) | O(n) |
| Space | O(n) | O(1) |
| Implementation | Simple | Slightly advanced |
| Optimization | Standard | Preferred |

### 💡 Final Learning

When the input domain is small and fixed, bitmasking can replace larger data structures with a compact integer representation.

**One problem. Two approaches. Four implementations. One more day of progress.**

🚀 Day 503 – Consistency over perfection!
