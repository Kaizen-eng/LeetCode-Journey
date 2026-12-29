# ✦ LEETCODE QUEST — DAY 510

# 2309. Greatest English Letter in Upper and Lower Case

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-2309-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Day-510-purple?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-String-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Approach-HashSet-orange?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Language-Java%20%7C%20Python-yellow?style=for-the-badge" />
</p>

---

## ✦ Problem

Given a string `s` containing English letters, find the greatest English letter that appears in both uppercase and lowercase forms.

Return the letter in uppercase.

If no such letter exists, return an empty string `""`.

A letter is considered greater if it appears later in the English alphabet.

**Example 1:**

**Input:**
```text
s = "lEeTcOdE"
```

**Output:**
```text
"E"
```

**Explanation:**

Only `E` and `e` appear together in both uppercase and lowercase forms. Therefore, the answer is `"E"`.

**Example 2:**

**Input:**
```text
s = "arRAzFif"
```

**Output:**
```text
"R"
```

**Explanation:**

`A/a`, `R/r`, and `F/f` appear in both cases. Among them, `R` is the greatest letter.

**Example 3:**

**Input:**
```text
s = "AbCdEfGhIjK"
```

**Output:**
```text
""
```

**Explanation:**

No letter appears in both uppercase and lowercase forms.

---

## ✦ Approach — HashSet + Reverse Alphabetical Search

The solution uses a `HashSet` to efficiently track the presence of every character.

**Steps:**

1. Create a `HashSet<Character>` to store all characters from the input string.
2. Traverse the English alphabet backwards, starting from `'Z'` and ending at `'A'`.
3. For every uppercase character, check whether both its uppercase and lowercase forms exist in the set.
4. Return the first matching uppercase character.
5. If no matching character is found, return an empty string.

**Why reverse traversal?**

Since we need the greatest English letter, checking the alphabet from `Z` to `A` guarantees that the first valid match is our answer.

No sorting or additional comparison is required!

---

## ✦ Complexity Analysis

Let `n` represent the length of the input string.

- **Time Complexity:** `O(n + 26)` = `O(n)`
  - Building the HashSet takes `O(n)` expected time.
  - Alphabet traversal performs at most 26 checks.
  - HashSet lookups take `O(1)` expected time.

- **Space Complexity:** `O(1)`
  - The HashSet stores at most 52 distinct English letters.
  - Its maximum size is constant regardless of the input length.

---

## ✦ Key Takeaways

✦ HashSet provides efficient character-presence tracking.

✦ Reverse alphabetical traversal helps identify the greatest valid character immediately.

✦ `Character.toLowerCase()` converts uppercase characters into their lowercase counterparts.

✦ A fixed-size search space eliminates the need for sorting.

✦ Early return avoids unnecessary iterations once the answer is found.

---

## ✦ Repository Structure

```text
LeetCode/
└── Day-510/
    ├── README.md
    ├── Notes.md
    ├── Solution.java
    └── Solution.py
```

---

<p align="center">
  <b>✦ 510 DAYS OF LEARNING, SOLVING & GROWING ✦</b>
</p>

<p align="center">
  <i>Consistency builds the logic. Practice builds the confidence.</i>
</p>
