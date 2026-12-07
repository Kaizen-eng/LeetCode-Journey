
# ✦ LeetCode 1021 — Remove Outermost Parentheses

<p align="center">
  <img src="https://img.shields.io/badge/Day-488-blueviolet?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-String%20%7C%20Stack-blue?style=for-the-badge" />
</p>

## 📌 Problem

Given a valid parentheses string `s`, remove the outermost parentheses of every primitive substring and return the resulting string.

🔗 **LeetCode:** [1021. Remove Outermost Parentheses](https://leetcode.com/problems/remove-outermost-parentheses/)

---

## 💡 Approach — Depth Counter

Instead of using an actual stack, maintain a depth counter to track the nesting level of parentheses.

✦ Initialize `depth = 0` and an empty StringBuilder.

✦ For every opening parenthesis `(`:
- Append it only when `depth > 0`.
- Increment the depth.

✦ For every closing parenthesis `)`:
- Decrement the depth.
- Append it only when `depth > 0`.

✦ Return the constructed string.

### 🔍 Example

**Input:**
```text
s = "(()())(())"
```

**Primitive decomposition:**
```text
(()()) + (())
```

**After removing outermost parentheses:**
```text
()() + ()
```

**Output:**
```text
"()()()"
```

---

## ⚡ Complexity Analysis

| Metric | Complexity |
|:--|:--|
| Time | O(n) |
| Auxiliary Space | O(1) |
| Output Space | O(n) |

✦ Each character is processed exactly once.

✦ The depth counter requires constant auxiliary space.

✦ The output string requires linear space.

---

## 🎯 Key Takeaway

The nesting depth itself identifies the outermost parentheses.

We don't need an additional stack when a simple counter is sufficient to track the current nesting level.

**One traversal. One counter. Zero unnecessary stack operations.**

---

## 🧠 Pattern Recognition

- String Traversal
- Parentheses Matching
- Nesting Depth
- Greedy Construction

---

<p align="center">
  <b>✦ 488 Days of Consistency ✦</b><br/>
  <i>Learning, solving, documenting, and improving — one problem at a time.</i>
</p>
