
<h1 align="center">🚀 LeetCode Day 480</h1>

<h2 align="center">830. Positions of Large Groups</h2>

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-830-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-String-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Technique-Two%20Pointers-purple?style=for-the-badge" />
</p>

---

## 📌 Problem Statement

A string is made up of lowercase English letters.

A **large group** is a consecutive group of the same character that has a length of 3 or more.

Return an array containing the starting and ending positions of every large group.

The positions must be returned in increasing order.

🔗 **Problem Link:** [LeetCode 830](https://leetcode.com/problems/positions-of-large-groups/)

---

## 🧪 Examples

**Example 1**

Input:
```text
s = "abbxxxxzzy"
```

Output:
```text
[[3,6]]
```

Explanation:
The substring `"xxxx"` forms a large group from index 3 to 6.

**Example 2**

Input:
```text
s = "abc"
```

Output:
```text
[]
```

Explanation:
No character appears consecutively three or more times.

**Example 3**

Input:
```text
s = "abcdddeeeeaabbbcd"
```

Output:
```text
[[3,5],[6,9],[12,14]]
```

---

## 💡 Approach 1: Frequency Counting

### Intuition

Traverse the string while maintaining the frequency of consecutive identical characters.

1. Initialize a counter for each consecutive group.
2. Continue counting while characters remain identical.
3. When a different character appears, check the previous group's frequency.
4. If its frequency is at least 3, record its starting and ending indices.
5. Repeat until the string is completely traversed.

### Complexity Analysis

| Metric | Complexity |
|---|---|
| Time | O(n) |
| Auxiliary Space | O(1) |
| Output Space | O(k) |

---

## ⚡ Approach 2: Two Pointers

### Intuition

Use two pointers to identify consecutive groups efficiently.

- `i` marks the beginning of the current group.
- `j` scans forward until a different character is found.
- The group length is `j - i`.
- If the length is at least 3, store `[i, j - 1]`.
- Move `i` to `j` and continue.

### Complexity Analysis

| Metric | Complexity |
|---|---|
| Time | O(n) |
| Auxiliary Space | O(1) |
| Output Space | O(k) |

---

## 📊 Approach Comparison

| Feature | Frequency Counting | Two Pointers |
|---|---|---|
| Traversal | Single pass | Single pass |
| Time | O(n) | O(n) |
| Auxiliary Space | O(1) | O(1) |
| Technique | Consecutive frequency | Boundary detection |
| Optimal | Yes | Yes |

---

## 🧠 Key Takeaways

- Consecutive frequency counting avoids unnecessary HashMaps.
- Two pointers efficiently identify group boundaries.
- Always remember that the ending index is `j - 1`.
- Both approaches process each character only once.

---

## 🏁 Final Verdict

Two approaches. One linear traversal. Constant auxiliary space.

**The simplest solution is often the smartest one.**

---

<p align="center">
  <b>🔥 Day 480 Completed!</b>
</p>

<p align="center">
  Consistency • Logic • Progress
</p>
