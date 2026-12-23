# 🧩 LeetCode Day 504 – 2016. Maximum Difference Between Increasing Elements

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-2016-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-Array-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-Greedy-purple?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Day-504-ff69b4?style=for-the-badge" />
</p>

## 📌 Problem Statement

Given a **0-indexed integer array** `nums`, find the maximum difference between `nums[j]` and `nums[i]`, subject to:

- `0 <= i < j < n`
- `nums[i] < nums[j]`

Return the maximum difference. If no valid pair exists, return `-1`.

🔗 **LeetCode:** [2016. Maximum Difference Between Increasing Elements](https://leetcode.com/problems/maximum-difference-between-increasing-elements/)

---

## 💡 Example Walkthrough

**Example 1**

```text
Input:  nums = [7, 1, 5, 4]
Output: 4
```

Explanation:

The maximum valid difference is:

```text
nums[2] - nums[1]
= 5 - 1
= 4
```

**Example 2**

```text
Input:  nums = [9, 4, 3, 2]
Output: -1
```

Explanation:

No valid increasing pair exists.

**Example 3**

```text
Input:  nums = [1, 5, 2, 10]
Output: 9
```

Explanation:

```text
nums[3] - nums[0]
= 10 - 1
= 9
```

---

## 🐢 Approach 1 – Brute Force

**Technique:** Nested Loops

1. Initialize `maxDifference = -1`.
2. Iterate through every possible starting index `i`.
3. Iterate through every subsequent index `j`.
4. Check whether `nums[i] < nums[j]`.
5. Calculate the difference and update the maximum.
6. Return the maximum difference.

**Complexity Analysis**

- Time Complexity: `O(n²)` – Every valid pair is examined.
- Space Complexity: `O(1)` – Constant extra space.

---

## 🚀 Approach 2 – Optimized Single Pass

**Technique:** Greedy + Running Minimum

Instead of checking every possible pair, maintain the smallest element encountered so far.

For every current element:

1. Compare it with the smallest previous element.
2. If it is greater, calculate the difference.
3. Update the maximum difference.
4. Otherwise, update the minimum value.
5. Continue until the array ends.

**Key Insight:**

To maximize `nums[j] - nums[i]`, we should subtract the smallest possible previous element.

This eliminates the need for nested loops.

**Complexity Analysis**

- Time Complexity: `O(n)` – Only one traversal.
- Space Complexity: `O(1)` – Two variables are maintained.

---

## 📊 Approach Comparison

| Metric | Brute Force | Optimized |
|---|---|---|
| Technique | Nested Loops | Greedy |
| Time | O(n²) | O(n) |
| Space | O(1) | O(1) |
| Traversals | Multiple | Single |

---

## 💻 Implementations

| Language | Brute Force | Optimized |
|---|---|---|
| Java | Solution.java | Solution.java |
| Python | Solution.py | Solution.py |

---

## 🎯 Key Learnings

- Understanding ordered index constraints.
- Exploring all valid pairs using brute force.
- Optimizing nested loops using a running minimum.
- Applying greedy thinking to array problems.
- Maintaining constant auxiliary space.

---

<p align="center">
  <b>✨ Learn → Practice → Optimize → Repeat ✨</b>
  <br/>
  <b>One Problem at a Time. One Day at a Time. 🚀</b>
</p>
