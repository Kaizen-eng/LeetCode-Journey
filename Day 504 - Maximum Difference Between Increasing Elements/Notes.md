# 📝 Day 504 – Problem-Solving Notes

## 🧩 Problem: Maximum Difference Between Increasing Elements

**LeetCode:** 2016  
**Difficulty:** Easy  
**Topics:** Array, Greedy  
**Date:** December 23, 2026

---

## 1️⃣ Understanding the Conditions

We need to maximize:

\[
nums[j] - nums[i]
\]

Subject to:

\[
i < j
\]

\[
nums[i] < nums[j]
\]

Two conditions must always be satisfied:

- The buying/starting element must occur before the current element.
- The current element must be strictly greater.

A larger element appearing before a smaller one cannot form a valid pair in reverse order.

---

## 2️⃣ Approach 1 – Brute Force

### 💡 Idea

Check every possible pair of indices and calculate the difference whenever both conditions are satisfied.

### Algorithm

1. Initialize the answer to `-1`.
2. Use an outer loop for index `i`.
3. Use an inner loop starting from `i + 1`.
4. Check whether `nums[i] < nums[j]`.
5. Update the maximum difference.
6. Return the answer.

### Dry Run

```text
nums = [7, 1, 5, 4]

i = 0 → 7
    No valid larger element after 7.

i = 1 → 1
    j = 2 → 5 - 1 = 4
    j = 3 → 4 - 1 = 3

i = 2 → 5
    j = 3 → 4
    Invalid because 5 > 4.

Maximum Difference = 4
```

### Complexity

- Time: O(n²)
- Space: O(1)

---

## 3️⃣ Approach 2 – Optimized Single Pass

### 💡 Core Observation

For any current element `nums[j]`, the maximum possible difference comes from subtracting the smallest element encountered before it.

Therefore, instead of examining all previous elements, we only need to remember their minimum.

### Algorithm

1. Initialize `minValue = nums[0]`.
2. Initialize `maxDifference = -1`.
3. Traverse the array from index `1`.
4. If the current element is greater than `minValue`:
   - Calculate the difference.
   - Update `maxDifference`.
5. Otherwise, update `minValue`.
6. Return `maxDifference`.

### Dry Run

```text
nums = [7, 1, 5, 4]

Initial:
minValue = 7
maxDifference = -1

Current = 1
1 < 7
Update minValue = 1

Current = 5
5 > 1
Difference = 5 - 1 = 4
maxDifference = 4

Current = 4
4 > 1
Difference = 4 - 1 = 3
maxDifference = 4

Final Answer = 4
```

### Complexity

- Time: O(n)
- Space: O(1)

---

## 4️⃣ Why Does the Optimized Approach Work?

For each index `j`, we want the largest possible value of:

\[
nums[j]-nums[i]
\]

where:

\[
0 \leq i < j
\]

The expression is maximized by selecting the smallest available `nums[i]`.

Maintaining the minimum previous value therefore gives us the best possible difference for every current index.

By examining every element exactly once, we guarantee that the global maximum is found.

### Important Implementation Detail

We compare the current element with `minValue` before updating the minimum.

This preserves the required index ordering:

\[
i < j
\]

It also ensures strict inequality because we only calculate a difference when:

\[
nums[j] > minValue
\]

---

## 5️⃣ Edge Cases

| Input | Expected Output | Reason |
|---|---:|---|
| `[9,4,3,2]` | -1 | Strictly decreasing |
| `[1,2]` | 1 | Smallest valid array |
| `[5,5,5]` | -1 | Equal values are invalid |
| `[1,5,2,10]` | 9 | Maximum difference is 10 - 1 |
| `[8,3,6,2,10]` | 8 | Maximum difference is 10 - 2 |

---

## 6️⃣ Final Comparison

| Property | Brute Force | Optimized |
|---|---|---|
| Traversal | Nested loops | Single loop |
| Time Complexity | O(n²) | O(n) |
| Space Complexity | O(1) | O(1) |
| Main Concept | Exhaustive Search | Running Minimum |
| Optimization | None | Greedy |

---

## 🧠 Key Takeaway

**When maximizing the difference between a current element and an earlier element, maintaining the minimum previous value can eliminate unnecessary comparisons.**

A simple observation transformed a quadratic solution into a linear-time solution.

✨ Think deeper. Write cleaner. Optimize smarter.
