# 🧮 LeetCode Day 490 – 1880. Check if Word Equals Summation of Two Words

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-1880-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-String%20%7C%20Math-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Day-490-purple?style=for-the-badge" />
</p>

## 📌 Problem Statement

Given three lowercase English words, convert each character into a digit based on its alphabetical position, starting from zero.

- `a = 0`
- `b = 1`
- `c = 2`
- ...
- `z = 25`

Check whether:

`convert(word1) + convert(word2) == convert(targetWord)`

Return `true` if the equation holds; otherwise, return `false`.

## 💡 Approach: Arithmetic Conversion

Instead of constructing intermediate numeric strings, we directly build the integer value using arithmetic.

For every character:

`value = value * 10 + (ch - 'a')`

Multiplying by 10 shifts the existing digits one position to the left, allowing us to append the next digit.

We repeat this process for all three words and compare their converted values.

## 🔍 Example

**Input:**
```text
word1 = "acb"
word2 = "cba"
targetWord = "cdb"
```

**Conversion:**
```text
acb → 021 → 21
cba → 210
cdb → 231
```

**Calculation:**
```text
21 + 210 = 231
```

**Output:**
```text
true
```

## ⚙️ Algorithm

1. Initialize a numeric variable `value = 0`.
2. Traverse each character in the given word.
3. Convert the character into its zero-based alphabetical digit using `ch - 'a'`.
4. Update the number using `value = value * 10 + digit`.
5. Repeat for `word1`, `word2`, and `targetWord`.
6. Compare the sum of the first two converted values with the target value.

## 💻 Java Solution

```java
class Solution {
    public boolean isSumEqual(String firstWord, String secondWord, String targetWord) {
        return convert(firstWord) + convert(secondWord) == convert(targetWord);
    }

    private int convert(String word) {
        int value = 0;

        for (char ch : word.toCharArray()) {
            value = value * 10 + (ch - 'a');
        }

        return value;
    }
}
```

## 🐍 Python Solution

```python
class Solution:
    def isSumEqual(self, firstWord: str, secondWord: str, targetWord: str) -> bool:

        def convert(word):
            value = 0

            for ch in word:
                value = value * 10 + (ord(ch) - ord('a'))

            return value

        return convert(firstWord) + convert(secondWord) == convert(targetWord)
```

## ⏱️ Complexity Analysis

Let:
- `N` = Length of `word1`
- `M` = Length of `word2`
- `K` = Length of `targetWord`

| Complexity | Value | Explanation |
|---|---|---|
| Time | O(N + M + K) | Each character is processed once. |
| Auxiliary Space | O(1) | Only a constant number of variables are used. |

## 🎯 Key Takeaways

- Character arithmetic simplifies alphabetical conversion.
- Multiplication by 10 helps construct numbers digit by digit.
- Zero-based mapping means `a` represents `0`, not `1`.
- Intermediate strings are unnecessary.
- A helper function improves readability and avoids repeated logic.

## 🏁 Conclusion

A simple arithmetic technique transforms a string-conversion problem into a straightforward mathematical comparison.

**Another day, another problem conquered! 🚀**

**LeetCode Day 490 — Completed!** 💜
