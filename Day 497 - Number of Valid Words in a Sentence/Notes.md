# 📝 LeetCode 2047 — Notes

**Day:** 497  
**Difficulty:** Easy  
**Topic:** String, Tokenization, Validation  
**Approach:** Single-Pass Token Validation

---

## 🧠 Core Idea

Split the sentence into individual tokens and validate each token independently.

A token is valid only when it satisfies all three constraints:

1. Only lowercase letters, hyphens, and punctuation are allowed.
2. At most one hyphen is permitted, and it must be surrounded by lowercase letters.
3. At most one punctuation mark is permitted, and it must appear at the end.

---

## 🔍 Validation Logic

### 1. Lowercase Letters

Characters between `a` and `z` are accepted.

### 2. Hyphen Validation

- Increment `hyphenCount`.
- Reject if more than one hyphen exists.
- Reject if the hyphen appears at the beginning or end.
- Check whether both neighboring characters are lowercase letters.

### 3. Punctuation Validation

- Accept only `!`, `.`, and `,`.
- Increment `punctuationCount`.
- Reject if more than one punctuation mark exists.
- Reject if punctuation is not the final character.

### 4. Invalid Characters

Any character that doesn't satisfy the above conditions immediately invalidates the token.

---

## ⚡ Important Edge Cases

| Input | Expected Result | Reason |
|:---|:---:|:---|
| `hello` | Valid | Lowercase letters |
| `a-b` | Valid | Correct hyphen placement |
| `a-b!` | Valid | Valid hyphen and punctuation |
| `-abc` | Invalid | Hyphen at beginning |
| `abc-` | Invalid | Hyphen at end |
| `a--b` | Invalid | Multiple hyphens |
| `hello!` | Valid | Punctuation at end |
| `hello!!` | Invalid | Multiple punctuation marks |
| `he!llo` | Invalid | Punctuation in middle |
| `123` | Invalid | Contains digits |
| `.` | Valid | Standalone punctuation |
| `!` | Valid | Standalone punctuation |
| `a-!` | Invalid | Hyphen isn't surrounded by lowercase letters |

---

## 🐛 Important Java Observation

Java's `String.split(" +")` can produce an empty token when the input starts with spaces.

For example:

```java
String sentence = " 06 t";
String[] tokens = sentence.split(" +");
```

The resulting array includes an empty token.

Since an empty token contains no invalid characters, a validation method that only uses a character traversal could accidentally classify it as valid.

**Solution:**

```java
if (!token.isEmpty() && isValid(token)) {
    count++;
}
```

Python's `sentence.split()` automatically ignores leading, trailing, and consecutive whitespace.

---

## ⏱️ Complexity Analysis

Let `n` be the total number of characters in the sentence.

- **Time Complexity:** O(n)
- **Space Complexity:** O(n) for tokenization.

---

## 💎 Key Takeaways

- Tokenization simplifies sentence processing.
- Character-level validation handles multiple constraints efficiently.
- Early returns avoid unnecessary traversal.
- Edge cases involving empty tokens are important.
- Different programming languages can handle string splitting differently.

---

<p align="center">
  <b>🚀 Day 497 — Learn. Analyse. Implement. Improve.</b>
</p>
