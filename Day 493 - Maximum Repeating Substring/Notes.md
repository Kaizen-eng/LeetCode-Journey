# 🧠 LeetCode Day 493 — Notes

## Maximum Repeating Substring

**Problem:** 1668  
**Difficulty:** Easy  
**Topics:** String, Dynamic Programming, String Matching

---

## 1. Problem Understanding

We are given:

- `sequence`: Main string.
- `word`: String that must be repeated consecutively.

Our objective is to determine the maximum number of consecutive repetitions of `word` that appear as a substring inside `sequence`.

### Example

```text
sequence = "abababab"
word = "ab"

ab       → 1 repetition
abab     → 2 repetitions
ababab   → 3 repetitions
abababab → 4 repetitions
```

Answer: `4`

---

## 2. Important Observation

The maximum possible repetition count cannot exceed:

\[
k_{\max} = \lfloor n/m \rfloor
\]

Where:

- `n` = sequence length.
- `m` = word length.

This provides an upper boundary for our search.

---

## 3. Approach 1 — Repeated Concatenation

**Technique:** Brute Force

### Logic

1. Initialize an empty string.
2. Append `word` during each iteration.
3. Check whether the generated string exists inside `sequence`.
4. Continue until the condition becomes false.
5. Return the repetition count.

### Java

```java
while (sequence.contains(repeated + word)) {
    repeated += word;
    count++;
}
```

### Python

```python
while repeated + word in sequence:
    repeated += word
    count += 1
```

**Complexity:**

- Time: O(kn + k²m)
- Space: O(km)

---

## 4. Approach 2 — Maximum-Bound Search

**Technique:** Reverse Brute Force

Instead of repeatedly constructing larger strings, calculate the maximum possible repetition count first.

### Logic

1. Calculate `sequence.length() / word.length()`.
2. Start searching from that maximum.
3. Construct the repeated word.
4. Check whether it exists inside `sequence`.
5. Return the first successful repetition count.

### Java

```java
int max = sequence.length() / word.length();

for (int k = max; k >= 1; k--) {
    if (sequence.contains(word.repeat(k))) {
        return k;
    }
}
```

### Python

```python
max_count = len(sequence) // len(word)

for k in range(max_count, 0, -1):
    if word * k in sequence:
        return k
```

**Complexity:**

- Time: O(k(n + km))
- Space: O(km)

---

## 5. Approach 3 — Dynamic Programming

**Technique:** Bottom-Up DP

This approach avoids repeatedly searching the entire string.

### State Definition

Let:

`dp[i]` represent the maximum number of consecutive repetitions of `word` ending at position `i - 1`.

### Transition

If the substring ending at position `i` matches `word`:

\[
dp[i] = dp[i-m] + 1
\]

Otherwise:

\[
dp[i] = 0
\]

Here, `m` is the length of `word`.

### Logic

1. Create a DP array of size `n + 1`.
2. Iterate from index `m` to `n`.
3. Compare the previous `m` characters with `word`.
4. If they match, extend the previous repetition count.
5. Maintain the maximum answer.

**Complexity:**

- Time: O(nm)
- Space: O(n)

---

## 6. Approach 4 — Greedy String Matching

**Technique:** Direct Matching

Instead of maintaining a DP array, examine possible starting positions directly.

### Logic

1. Iterate through every possible starting position.
2. Check whether `word` starts at that position.
3. If it matches, advance by `word.length()`.
4. Continue checking consecutive occurrences.
5. Update the maximum repetition count.

### Java

```java
for (int i = 0; i < sequence.length(); i++) {
    int count = 0;
    int j = i;

    while (sequence.startsWith(word, j)) {
        count++;
        j += word.length();
    }

    maxCount = Math.max(maxCount, count);
}
```

**Complexity:**

- Time: O(n²) conservative bound.
- Space: O(1).

---

## 7. Comparison

| Approach | Main Idea | Auxiliary Space |
|---|---|---|
| 1 | Build and search repeatedly | O(km) |
| 2 | Search from maximum possible count | O(km) |
| 3 | Extend previous matching repetitions | O(n) |
| 4 | Explore consecutive matches from each position | O(1) |

## 8. Key Takeaways

- String searching is convenient but can involve repeated work.
- Mathematical bounds can reduce unnecessary iterations.
- Dynamic Programming stores previously calculated results.
- Greedy matching can solve problems without additional arrays.
- Choosing the right approach depends on time and space requirements.

---

**Day 493 Complete!**

Keep learning. Keep experimenting. Keep optimizing. 🚀
