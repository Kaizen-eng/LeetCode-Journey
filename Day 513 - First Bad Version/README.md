# 🚀 LeetCode 278 — First Bad Version

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-278-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Day-513-purple?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-Binary%20Search-blue?style=for-the-badge" />
</p>

## 🧩 Problem Overview

You are given `n` versions of a product numbered from `1` to `n`.

A particular version is defective, and every version developed after it is also defective.

Using the provided API `isBadVersion(version)`, identify the **first bad version** while minimizing the number of API calls.

### 🎯 Objective

Find the smallest version `k` such that:

- Versions before `k` are good.
- Version `k` is bad.
- All versions after `k` are bad.

## 💡 Approach — Binary Search

Since all versions follow a monotonic pattern:

`Good → Good → Good → Bad → Bad → Bad`

We can apply Binary Search to efficiently locate the first bad version.

### ⚙️ Algorithm

1. Initialize `left = 1` and `right = n`.
2. Calculate the middle version using:

   `mid = left + (right - left) / 2`

3. Check whether `mid` is a bad version.
4. If it is bad, search the left half by updating `right = mid`.
5. Otherwise, search the right half by updating `left = mid + 1`.
6. Repeat until `left == right`.
7. Return `left` as the first bad version.

## 💻 Implementations

- **Java:** `Solution.java`
- **Python:** `Solution.py`

Both implementations use Binary Search and the provided `isBadVersion()` API.

## 🔍 Example Walkthrough

**Input:**
- `n = 10`
- `First bad version = 6`

| Step | Left | Right | Mid | Result |
|---|---:|---:|---:|---|
| 1 | 1 | 10 | 5 | Good |
| 2 | 6 | 10 | 8 | Bad |
| 3 | 6 | 8 | 7 | Bad |
| 4 | 6 | 7 | 6 | Bad |

**Output:** `6`

## 📊 Complexity Analysis

| Complexity | Value | Explanation |
|---|---|---|
| Time | `O(log n)` | Search space is halved in every iteration. |
| Space | `O(1)` | Only constant extra variables are used. |
| API Calls | `O(log n)` | Each iteration requires one API call. |

## 🧠 Key Takeaways

- Binary Search works beyond sorted arrays.
- Monotonic conditions can help identify boundaries efficiently.
- When `mid` is bad, retain it as a possible answer.
- When `mid` is good, eliminate it and everything before it.
- Use overflow-safe middle calculation.

## 🏁 Final Thoughts

A simple problem with an important lesson: Binary Search is not only about finding an element — it can also help locate the exact boundary where a condition changes.

**Day 513 completed! One more problem, one more step forward.** 🚀

---

<p align="center">
  <b>Consistency builds knowledge. Practice builds mastery.</b><br/>
  💻 Keep Learning • Keep Building • Keep Growing 🚀
</p>
