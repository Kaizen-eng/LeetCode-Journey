# 📝 Notes — LeetCode 1957

## 🎯 Problem
Delete the minimum number of characters so that no three consecutive characters in the resulting string are equal.

## 🧠 Core Idea

Use a greedy approach to retain only the first two occurrences of every consecutive character group.

## ⚙️ Logic

Maintain:
- `count` → Number of consecutive occurrences.
- `result` → Stores the final fancy string.

For every character:

1. Compare it with the previous character in the original string.
2. If equal, increment `count`.
3. Otherwise, reset `count = 1`.
4. Append only if `count <= 2`.

## 🔑 Important Observation

We compare against the previous character in the original string.

Even when a character is skipped, subsequent occurrences must still be counted correctly.

Example:

```text
Input:  "aaaaa"
Output: "aa"
```

Only two consecutive occurrences are retained.

## 📊 Complexity

- Time Complexity: O(n)
- Space Complexity: O(n)

## 💡 What I Learned

- Greedy string processing.
- Consecutive character tracking.
- Efficient string construction using Java StringBuilder.
- Building strings efficiently using Python lists and join().

## 🏆 Pattern Recognition

**Problem Pattern:** Greedy + String Traversal

Whenever a problem requires limiting consecutive repetitions, tracking the current character and its frequency can provide a simple linear-time solution.
