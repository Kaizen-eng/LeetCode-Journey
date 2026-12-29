# ✦ NOTES — GREATEST ENGLISH LETTER IN UPPER AND LOWER CASE

**LeetCode:** 2309
**Difficulty:** Easy
**Day:** 510
**Topic:** String, HashSet
**Approach:** HashSet + Reverse Alphabetical Search

---

## ✦ Intuition

We need to identify the alphabetically greatest character that exists in both uppercase and lowercase forms.

Instead of repeatedly searching through the original string, we can store its characters in a HashSet.

This allows us to check whether a particular character exists efficiently.

The important observation is that the English alphabet contains only 26 letters.

Therefore, we can simply traverse the alphabet backwards from `Z` to `A`.

The first character whose uppercase and lowercase forms both exist is our answer.

---

## ✦ Algorithm

1. Initialize a HashSet to store all characters.
2. Iterate through the input string and insert every character into the set.
3. Start traversing the alphabet from `Z` towards `A`.
4. For every uppercase character:
   - Check whether the uppercase character exists.
   - Check whether its lowercase counterpart exists.
5. If both conditions are satisfied, immediately return the uppercase character.
6. If the traversal finishes without finding a match, return `""`.

---

## ✦ Dry Run

**Input:**

```text
s = "arRAzFif"
```

**Character Set:**

```text
{a, r, R, A, z, F, i, f}
```

| Character | Uppercase | Lowercase | Result |
| :-------: | :-------: | :-------: | :----: |
|     Z     |     ❌     |     ✅     |  Skip  |
|     Y     |     ❌     |     ❌     |  Skip  |
|     X     |     ❌     |     ❌     |  Skip  |
|    ...    |    ...    |    ...    |   ...  |
|     R     |     ✅     |     ✅     | Found! |

**Output:**

```text
"R"
```

The search stops immediately after finding `R`.

---

## ✦ Important Points

✦ **HashSet:** Stores unique characters and supports efficient membership checks.

✦ **Reverse Traversal:** Guarantees that the first valid match is the greatest English letter.

✦ **Case Conversion:** `Character.toLowerCase(ch)` obtains the lowercase counterpart of an uppercase character.

✦ **Early Return:** Avoids unnecessary checks once the required answer is found.

✦ **Edge Case:** If no letter appears in both cases, return an empty string.

---

## ✦ Complexity Analysis

Let `n` be the length of the input string.

**Time Complexity:** `O(n + 26)` = `O(n)`

- Building the HashSet: `O(n)` expected.
- Checking the alphabet: At most 26 iterations.
- Each HashSet lookup: `O(1)` expected.

**Space Complexity:** `O(1)`

- At most 52 distinct English characters can be stored.
- The additional storage is bounded by a fixed alphabet size.

---

## ✦ Pattern Recognition

**Pattern:** Presence Tracking + Fixed-Domain Reverse Search

This approach is useful when:

- The input contains characters from a limited, known domain.
- We need to check whether specific elements exist.
- We need the greatest or smallest valid element.
- Sorting the input would be unnecessary overhead.

---

\<p align="center">   \<b>✦ Understand the pattern. Master the logic. ✦\</b> \</p>
