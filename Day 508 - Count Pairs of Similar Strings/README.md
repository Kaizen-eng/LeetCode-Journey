# 🧩 LeetCode 2506 — Count Pairs of Similar Strings

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge)
![Topic](https://img.shields.io/badge/Topic-Bit%20Manipulation-blue?style=for-the-badge)
![Language](https://img.shields.io/badge/Language-Java%20%7C%20Python-orange?style=for-the-badge)
![Day](https://img.shields.io/badge/Day-508-purple?style=for-the-badge)

## 📌 Problem Statement

Given a **0-indexed string array** `words`, two strings are considered similar if they contain exactly the same distinct characters.

Return the number of pairs `(i, j)` such that:

- `0 <= i < j < words.length`
- `words[i]` and `words[j]` are similar.

Character order and frequency do not matter.

## 💡 Examples

**Example 1**

```text
Input: words = ["aba","aabb","abcd","bac","aabc"]

Output: 2
```

**Explanation:**

The similar pairs are:
- ("aba", "aabb")
- ("bac", "aabc")

**Example 2**

```text
Input: words = ["aabb","ab","ba"]

Output: 3
```

**Example 3**

```text
Input: words = ["nba","cba","dba"]

Output: 0
```

## 🧠 Approach 1 — Bitmasking + HashMap

### Intuition

Since the strings contain lowercase English letters, we can represent the presence of each character using a 26-bit integer.

- Each character corresponds to one bit.
- Set the corresponding bit whenever a character appears.
- Repeated characters do not change the mask.
- Identical masks represent similar strings.

Use a HashMap to maintain the frequency of previously encountered masks.

For every word:
1. Generate its bitmask.
2. Retrieve the number of previously encountered identical masks.
3. Add that frequency to the answer.
4. Increment the mask's frequency.

### Java Implementation

```java
class Solution {
    public int similarPairs(String[] words) {
        Map<Integer, Integer> map = new HashMap<>();
        int count = 0;

        for (String word : words) {
            int mask = 0;

            for (char ch : word.toCharArray()) {
                mask |= (1 << (ch - 'a'));
            }

            count += map.getOrDefault(mask, 0);
            map.put(mask, map.getOrDefault(mask, 0) + 1);
        }

        return count;
    }
}
```

### Python Implementation

```python
class Solution:
    def similarPairs(self, words: List[str]) -> int:
        freq = {}
        count = 0

        for word in words:
            mask = 0

            for ch in word:
                mask |= (1 << (ord(ch) - ord('a')))

            count += freq.get(mask, 0)
            freq[mask] = freq.get(mask, 0) + 1

        return count
```

### Complexity Analysis

- **Time Complexity:** O(N × L)
- **Space Complexity:** O(N)

Where:
- N = Number of words.
- L = Maximum length of a word.

## 🧠 Approach 2 — Character Set + HashMap

### Intuition

A set automatically removes duplicate characters.

Therefore, converting every word into a character set gives us a unique representation of its distinct characters.

We can use a HashMap to count the frequency of these sets.

### Java Implementation

```java
class Solution {
    public int similarPairs(String[] words) {
        Map<Set<Character>, Integer> map = new HashMap<>();
        int count = 0;

        for (String word : words) {
            Set<Character> set = new HashSet<>();

            for (char ch : word.toCharArray()) {
                set.add(ch);
            }

            count += map.getOrDefault(set, 0);
            map.put(set, map.getOrDefault(set, 0) + 1);
        }

        return count;
    }
}
```

### Python Implementation

```python
class Solution:
    def similarPairs(self, words: List[str]) -> int:
        freq = {}
        count = 0

        for word in words:
            key = frozenset(word)

            count += freq.get(key, 0)
            freq[key] = freq.get(key, 0) + 1

        return count
```

### Complexity Analysis

- **Time Complexity:** O(N × L) expected.
- **Space Complexity:** O(N × L) in the general case.

## ⚖️ Approach Comparison

| Feature | Bitmasking | Character Set |
|---|---|---|
| Representation | Integer | Set |
| Duplicate handling | Automatic | Automatic |
| Lookup | Integer hash | Set hash |
| Efficiency | Excellent | Good |
| Readability | Moderate | High |

## 🎯 Key Takeaways

- Character frequency does not matter; only distinct characters matter.
- Bitmasking provides a compact representation of character presence.
- HashMap frequency counting avoids unnecessary pairwise comparisons.
- When a signature appears K times, it contributes K × (K - 1) / 2 similar pairs.

## 🚀 Final Verdict

**Bitmasking + HashMap** is our optimized solution.

Instead of comparing every possible pair, we identify matching character signatures and count their frequencies in a single traversal.

**One word, one mask, one lookup — efficient problem solving!** 💡
