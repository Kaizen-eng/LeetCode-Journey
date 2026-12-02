# 🧩 LeetCode 1832 — Check if the Sentence Is Pangram

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-1832-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Day-483-purple?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-Array-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-String-cyan?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Language-Java%20%7C%20Python-yellow?style=for-the-badge" />
</p>

## 🔗 Problem

**[1832. Check if the Sentence Is Pangram](https://leetcode.com/problems/check-if-the-sentence-is-pangram/)**

Given a string `sentence` containing only lowercase English letters, determine whether it is a pangram.

A **pangram** is a sentence that contains every letter of the English alphabet at least once.

Return `true` if the sentence is a pangram, otherwise return `false`.

### 🧪 Examples

**Example 1:**
```text
Input: sentence = "thequickbrownfoxjumpsoverthelazydog"
Output: true
```

**Example 2:**
```text
Input: sentence = "leetcode"
Output: false
```

## 💡 Approach 1 — Boolean Array + Final Verification

### 🧠 Intuition

Use a Boolean array of size 26 to represent all lowercase English letters.

- Initially, every position is `false`.
- Map each character to its corresponding index using `ch - 'a'`.
- Mark the corresponding position as `true`.
- Finally, verify whether all 26 positions are marked.

If any position remains `false`, the sentence is not a pangram.

### ☕ Java Implementation

```java
class Solution {
    public boolean checkIfPangram(String sentence) {

        boolean[] alphabet = new boolean[26];

        for (char ch : sentence.toCharArray()) {
            alphabet[ch - 'a'] = true;
        }

        for (boolean present : alphabet) {
            if (!present) {
                return false;
            }
        }

        return true;
    }
}
```

### 🐍 Python Implementation

```python
class Solution:
    def checkIfPangram(self, sentence: str) -> bool:

        alphabet = [False] * 26

        for ch in sentence:
            alphabet[ord(ch) - ord('a')] = True

        return all(alphabet)
```

## ⚡ Approach 2 — Boolean Array + Counter (Early Termination)

### 🧠 Intuition

Improve the previous approach by maintaining a counter for the number of unique alphabet characters encountered.

- Create a Boolean array of size 26.
- For every character, calculate its corresponding index.
- If the character has not appeared before, mark it and increment the counter.
- If the counter reaches 26, immediately return `true`.
- If the loop finishes without reaching 26, return `false`.

This avoids checking the entire alphabet array after processing the sentence and allows early termination.

### ☕ Java Implementation

```java
class Solution {
    public boolean checkIfPangram(String sentence) {

        boolean[] alphabet = new boolean[26];
        int count = 0;

        for (char ch : sentence.toCharArray()) {

            int index = ch - 'a';

            if (!alphabet[index]) {
                alphabet[index] = true;
                count++;
            }

            if (count == 26) {
                return true;
            }
        }

        return false;
    }
}
```

### 🐍 Python Implementation

```python
class Solution:
    def checkIfPangram(self, sentence: str) -> bool:

        alphabet = [False] * 26
        count = 0

        for ch in sentence:
            index = ord(ch) - ord('a')

            if not alphabet[index]:
                alphabet[index] = True
                count += 1

            if count == 26:
                return True

        return False
```

## 📊 Complexity Analysis

Let `n` represent the length of the input sentence.

| Approach | Time Complexity | Space Complexity |
|---|---|---|
| Boolean Array + Verification | O(n + 26) = O(n) | O(26) = O(1) |
| Boolean Array + Counter | O(n) | O(26) = O(1) |

**Why O(1) auxiliary space?**

The Boolean array always contains exactly 26 elements, regardless of the input size.

## 🎯 Key Takeaways

- Character arithmetic provides direct alphabet indexing.
- Boolean arrays efficiently track whether an element has appeared.
- Duplicate characters must not increase the unique character count.
- Early termination can avoid unnecessary iterations.
- Fixed-size auxiliary arrays provide constant space complexity.

## 🏁 Final Verdict

Both approaches achieve **O(n) time and O(1) auxiliary space**.

Approach 1 focuses on simplicity and readability, while Approach 2 introduces counter-based tracking and early termination.

**One problem. Two approaches. Four implementations. Continuous improvement.**

---

<p align="center">
  <b>💙 483 DAYS OF LEARNING. ONE STEP CLOSER TO MASTERY. 🚀</b>
</p>
