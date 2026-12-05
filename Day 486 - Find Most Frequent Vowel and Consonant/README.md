# 🐰 LeetCode 3541 — Find Most Frequent Vowel and Consonant

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-3541-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-String-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-Array-purple?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Day-486-ff69b4?style=for-the-badge" />
</p>

<p align="center">
  <b>🚀 LeetCode Daily Challenge — Day 486</b><br>
  <i>Count smart. Classify instantly. Maximize efficiently.</i>
</p>

---

## 📌 Problem Overview

Given a lowercase string `s`, find:

- The maximum frequency of any vowel (`a`, `e`, `i`, `o`, `u`).
- The maximum frequency of any consonant.

Return the sum of these two maximum frequencies.

If either category does not exist, its maximum frequency is considered `0`.

🔗 **Problem Link:** [3541. Find Most Frequent Vowel and Consonant](https://leetcode.com/problems/find-most-frequent-vowel-and-consonant/)

---

## 💡 Approach — Boolean Lookup Array + Frequency Counting

Instead of repeatedly checking every vowel, we build a Boolean lookup array of size 26.

Each index represents a lowercase English alphabet character.

- `true` → Vowel
- `false` → Consonant

We also maintain a frequency array to track character occurrences.

### ⚙️ Algorithm

1. Initialize a Boolean array `isVowel` of size 26.
2. Mark the positions corresponding to `a`, `e`, `i`, `o`, and `u` as `true`.
3. Initialize a frequency array of size 26.
4. Traverse the input string once.
5. Convert each character into its corresponding array index using `ch - 'a'`.
6. Increment its frequency.
7. Use the Boolean lookup array to classify the character.
8. Update the maximum vowel or consonant frequency accordingly.
9. Return the sum of both maximum frequencies.

---

## 💻 Implementations

### ☕ Java

```java
class Solution {
    public int maxFreqSum(String s) {

        boolean[] isVowel = new boolean[26];

        for (char ch : new char[]{'a', 'e', 'i', 'o', 'u'}) {
            isVowel[ch - 'a'] = true;
        }

        int[] freq = new int[26];

        int maxVowel = 0;
        int maxConsonant = 0;

        for (char ch : s.toCharArray()) {

            int index = ch - 'a';
            freq[index]++;

            if (isVowel[index]) {
                maxVowel = Math.max(maxVowel, freq[index]);
            } else {
                maxConsonant = Math.max(maxConsonant, freq[index]);
            }
        }

        return maxVowel + maxConsonant;
    }
}
```

### 🐍 Python

```python
class Solution:
    def maxFreqSum(self, s: str) -> int:

        is_vowel = [False] * 26

        for ch in "aeiou":
            is_vowel[ord(ch) - ord('a')] = True

        freq = [0] * 26

        max_vowel = 0
        max_consonant = 0

        for ch in s:

            index = ord(ch) - ord('a')
            freq[index] += 1

            if is_vowel[index]:
                max_vowel = max(max_vowel, freq[index])
            else:
                max_consonant = max(max_consonant, freq[index])

        return max_vowel + max_consonant
```

---

## 🧪 Example Walkthrough

**Input:**

```text
s = "successes"
```

| Character | Frequency | Category |
|:---:|:---:|:---:|
| u | 1 | Vowel |
| e | 2 | Vowel |
| s | 4 | Consonant |
| c | 2 | Consonant |

**Maximum Vowel Frequency:** 2

**Maximum Consonant Frequency:** 4

**Output:**

```text
2 + 4 = 6
```

---

## 📊 Complexity Analysis

| Complexity | Value | Explanation |
|:---|:---:|:---|
| Time | O(n) | One traversal of the input string |
| Space | O(1) | Two fixed-size arrays of 26 elements |

The lookup array allows constant-time vowel identification without an inner comparison loop.

---

## 🧠 Key Takeaways

- Boolean lookup arrays provide efficient character classification.
- Frequency arrays make counting straightforward.
- Maintaining maximum frequencies during traversal eliminates the need for a separate maximum-finding pass.
- Fixed-size arrays provide constant auxiliary space for a fixed alphabet.

---

<p align="center">
  <b>✨ Day 486 — Another problem solved, another step forward! ✨</b>
</p>

<p align="center">
  <i>Consistency builds skill. Optimization builds understanding.</i> 💜
</p>
