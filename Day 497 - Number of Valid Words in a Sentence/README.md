# 🟣 LeetCode 2047 — Number of Valid Words in a Sentence

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-2047-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-String-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Day-497-purple?style=for-the-badge" />
</p>

## 📌 Problem Statement

Given a string `sentence`, return the number of valid words in the sentence.

A sentence consists of lowercase English letters, digits, hyphens, punctuation marks (`!`, `.`, `,`), and spaces.

A token is considered a valid word if it satisfies all three conditions:

1. Contains only lowercase letters, hyphens, and punctuation marks. Digits are not allowed.
2. Contains at most one hyphen. If present, it must be surrounded by lowercase letters.
3. Contains at most one punctuation mark, and it must appear at the end of the token.

## 💡 Approach: Single-Pass Token Validation

We split the sentence into individual tokens and validate each token independently.

For every token, we maintain:

- `hyphenCount`: Tracks the number of hyphens.
- `punctuationCount`: Tracks the number of punctuation marks.
- `isValid`: Determines whether the token satisfies all validation rules.

### 🔍 Validation Rules

| Character | Validation |
|:---|:---|
| Lowercase letter (`a-z`) | Allowed |
| Hyphen (`-`) | At most one, surrounded by lowercase letters |
| Punctuation (`!`, `.`, `,`) | At most one, appearing at the end |
| Digit (`0-9`) | Invalid |
| Any other character | Invalid |

### ⚙️ Algorithm

1. Split the sentence into individual tokens.
2. Initialize the valid word counter.
3. Iterate through every token.
4. Traverse each token character by character.
5. Validate lowercase letters, hyphens, and punctuation marks.
6. Reject a token immediately when any condition fails.
7. Increment the counter for every valid token.
8. Return the final count.

## 🧪 Example

**Input:**
```text
sentence = "cat and dog a-b hello! 123 abc- . !"
```

**Validation:**

| Token | Result | Explanation |
|:---|:---:|:---|
| `cat` | ✅ | Valid lowercase letters |
| `and` | ✅ | Valid lowercase letters |
| `dog` | ✅ | Valid lowercase letters |
| `a-b` | ✅ | Correct hyphen placement |
| `hello!` | ✅ | Punctuation at the end |
| `123` | ❌ | Contains digits |
| `abc-` | ❌ | Hyphen at the end |
| `.` | ✅ | Valid standalone punctuation |
| `!` | ✅ | Valid standalone punctuation |

**Output:**
```text
7
```

## ⏱️ Complexity Analysis

Let `n` represent the total length of the sentence.

| Complexity | Value | Explanation |
|:---|:---:|:---|
| Time | O(n) | Every character is inspected at most once. |
| Space | O(n) | Tokenization requires additional storage. |

## 🧠 Key Learnings

- String tokenization and character-level validation.
- Applying multiple validation conditions in a single traversal.
- Using counters to enforce character restrictions.
- Early returns for efficient invalid-token detection.
- Handling leading spaces and empty tokens in Java.

## 💻 Implementations

- `Solution.java` — Java implementation.
- `Solution.py` — Python implementation.
- `Notes.md` — Approach, validation rules, edge cases, and complexity analysis.

---

<p align="center">
  <b>✨ Day 497 — Another Problem Solved, Another Step Forward! ✨</b>
</p>

<p align="center">
  <i>Consistency compounds. Keep learning, keep building. 🚀</i>
</p>
