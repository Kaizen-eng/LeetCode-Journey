# 📝 Notes — First Bad Version

## 📌 Problem Details

- **LeetCode:** 278
- **Day:** 513
- **Difficulty:** Easy
- **Topic:** Binary Search
- **Pattern:** First Occurrence / Boundary Search

## 🧠 Core Concept

The versions follow a monotonic Boolean pattern:

`false, false, false, true, true, true`

Where:
- `false` = Good Version
- `true` = Bad Version

Our goal is to find the **first occurrence of true**.

## 🔍 Binary Search Logic

Initialize:

```text
left = 1
right = n
```

Calculate the middle:

```text
mid = left + (right - left) / 2
```

### Case 1: Middle version is bad

```text
right = mid
```

The first bad version might be `mid` itself or somewhere before it.

### Case 2: Middle version is good

```text
left = mid + 1
```

The first bad version must exist after `mid`.

### Termination

```text
while (left < right)
```

When both pointers meet:

```text
return left
```

## 📊 Dry Run

Given:

```text
n = 10
firstBad = 6
```

| Iteration | Left | Right | Mid | API Result |
|---|---:|---:|---:|---|
| 1 | 1 | 10 | 5 | Good |
| 2 | 6 | 10 | 8 | Bad |
| 3 | 6 | 8 | 7 | Bad |
| 4 | 6 | 7 | 6 | Bad |

Final Answer: `6`

## ⚡ Important Observations

1. `right = mid`, not `mid - 1`, because `mid` could be the answer.
2. `left = mid + 1` because a good version cannot be the first bad version.
3. `left < right` prevents unnecessary iterations.
4. The algorithm uses constant auxiliary space.
5. Every iteration reduces the search space approximately by half.

## ⏱️ Complexity

- **Time Complexity:** `O(log n)`
- **Space Complexity:** `O(1)`
- **API Calls:** At most `ceil(log₂(n))`

## ⚠️ Common Mistakes

- Using linear search instead of Binary Search.
- Accidentally eliminating `mid` when it is bad.
- Forgetting the `+1` when moving the left pointer.
- Using `(left + right) / 2` without considering integer overflow.
- Using `left <= right` with an incompatible boundary-update strategy.

## 💎 Key Learning

**Binary Search can locate a transition point in a monotonic sequence, not just search for a specific target.**

Today's pattern: Find the leftmost occurrence of a condition.
