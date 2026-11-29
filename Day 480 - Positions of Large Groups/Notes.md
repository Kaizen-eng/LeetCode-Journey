
# 📝 Day 480 — Learning Notes

## Problem
830. Positions of Large Groups

Difficulty: Easy

Topics: String, Two Pointers, Frequency Counting

---

## 1️⃣ Frequency Counting

### Core Idea
Count consecutive occurrences of identical characters.

### Steps
1. Maintain the current group's starting index.
2. Count consecutive identical characters.
3. Check whether the frequency is >= 3.
4. Record the starting and ending indices.
5. Continue with the next group.

### Important Formula

Group Length = End Index - Start Index + 1

---

## 2️⃣ Two Pointers

### Core Idea
Use two pointers to locate group boundaries.

- i = Starting position
- j = First position after the current group

### Important Formula

Group Length = j - i

Ending Index = j - 1

### Steps
1. Initialize i = 0.
2. Set j = i.
3. Move j while characters are identical.
4. Check whether j - i >= 3.
5. Store [i, j - 1].
6. Set i = j.

---

## ⚠️ Mistakes to Avoid

1. Do not use a HashMap unnecessarily.
2. Remember that Python's list is a built-in type.
3. Use result.append([i, j - 1]) in Python.
4. Do not use j as the ending index directly.
5. Do not forget the final group at the end of the string.

---

## ⏱️ Complexity

| Complexity | Both Approaches |
|---|---|
| Time | O(n) |
| Auxiliary Space | O(1) |
| Output Space | O(k) |

n = String length  
k = Number of large groups

---

## 💎 Key Learning

Consecutive frequency problems do not always require frequency maps.

Sometimes, identifying boundaries is enough.

**One traversal. No unnecessary storage.**
