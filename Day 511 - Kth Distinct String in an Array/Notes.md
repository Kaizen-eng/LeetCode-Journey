# 🧠 Day 511 — Problem-Solving Notes

## 2053. Kth Distinct String in an Array

**Difficulty:** Easy  
**Primary Technique:** HashMap / Dictionary  
**Supporting Concept:** Frequency Counting + Array Traversal

---

## 1. Understanding the Problem

We need to find the kth string that appears exactly once in the given array.

There are two important conditions:

1. A string must occur exactly once.
2. Its position must be determined by its original appearance in the array.

The second condition is important because the order of distinct strings matters.

## 2. Core Observation

A frequency map tells us whether a string is distinct, but it does not provide the required original array ordering when iterated over.

Therefore, we use the original array for the second traversal.

**The original array is our ordering mechanism.**

## 3. Algorithm

**Pass 1 — Frequency Counting**

1. Initialize an empty HashMap.
2. Traverse every string in the array.
3. Increment its frequency.

**Pass 2 — Finding the Kth Distinct String**

1. Traverse the original array again.
2. Check whether the current string's frequency equals `1`.
3. If distinct, decrement `k`.
4. If `k == 0`, return the current string.
5. If traversal finishes, return an empty string.

## 4. Dry Run

**Input:**
```text
arr = ["x", "y", "z", "x", "a", "b"]
k = 2
```

**Frequency Map:**
```text
x → 2
y → 1
z → 1
a → 1
b → 1
```

**Second Traversal:**

| Index | String | Frequency | Action | k |
|:---:|:---:|:---:|:---|:---:|
| 0 | x | 2 | Skip | 2 |
| 1 | y | 1 | First distinct | 1 |
| 2 | z | 1 | Second distinct | 0 |

**Result:** `"z"`

## 5. Why Two Traversals?

The first traversal establishes the frequency of every string.

The second traversal identifies distinct strings in their original order.

Trying to retrieve the answer by iterating over a regular HashMap would not reliably preserve the required array ordering.

## 6. Edge Cases

| Scenario | Expected Behaviour |
|:---|:---|
| All strings occur once | Return the kth string |
| All strings are repeated | Return `""` |
| Only one distinct string exists | Return it only when k = 1 |
| Fewer than k distinct strings | Return `""` |
| Repeated strings appear between distinct strings | Skip repeated strings |
| k = 1 | Return the first distinct string |

## 7. Complexity Analysis

Let `n` represent the number of strings and `L` their maximum length.

- **Time Complexity:** O(n × L) expected.
- **Space Complexity:** O(n × L).

The map stores at most n distinct keys, and string hashing/comparison depends on string length.

## 8. What We Learned

- HashMaps are effective for frequency-based problems.
- Frequency and ordering are two separate concerns.
- A second traversal can preserve ordering without sorting.
- Simple algorithms can be both readable and efficient.

---

### 🏁 Final Insight

**Count first. Traverse in order. Return when the target is reached.**

Another problem solved, another concept strengthened.

**LeetCode Day 511 — Keep Building! 🔥**
