
<h1 align="center">🌸 LeetCode Day 491 — 1859. Sorting the Sentence</h1>

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-1859-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-Array-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-String-purple?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Day-491-ff69b4?style=for-the-badge" />
</p>

<p align="center">
  <b>✨ 491 Days of Consistency | One Problem at a Time ✨</b>
</p>

---

## 📌 Problem Statement

A sentence consists of words separated by single spaces.
Each word contains a lowercase English word followed by a digit
representing its original position in the sentence.

Reconstruct the original sentence by arranging the words
according to their position numbers and removing the trailing digits.

🔗 **Problem Link:** [LeetCode 1859 — Sorting the Sentence](https://leetcode.com/problems/sorting-the-sentence/)

---

## 💡 Approach — Direct Indexing

Instead of using a sorting algorithm, we can directly place
each word into its correct position using an array.

### 🔍 Algorithm

1. Split the input sentence into individual words.
2. Create a result array of the same size.
3. Traverse each word:
   - Extract its last character to obtain the position.
   - Convert the 1-based position into a 0-based index.
   - Remove the trailing digit.
   - Place the word at its correct index.
4. Join the result array using spaces.

### 🧠 Key Insight

Since every word already contains its original position,
we don't need to sort anything!

We can directly access the correct array index.

---

## 🧪 Example

**Input:**
```text
"is2 sentence4 This1 a3"
```

**Output:**
```text
"This is a sentence"
```

**Reconstruction:**

| Position | Word |
|:---:|---|
| 1 | This |
| 2 | is |
| 3 | a |
| 4 | sentence |

---

## 💻 Implementations

| Language | Solution |
|---|---|
| ☕ Java | [Solution.java](Solution.java) |
| 🐍 Python | [Solution.py](Solution.py) |

---

## 📊 Complexity Analysis

Let `n` be the number of words and `L` be the total input string length.

| Operation | Complexity |
|---|---|
| Splitting the sentence | O(L) |
| Traversing and placing words | O(L) |
| Joining the result | O(L) |

**Time Complexity:** O(L)

**Auxiliary Space Complexity:** O(L)

The result array stores the reconstructed words, requiring O(L) space.

---

## 🎯 Key Takeaways

- Direct indexing can eliminate unnecessary sorting.
- Convert 1-based positions into 0-based array indices.
- `substring()` in Java and slicing in Python help remove trailing digits.
- `String.join()` and `" ".join()` make reconstruction simple.

---

<p align="center">
  <b>🌟 Day 491 Completed! 🌟</b>
  <br/>
  Another problem solved, another step forward!
  <br/>
  <b>Consistency Over Perfection. Always. 💙</b>
</p>
