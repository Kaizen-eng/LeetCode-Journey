
# ⭐ LeetCode 2315 — Count Asterisks

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-2315-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-String-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Day-506-purple?style=for-the-badge" />
</p>

## 📌 Problem

Given a string `s`, count the number of asterisks (`*`) that appear outside the sections enclosed by consecutive pairs of vertical bars (`|`).

Every two consecutive vertical bars form a pair. Asterisks between each pair must be excluded from the count.

**Objective:** Return the number of valid asterisks.

## 💡 Approach — Boolean State Tracking

We use a boolean variable `insidePair` to track whether the current position is inside or outside a paired section.

### 🔍 Algorithm

1. Initialize `count = 0`.
2. Initialize `insidePair = false`.
3. Traverse the string character by character.
4. If the current character is `|`, toggle `insidePair`.
5. If the current character is `*` and `insidePair` is false, increment `count`.
6. Return `count`.

### 💻 Java Implementation

```java
class Solution {
    public int countAsterisks(String s) {
        int count = 0;
        boolean insidePair = false;

        for (char ch : s.toCharArray()) {
            if (ch == '|') {
                insidePair = !insidePair;
            } else if (ch == '*' && !insidePair) {
                count++;
            }
        }

        return count;
    }
}
```

### 🐍 Python Implementation

```python
class Solution:
    def countAsterisks(self, s: str) -> int:
        count = 0
        inside_pair = False

        for ch in s:
            if ch == '|':
                inside_pair = not inside_pair
            elif ch == '*' and not inside_pair:
                count += 1

        return count
```

## 🧪 Example Walkthrough

**Input:**
```text
s = "l|*e*et|c**o|*de|"
```

**Output:**
```text
2
```

**Explanation:**

- `l` → Outside the paired sections.
- `*e*et` → Inside the first pair, ignore both asterisks.
- `c**o` → Outside the paired sections, count both asterisks.
- `*de` → Inside the second pair, ignore the asterisk.

Total valid asterisks = **2**.

## ⚙️ Complexity Analysis

| Complexity | Value | Explanation |
|---|---|---|
| Time | O(n) | Single traversal of the string |
| Space | O(1) | Constant auxiliary space |

## 🎯 Key Takeaway

A simple boolean toggle is enough to track alternating sections of a string.

Instead of extracting substrings or maintaining additional data structures, we can solve the problem efficiently with a single traversal.

---

<p align="center">
  <b>⭐ Day 506 Completed!</b>
  <br/>
  Consistency • Logic • Growth 🚀
  <br/><br/>
  <i>One problem at a time. One step closer to mastery.</i>
</p>
