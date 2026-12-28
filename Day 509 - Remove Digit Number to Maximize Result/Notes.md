# 📝 Day 509 – Notes
## LeetCode 2259: Remove Digit From Number to Maximize Result

### 🧠 Core Idea

The objective is to remove exactly one occurrence of a given digit while maximizing the resulting number.

We can solve this using a **Greedy Strategy** without generating every possible candidate.

### 🔑 Greedy Observation

Suppose we encounter the target digit:

1. If the next character is greater than the target digit, remove the current occurrence.
2. Otherwise, continue searching for a better occurrence.
3. Keep updating the removal index so that if no better position is found, the last occurrence is removed.

**Why does this work?**

A larger digit appearing immediately after the target digit should move one position to the left whenever possible.

If no such opportunity exists, removing the rightmost occurrence produces the maximum result.

### 🔬 Dry Run

**Input:**
```text
number = "76555"
digit = '5'
```

| Index | Character | Decision |
|---|---|---|
| 0 | 7 | Skip |
| 1 | 6 | Skip |
| 2 | 5 | Remember index 2 |
| 3 | 5 | Remember index 3 |
| 4 | 5 | Remember index 4 |

No occurrence is followed by a greater digit.

Therefore, remove the last occurrence.

**Output:**
```text
"7655"
```

### 🧪 Additional Test Cases

| number | digit | Output |
|---|---|---|
| "1231" | '1' | "231" |
| "551" | '5' | "51" |
| "76555" | '5' | "7655" |
| "1001" | '1' | "100" |
| "12345" | '3' | "1245" |
| "1111" | '1' | "111" |

### ⚙️ Complexity Analysis

- **Time Complexity:** O(n) – Only one traversal is required.
- **Auxiliary Space:** O(1) – A single integer variable stores the removal index.
- **Output Space:** O(n) – The resulting string is constructed using substrings.

### 🎯 Important Learning

The greedy strategy avoids checking every possible deletion.

Instead of comparing all candidate strings, we identify the optimal deletion position through a single traversal.

**One pass. One decision. Maximum result.** 🚀
