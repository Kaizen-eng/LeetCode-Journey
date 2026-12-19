# 📝 LeetCode 1961 — Notes

<p align="center">
  <img src="https://img.shields.io/badge/Day-500-gold?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-Greedy-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Technique-String%20Traversal-purple?style=for-the-badge" />
</p>

## 💡 Intuition

The problem asks whether the target string `s` can be constructed by concatenating the first `k` words in the given array.

Instead of actually concatenating the strings, we can compare their characters directly.

We maintain a pointer `index` that tracks the next character position to match in `s`.

Every successful character comparison moves the pointer forward.

If a mismatch occurs or the concatenation becomes longer than `s`, the answer is `false`.

If a complete word finishes exactly when the pointer reaches the end of `s`, the answer is `true`.

## ⚙️ Algorithm

1. Initialize `index = 0`.
2. Iterate through each word in `words`.
3. Iterate through every character in the current word.
4. Check whether `index` is within the target string's bounds.
5. Compare `s[index]` with the current character.
6. Return `false` if they differ.
7. Increment `index` after a successful match.
8. After processing the complete word, check whether the target string has been matched entirely.
9. Return `true` if the lengths match exactly.
10. Otherwise, continue with the next word.
11. Return `false` if no valid prefix is found.

## 🔍 Dry Run

**Input:**
```text
s = "apple"
words = ["ap", "p", "le", "pie"]
```

| Iteration | Current Word | Index After Matching | Result |
|---|---|---:|---|
| 1 | `"ap"` | 2 | Continue |
| 2 | `"p"` | 3 | Continue |
| 3 | `"le"` | 5 | Return true |

The first three words construct `"apple"` exactly.

**Output:** `true`

## 🚨 Edge Cases

| Scenario | Expected Output |
|---|---|
| First word equals target | `true` |
| Multiple initial words form target | `true` |
| Character mismatch | `false` |
| Concatenation exceeds target length | `false` |
| All words are exhausted before matching | `false` |
| Target equals a prefix of a word but not the entire word | `false` |

## 📊 Complexity Analysis

Let `N` represent the length of `s` and `M` represent the total number of characters in `words`.

- **Time Complexity:** `O(min(N, M))` — The algorithm stops at the first mismatch, target completion, or first excess character.
- **Auxiliary Space Complexity:** `O(1)` — Only a constant-size pointer is maintained.

## 🎯 Important Observations

- The order of words cannot be changed.
- We must start from the first word.
- We cannot skip any word.
- A partial match inside a word is not sufficient.
- The target must match exactly at a word boundary.
- String concatenation is unnecessary.

## 🏆 Day 500 Reflection

The beauty of problem-solving is recognizing when a complicated operation can be replaced with a simple traversal.

A pointer, two nested loops, and a greedy decision are all we need.

**500 days of learning. Still curious. Still coding. Still growing.** 💙
