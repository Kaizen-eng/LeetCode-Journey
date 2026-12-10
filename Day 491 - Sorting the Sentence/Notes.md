
# 📝 Day 491 — Sorting the Sentence

## 🔗 Problem
**LeetCode 1859 — Sorting the Sentence**

**Difficulty:** Easy

**Topics:** Array, String

---

## 💭 Intuition

Every word contains a digit at its end that represents
its original position in the sentence.

Instead of sorting the words, we can use that position
to place each word directly into a result array.

This makes the solution straightforward and efficient.

## ⚙️ Algorithm

1. Split the sentence into words.
2. Initialize a result array with the same number of elements.
3. Traverse every word.
4. Extract the final digit.
5. Convert the position into a zero-based index.
6. Remove the trailing digit.
7. Store the remaining word at the corresponding index.
8. Join all elements with a single space.

---

## 🔑 Important Concepts

### 1. Character Arithmetic in Java

```java
int position = word.charAt(word.length() - 1) - '1';
```

Subtracting `'1'` converts a 1-based digit into
a zero-based array index.

For example:

'1' - '1' = 0
'2' - '1' = 1
'3' - '1' = 2

### 2. Removing the Trailing Digit

Java:
```java
String actualWord = word.substring(0, word.length() - 1);
```

Python:
```python
actual_word = word[:-1]
```

### 3. Joining the Words

Java:
```java
String.join(" ", result);
```

Python:
```python
" ".join(result)
```

---

## 🧪 Dry Run

Input:
```text
"is2 sentence4 This1 a3"
```

| Word | Position | Index | Stored Value |
|---|---:|---:|---|
| is2 | 2 | 1 | is |
| sentence4 | 4 | 3 | sentence |
| This1 | 1 | 0 | This |
| a3 | 3 | 2 | a |

Result Array:
```text
["This", "is", "a", "sentence"]
```

Final Output:
```text
"This is a sentence"
```

---

## ⏱️ Complexity Analysis

Let:
- n = Number of words
- L = Total number of characters in the input sentence

**Time Complexity:** O(L)

- Splitting: O(L)
- Traversal and placement: O(L)
- Joining: O(L)

**Auxiliary Space Complexity:** O(L)

The words and result array require linear storage.

---

## 💎 Key Learning

When the input already provides positional information,
sorting may be unnecessary.

Direct indexing allows us to place elements immediately
at their intended positions.

**Remember:** Think before sorting. Sometimes the answer
is already hiding in the input!

---

🌟 Day 491 — Completed!
