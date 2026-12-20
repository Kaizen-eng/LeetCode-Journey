# 📝 Day 501 — Notes
## LeetCode 2351: First Letter to Appear Twice

### 🎯 Core Concept

Find the character whose second occurrence appears earliest in the string.

### 1️⃣ Brute Force

**Logic:**
- Select the current character.
- Compare it with every character before it.
- Return immediately when a match is found.

**Pseudocode:**

```text
FOR i from 0 to n-1:
    FOR j from 0 to i-1:
        IF s[i] == s[j]:
            RETURN s[i]
```

**Complexity:**
- Time: O(n²)
- Space: O(1)

### 2️⃣ Optimized — Hash Set

**Logic:**
- Maintain a set of visited characters.
- Check whether the current character already exists.
- Return it if found; otherwise insert it.

**Pseudocode:**

```text
seen = empty set

FOR each character ch in s:
    IF ch exists in seen:
        RETURN ch

    ADD ch to seen
```

**Complexity:**
- Time: O(n) average
- Space: O(1), bounded by 26 lowercase letters.

### 3️⃣ Java — Boolean Array

```java
boolean[] seen = new boolean[26];

int index = ch - 'a';
```

Character-to-index mapping:

| Character | Index |
|---|---:|
| a | 0 |
| b | 1 |
| c | 2 |
| ... | ... |
| z | 25 |

**Why use an array?**

- Direct indexing.
- No hashing required.
- Fixed memory allocation.
- O(1) lookup and update.

### 4️⃣ Python — Set

```python
seen = set()

if ch in seen:
    return ch

seen.add(ch)
```

Python sets provide average O(1) membership checking and insertion.

### 🔍 Dry Run

Input: `"abccbaacz"`

| Step | Character | Operation |
|---|---|---|
| 1 | a | Insert |
| 2 | b | Insert |
| 3 | c | Insert |
| 4 | c | Already exists → Return |

Output: `"c"`

### ⚖️ Complexity Comparison

| Approach | Time | Space |
|---|---|---|
| Brute Force | O(n²) | O(1) |
| Python Set | O(n) average | O(1) |
| Java Boolean Array | O(n) | O(1) |

### 💎 Important Observations

1. Returning immediately guarantees the earliest second occurrence.
2. The order of traversal is essential.
3. A fixed alphabet allows constant auxiliary space.
4. Hashing avoids repeated comparisons.
5. Array indexing can be more lightweight than hashing when the key range is known.

### 🧠 Final Learning

**Brute Force teaches us how to solve the problem. Optimization teaches us how to solve it efficiently.**

Day 501 — Keep building. Keep improving. 🚀
