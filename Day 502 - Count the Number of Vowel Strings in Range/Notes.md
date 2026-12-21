# 📒 Day 502 — Problem-Solving Notes

## 2586. Count the Number of Vowel Strings in Range

**Difficulty:** Easy  
**Topics:** Strings, Arrays  
**Pattern:** Single Pass / Range Traversal

---

### 🧠 Core Observation

A word qualifies as a vowel string if:

- Its first character is a vowel.
- Its last character is a vowel.

Both conditions must be true.

We only need to inspect two characters per word.

### 🔑 Important Logic

```text
isVowel(word[0]) AND isVowel(word[word.length - 1])
```

Vowel set:

```text
a, e, i, o, u
```

### ⚙️ Algorithm

1. Initialize `count = 0`.
2. Traverse the array from `left` through `right`.
3. Check the first and last characters.
4. Increment the counter if both are vowels.
5. Return the counter.

### 🔍 Dry Run

```text
words = ["are", "amy", "u"]
left = 0
right = 2
```

| Word | First | Last | Valid? |
|---|---|---|---|
| are | a | e | Yes |
| amy | a | y | No |
| u | u | u | Yes |

Final count = **2**

### ⚠️ Edge Cases

| Case | Expected Result |
|---|---|
| Single-character vowel `"a"` | Count |
| Single-character consonant `"b"` | Skip |
| Both characters are vowels | Count |
| Starts with consonant | Skip |
| Ends with consonant | Skip |
| No valid words in range | 0 |
| `left == right` | Check only one word |

### ⏱️ Complexity

- **Time:** O(right - left + 1)
- **Auxiliary Space:** O(1)

### 💎 What I Learned

- Inclusive range traversal requires `i <= right`.
- Strings can be checked efficiently using character indexing.
- Logical AND (`&&`) ensures both conditions are satisfied.
- Simple problems are excellent opportunities to strengthen fundamentals.

---

**Day 502 Reminder:** Small improvements, repeated consistently, create significant progress. 🚀
