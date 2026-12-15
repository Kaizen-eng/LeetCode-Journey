# 🚀 LeetCode 1957 — Delete Characters to Make Fancy String

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-1957-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-String-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Technique-Greedy-purple?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Day-496-gold?style=for-the-badge" />
</p>

## 📌 Problem Statement

A fancy string is a string where no three consecutive characters are equal.

Given a string `s`, delete the minimum possible number of characters to make it fancy.

Return the final string after deletion.

## 💡 Approach: Greedy + String Construction

We traverse the input string once while maintaining the count of consecutive occurrences of the current character.

### ⚙️ Algorithm

1. Initialize a `StringBuilder` to construct the resulting string.
2. Maintain a counter to track consecutive occurrences.
3. Traverse the input string character by character.
4. If the current character matches the previous character, increment the counter.
5. Otherwise, reset the counter to `1`.
6. Append the current character only when its consecutive count is at most `2`.
7. Return the constructed string.

### 💻 Java Solution

```java
class Solution {
    public String makeFancyString(String s) {
        StringBuilder result = new StringBuilder();
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);

            if (i > 0 && current == s.charAt(i - 1)) {
                count++;
            } else {
                count = 1;
            }

            if (count <= 2) {
                result.append(current);
            }
        }

        return result.toString();
    }
}
```

### 🐍 Python Solution

```python
class Solution:
    def makeFancyString(self, s: str) -> str:
        result = []
        count = 0

        for i in range(len(s)):
            if i > 0 and s[i] == s[i - 1]:
                count += 1
            else:
                count = 1

            if count <= 2:
                result.append(s[i])

        return ''.join(result)
```

## 🔍 Example Walkthrough

**Input:**
```text
s = "leeetcode"
```

**Processing:**

- `l` → Keep
- `e` → Keep
- `e` → Keep
- `e` → Skip (third consecutive occurrence)
- Remaining characters → Keep

**Output:**
```text
"leetcode"
```

## 📊 Complexity Analysis

| Complexity | Value | Explanation |
|:---|:---:|:---|
| Time | O(n) | Single traversal of the input string |
| Space | O(n) | Result storage |

Where `n` represents the length of the input string.

## 🎯 Key Takeaway

A simple greedy strategy is sufficient when we only need to retain at most two consecutive occurrences of any character.

By tracking consecutive characters and skipping unnecessary occurrences, we construct the minimum-deletion fancy string in a single pass.

---

<p align="center">
  <b>✨ Day 496 — Another Problem Solved! ✨</b>
</p>

<p align="center">
  <b>Consistency • Logic • Optimization • Growth</b>
</p>
