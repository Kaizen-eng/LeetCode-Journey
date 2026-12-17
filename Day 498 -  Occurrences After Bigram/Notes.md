# 🧠 LeetCode 1078 — Occurrences After Bigram
### 📅 Day 498 | 🟢 Easy | String

## 🔍 Understanding the Problem

We are given three things:

- `text` — A sentence containing multiple words.
- `first` — The first word of the required pattern.
- `second` — The second word of the required pattern.

Our task is to find every word that immediately follows the consecutive pair:

`first → second → third`

The third word is what we need to collect.

## 💡 Core Observation

We don't need to search for individual words independently.

Instead, we examine three consecutive positions at a time.

For every valid index `i`, we check:

```text
arr[i]     == first
arr[i + 1] == second
```

If both conditions are true, `arr[i + 2]` is our answer.

## ⚙️ Algorithm

1. Split the sentence into words.
2. Create an empty result collection.
3. Iterate from index `0` to `n - 3`.
4. Compare the current word with `first`.
5. Compare the next word with `second`.
6. If both match, append the third word.
7. Return the result.

## ☕ Java Implementation Details

- `String.split(" ")` separates the sentence into words.
- `.equals()` compares String contents.
- `ArrayList<String>` dynamically stores matching words.
- `toArray(new String[0])` converts the result into a String array.

**Important:** Java String comparisons should use `.equals()` rather than `==` when comparing contents.

## 🐍 Python Implementation Details

- `text.split()` separates the sentence into words.
- `==` compares String contents.
- `list.append()` adds matching words to the result.
- Python allows us to return the resulting list directly.

## ⚠️ Important Edge Cases

| Scenario | Expected Behaviour |
|:---|:---|
| Multiple matching bigrams | Collect every third word. |
| No matching bigram | Return an empty array/list. |
| Bigram at the beginning | Correctly collect the third word. |
| Bigram near the end | Ensure a third word exists. |
| Repeated words | Include every valid occurrence. |

## ⏱️ Complexity Analysis

Let `n` represent the number of words.

- **Time Complexity:** O(n)
- **Auxiliary Space Complexity:** O(n), including the split word array and result collection.

## 🎯 Key Takeaway

The important part of this problem is recognizing a fixed-length consecutive pattern.

By checking three adjacent positions during a single traversal, we can identify every valid occurrence efficiently.

**Think in patterns, traverse once, collect all matches!**
