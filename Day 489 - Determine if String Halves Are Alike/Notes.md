# 📝 Notes — LeetCode 1704

## Determine if String Halves Are Alike

**Day:** 489  
**Difficulty:** Easy  
**Topic:** String  
**Approach:** Two Counter Traversal

---

## 🧠 Core Idea

The objective is to determine whether both halves of a string contain an equal number of vowels.

Instead of comparing the actual characters, we only need to compare their vowel frequencies.

## 🔹 Algorithm

1. Calculate the midpoint of the string.
2. Initialize two counters:
   - `a_count = 0`
   - `b_count = 0`
3. Traverse the first half and increment `a_count` whenever a vowel is encountered.
4. Traverse the second half and increment `b_count` whenever a vowel is encountered.
5. Return whether both counters are equal.

## 🔍 Important Implementation Details

### Java

```java
"aeiouAEIOU".indexOf(c) != -1
```

- `indexOf()` returns the position of a matching character.
- It returns `-1` when the character is absent.
- Checking against `-1` identifies vowels.

### Python

```python
char.lower() in "aeiou"
```

- `lower()` converts uppercase characters to lowercase.
- The `in` operator checks whether the character exists in the vowel string.

### Loop Boundaries

For a string of length `n`:

**First half:**
```java
for (int i = 0; i < n / 2; i++)
```

**Second half:**
```java
for (int i = n / 2; i < n; i++)
```

The second loop must continue until `i < n`, ensuring that every character in the second half is examined.

## 🧪 Dry Run

**Input:** `"textbook"`

| Character | Half | Vowel? | Counter |
|---|---|---|---|
| t | A | No | 0 |
| e | A | Yes | 1 |
| x | A | No | 1 |
| t | A | No | 1 |
| b | B | No | 0 |
| o | B | Yes | 1 |
| o | B | Yes | 2 |
| k | B | No | 2 |

Final comparison:

```text
a_count = 1
b_count = 2

1 == 2 → false
```

## ⏱️ Complexity Analysis

- **Time Complexity:** O(n)
  - Both loops together visit exactly `n` characters.
- **Auxiliary Space Complexity:** O(1)
  - Only two counters and a midpoint are maintained.

## 💎 Lessons Learned

- A string can be divided logically without creating separate substring objects.
- Built-in string operations simplify character classification.
- Correct loop boundaries are essential to avoid skipping an entire segment.
- Comparing aggregate counts can be simpler than comparing individual elements.

---

**Day 489 Complete! 🐰**

Another small problem, another opportunity to sharpen our fundamentals.
