# 📝 Notes — LeetCode 1576

## Replace All ?'s to Avoid Consecutive Repeating Characters

<p align="center">
  <img src="https://img.shields.io/badge/Day-482-blueviolet?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Pattern-Greedy-orange?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
</p>

---

## 1. Core Observation 💡

A question mark only needs to be different from its immediate neighbours.

For a position `i`, a valid replacement `ch` must satisfy:

```java
(i == 0 || arr[i - 1] != ch) &&
(i == arr.length - 1 || arr[i + 1] != ch)
```

In Python:

```python
(i == 0 or arr[i - 1] != ch) and \
(i == len(arr) - 1 or arr[i + 1] != ch)
```

Both conditions must be true.

---

## 2. Greedy Strategy 🧠

- Start from the first character.
- Skip characters that are not `?`.
- For every `?`, try letters from `a` to `z`.
- Select the first character that differs from both neighbours.
- Replace it immediately.
- Continue traversing.

### Why does this always work?

There are only two possible forbidden characters at each position.

With 26 available lowercase letters, a valid replacement is guaranteed.

---

## 3. Dry Run 🔍

Input:

```text
s = "a?c"
```

| Step | Index | Action | Current String |
|---|---:|---|---|
| 1 | 0 | Keep `a` | a?c |
| 2 | 1 | Reject `a` and `c`, choose `b` | abc |
| 3 | 2 | Keep `c` | abc |

Output:

```text
"abc"
```

---

## 4. Edge Cases 🧪

| Input | Possible Output | Reason |
|---|---|---|
| `"?"` | `"a"` | Single character |
| `"??"` | `"ab"` | Adjacent characters must differ |
| `"???"` | `"aba"` | Alternating replacements |
| `"a??"` | `"aba"` | Previous replacement matters |
| `"?a?"` | `"bab"` | Both neighbours constrain replacements |
| `"abc"` | `"abc"` | No replacements needed |

---

## 5. Complexity Analysis ⚡

Let `n` represent the length of the string.

- **Time Complexity:** O(26 × n) = O(n)
- **Auxiliary Space:** O(1)
- **Total Space:** O(n), due to the mutable character array/list.

The alphabet has a fixed size, so the inner loop takes constant time.

---

## 6. Java vs Python 🐍☕

| Operation | Java | Python |
|---|---|---|
| Mutable characters | `s.toCharArray()` | `list(s)` |
| Length | `arr.length` | `len(arr)` |
| Alphabet iteration | `'a'` to `'z'` | `'abcdefghijklmnopqrstuvwxyz'` |
| Character replacement | `arr[i] = ch` | `arr[i] = ch` |
| String conversion | `new String(arr)` | `''.join(arr)` |

---

## 7. Important Learnings 🎯

1. Greedy algorithms are useful when local decisions preserve future feasibility.
2. Neighbour-based constraints can often be solved with a single traversal.
3. In-place modifications can simplify subsequent decisions.
4. A large fixed choice set makes finding a valid candidate straightforward.

---

<p align="center">
  <b>Day 482 — One more pattern understood. 🚀</b>
</p>
