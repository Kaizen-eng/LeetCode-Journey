
# 📝 Notes — LeetCode 1021

## ✦ Problem Idea

We are given a valid parentheses string.

Every primitive substring contains an outermost opening and closing parenthesis that must be removed.

Our task is to retain only the parentheses inside those outermost boundaries.

## ✦ Core Observation

The depth of parentheses tells us whether the current character is an outermost parenthesis or an inner parenthesis.

- `depth = 0` → Outside a primitive.
- `depth = 1` → Inside a primitive, but at its outermost boundary.
- `depth > 1` → Inside the primitive's inner structure.

Therefore, we only retain characters when they belong to an inner level.

## ✦ Algorithm

1. Create an empty result.
2. Initialize `depth = 0`.
3. Traverse the input string:
   - For `(`:
     - Append if depth is greater than zero.
     - Increase depth.
   - For `)`:
     - Decrease depth.
     - Append if depth is greater than zero.
4. Return the result.

## ✦ Dry Run

Input: `(()())(())`

| Character | Depth After Processing | Action |
|:--:|:--:|:--|
| ( | 1 | Skip |
| ( | 2 | Append ( |
| ) | 1 | Append ) |
| ( | 2 | Append ( |
| ) | 1 | Append ) |
| ) | 0 | Skip |
| ( | 1 | Skip |
| ( | 2 | Append ( |
| ) | 1 | Append ) |
| ) | 0 | Skip |

Output: `()()()`

## ✦ Important Implementation Detail

Opening parenthesis:
- Check the current depth BEFORE incrementing.

Closing parenthesis:
- Decrement the depth BEFORE checking.

This ensures both outermost parentheses are excluded.

## ✦ Edge Cases

1. `()` → `""`
2. `(())` → `()`
3. `()()` → `""`
4. `(()())` → `()()`
5. `(()())(())` → `()()()`

## ✦ Complexity

- Time Complexity: O(n)
- Auxiliary Space: O(1)
- Output Space: O(n)

## ✦ What I Learned

A stack is not always necessary for parentheses-related problems.

When only the nesting depth matters, a simple counter can provide the information we need.

## ✦ Key Takeaway

**Track the depth. Preserve the inner structure. Remove the outer boundary.**

✦ Simple logic. Efficient traversal. Clean implementation.
