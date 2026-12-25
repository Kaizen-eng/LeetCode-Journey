
# 📝 Notes — LeetCode 2315: Count Asterisks

## 🧠 Core Concept

Boolean State Tracking

The problem requires counting `*` characters only when they appear outside paired `|` sections.

We can track the current state using a boolean variable.

## 🔑 Variables

| Variable | Purpose |
|---|---|
| `count` | Stores valid asterisks |
| `insidePair` | Tracks whether we are inside a paired section |

## ⚡ Important Logic

```text
If character == '|':
    Toggle insidePair

Else if character == '*' AND insidePair == false:
    Increment count
```

### Boolean Toggle

```java
insidePair = !insidePair;
```

This alternates between:

- `false` → Outside a paired section.
- `true` → Inside a paired section.

Since every vertical bar belongs to exactly one pair, toggling correctly identifies the restricted sections.

## 🔬 Dry Run

Input:

```text
s = "*a|**b*c|d*e"
```

| Character | State | Count |
|---|---|---:|
| `*` | Outside | 1 |
| `a` | Outside | 1 |
| `|` | Inside | 1 |
| `*` | Inside | 1 |
| `*` | Inside | 1 |
| `b` | Inside | 1 |
| `*` | Inside | 1 |
| `c` | Inside | 1 |
| `|` | Outside | 1 |
| `d` | Outside | 1 |
| `*` | Outside | 2 |
| `e` | Outside | 2 |

Final Answer: **2**

## 📊 Complexity

- Time Complexity: O(n)
- Auxiliary Space Complexity: O(1)

## 💡 What I Learned

1. Boolean toggling can efficiently represent alternating states.
2. A single traversal can handle the entire problem.
3. Understanding the boundaries of restricted sections avoids unnecessary substring operations.
4. State-based traversal is a useful pattern for string-processing problems.

## 🏁 Conclusion

A straightforward string traversal combined with boolean state tracking provides an optimal solution.

No extra data structures. No complicated operations. Just clean logic!
