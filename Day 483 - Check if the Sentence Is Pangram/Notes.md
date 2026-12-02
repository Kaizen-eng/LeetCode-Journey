# 📝 LeetCode 1832 — Learning Notes

<p align="center">
  <img src="https://img.shields.io/badge/Day-483-purple?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Concept-Boolean%20Array-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Technique-Early%20Termination-orange?style=for-the-badge" />
</p>

## 🌱 Problem Understanding

A pangram is a sentence that contains all 26 lowercase English alphabet letters at least once.

Our objective is to verify whether every alphabet character exists in the given sentence.

## 💡 Core Concept — Character Mapping

Every lowercase English letter can be mapped to an array index between 0 and 25.

```java
int index = ch - 'a';
```

| Character | ASCII Value | Index |
|---|---:|---:|
| a | 97 | 0 |
| b | 98 | 1 |
| c | 99 | 2 |
| m | 109 | 12 |
| z | 122 | 25 |

Subtracting `'a'` converts a character into its zero-based alphabet position.

In Python, we use:

```python
index = ord(ch) - ord('a')
```

## 🔵 Approach 1 — Boolean Tracking

**Logic:**

1. Initialize a Boolean array with 26 elements.
2. Traverse the sentence.
3. Convert each character into its alphabet index.
4. Mark the corresponding position as `true`.
5. Verify that every position is `true`.

**Important observation:**

Repeated characters do not affect the final result because we only care about whether a character exists.

## 🟣 Approach 2 — Counter-Based Tracking

**Logic:**

1. Initialize a Boolean array and a counter.
2. Traverse the sentence.
3. Check whether the current character has already appeared.
4. If not, mark it and increment the counter.
5. Return `true` as soon as the counter reaches 26.
6. Otherwise, return `false` after traversal.

**Important observation:**

The counter must increase only when a new character is discovered.

Incorrect:
```java
alphabet[index] = true;
count++;
```

Correct:
```java
if (!alphabet[index]) {
    alphabet[index] = true;
    count++;
}
```

Otherwise, duplicate characters would incorrectly inflate the counter.

## 🔍 Dry Run

Input:

```text
"thequickbrownfoxjumpsoverthelazydog"
```

For every character:

```text
index = character - 'a'
```

The Boolean array gradually tracks the discovered characters.

At the end:

```text
Unique characters = 26
All alphabet positions = true
Result = true
```

For Approach 2, the algorithm can return `true` immediately when the counter reaches 26.

## ⚖️ Approach Comparison

| Feature | Approach 1 | Approach 2 |
|---|---|---|
| Data structure | Boolean Array | Boolean Array |
| Additional variable | None | Counter |
| Final verification | Required | Not required |
| Early termination | No | Yes |
| Time complexity | O(n) | O(n) |
| Space complexity | O(1) | O(1) |

## ⚠️ Edge Cases

- Sentence contains all 26 letters.
- Sentence contains repeated characters.
- Sentence contains only one distinct character.
- Sentence is missing exactly one alphabet character.
- Sentence contains all letters but in an unusual order.

## 🧠 What I Learned

- ASCII character arithmetic makes character-to-index conversion straightforward.
- Boolean arrays are useful for tracking unique elements.
- A counter can eliminate an additional verification pass.
- Early termination improves practical performance when all required elements are discovered before the input ends.
- Big-O complexity remains O(n) for both approaches.

## 🏆 Final Learning

**The real optimization isn't always about changing the data structure. Sometimes, tracking the right information lets us avoid unnecessary work.**

💙 Day 483 — Keep learning. Keep building. Keep improving.
