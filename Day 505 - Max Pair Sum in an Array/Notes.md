# 📝 Day 505 — Max Pair Sum in an Array

## 🔹 Problem: LeetCode 2815

**Difficulty:** Easy

**Topics:** Array | Greedy | Digit Manipulation

### 🎯 Core Observation

Two numbers can form a valid pair if their largest digits are equal.

To maximize the sum, we only need the two largest numbers belonging to the same maximum-digit group.

### 🔹 Largest Digit Extraction

A number's digits can be extracted using:

- `num % 10` → Extract the last digit.
- `num / 10` → Remove the last digit (integer division).

Maintain the maximum digit while processing the number.

### 🔹 Greedy Optimization

Use an array of size 10:

`maxValues[digit]` stores the largest previously encountered number whose largest digit is `digit`.

For every number:

1. Find its largest digit.
2. If a previous number exists in that group, calculate the sum.
3. Update the global maximum.
4. Store the larger number in that group.

### 🔹 Why Greedy Works

For any valid pair, both numbers belong to the same maximum-digit group.

Keeping only the largest previously encountered number in each group guarantees that pairing the current number with that stored value produces the largest possible sum involving the current number.

Therefore, checking every number once is sufficient.

### 🔹 Important Edge Cases

| Case | Expected Behavior |
|---|---|
| No matching maximum digits | Return `-1` |
| Only two numbers | Check whether their maximum digits match |
| Multiple matching numbers | Select the two largest |
| Repeated numbers | Valid if they occur at different indices |

### 🔹 Complexity

- **Time:** O(n × d)
- **Space:** O(1)

Where `d` is the maximum number of digits in an element.

### 💎 Key Learning

A fixed-size array can replace a HashMap when the key range is small and known.

**Remember:** Store only the information needed for future optimal decisions.
