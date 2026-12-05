# 📝 Notes — LeetCode 3541
## Find Most Frequent Vowel and Consonant

<p align="center">
  <img src="https://img.shields.io/badge/Day-486-ff69b4?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Approach-Boolean%20Lookup-blueviolet?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Complexity-O(n)-success?style=for-the-badge" />
</p>

---

## 🎯 Core Idea

We need to determine the highest frequency of an individual vowel and an individual consonant.

Instead of checking every character against all five vowels repeatedly, we create a Boolean lookup array.

This allows us to classify every character in constant time.

## 1️⃣ Character-to-Index Mapping

Every lowercase English character can be represented using an index from `0` to `25`.

```java
int index = ch - 'a';
```

| Character | Index |
|:---:|:---:|
| a | 0 |
| b | 1 |
| c | 2 |
| ... | ... |
| z | 25 |

## 2️⃣ Boolean Lookup Array

```java
boolean[] isVowel = new boolean[26];

for (char ch : new char[]{'a', 'e', 'i', 'o', 'u'}) {
    isVowel[ch - 'a'] = true;
}
```

Only the vowel positions are marked `true`.

All remaining positions automatically stay `false`.

This gives us an O(1) classification check:

```java
if (isVowel[index])
```

## 3️⃣ Frequency Tracking

```java
int[] freq = new int[26];
```

Every time a character appears, its corresponding frequency is incremented.

```java
freq[index]++;
```

We maintain two independent maximum values:

```java
int maxVowel = 0;
int maxConsonant = 0;
```

## 4️⃣ Dynamic Maximum Updates

```java
if (isVowel[index]) {
    maxVowel = Math.max(maxVowel, freq[index]);
} else {
    maxConsonant = Math.max(maxConsonant, freq[index]);
}
```

**Important observation:**

We don't need to calculate the maximum frequencies after completing the traversal.

Why?

Because every frequency increment is immediately followed by a maximum update.

Therefore, both maximum values always represent the highest frequency encountered so far in their respective categories.

## 5️⃣ Final Calculation

```java
return maxVowel + maxConsonant;
```

If either category is absent, its maximum remains `0`.

---

## 🔍 Dry Run

**Input:** `"successes"`

| Step | Character | Frequency | Maximum Vowel | Maximum Consonant |
|:---:|:---:|:---:|:---:|:---:|
| 1 | s | 1 | 0 | 1 |
| 2 | u | 1 | 1 | 1 |
| 3 | c | 1 | 1 | 1 |
| 4 | c | 2 | 1 | 2 |
| 5 | e | 1 | 1 | 2 |
| 6 | s | 2 | 1 | 2 |
| 7 | s | 3 | 1 | 3 |
| 8 | e | 2 | 2 | 3 |
| 9 | s | 4 | 2 | 4 |

**Final Result:**

```text
maxVowel     = 2
maxConsonant = 4

Answer = 2 + 4 = 6
```

---

## ⚡ Complexity Analysis

| Metric | Complexity |
|:---|:---:|
| Time Complexity | O(n) |
| Auxiliary Space | O(1) |

**Why O(n)?**

- Building the vowel lookup array takes O(1).
- Initializing the frequency array takes O(1).
- Processing each character takes O(1).
- The input string is traversed only once.

**Why O(1) space?**

Both arrays have a fixed size of 26, independent of input length.

---

## 💎 Important Learnings

1. Boolean arrays can replace repeated conditional comparisons.
2. Character arithmetic provides direct array indexing.
3. Frequency counting and maximum tracking can happen simultaneously.
4. A running maximum avoids unnecessary additional traversal.
5. Fixed-size arrays are particularly useful when working with a limited character set.

---

<p align="center">
  <b>🐰 Day 486 — Learn the logic, understand the optimization!</b>
</p>
