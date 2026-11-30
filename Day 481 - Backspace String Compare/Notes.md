
# 📝 Day 481 — Problem Notes

## 844. Backspace String Compare

**Difficulty:** Easy  
**Topics:** Stack, Two Pointers, String  
**Languages:** Java, Python

---

## 🔹 Approach 1: Stack Simulation

### Intuition
Simulate a text editor using a Stack.

### Algorithm
1. Initialize an empty Stack.
2. Iterate through the string.
3. If the character is normal, push it.
4. If the character is '#', pop if the Stack is not empty.
5. Convert the Stack into a string.
6. Compare the processed versions of both strings.

### Complexity
- Time: O(n + m)
- Auxiliary Space: O(n + m)

### Important Observation
Each character is pushed at most once and popped at most once.

---

## 🔹 Approach 2: Two Pointers

### Intuition
Process both strings backwards because backspaces affect characters to their left.

### Algorithm
1. Initialize two pointers at the last indices.
2. Maintain separate skip counters.
3. Traverse backwards.
4. Increment the skip counter for every '#'.
5. Skip normal characters while the counter is positive.
6. Compare the next valid characters.
7. Return false if they differ or only one string has remaining characters.
8. Return true if both strings are completely processed.

### Complexity
- Time: O(n + m)
- Auxiliary Space: O(1)

### Important Observation
Reverse traversal eliminates the need to construct processed strings.

---

## ⚠️ Edge Cases

| Input | Expected Result |
|---|---|
| "ab#c", "ad#c" | true |
| "ab##", "c#d#" | true |
| "a#c", "b" | false |
| "##abc", "abc" | true |
| "a##c", "#a#c" | true |
| "", "" | true |

---

## 💡 Interview Takeaways

1. Stack is a natural fit for undo operations.
2. Reverse traversal can eliminate additional storage.
3. Always handle consecutive backspaces.
4. Never skip an out-of-bounds check.
5. Compare only valid characters after resolving pending backspaces.

---

## 🏁 Final Comparison

| Approach | Time | Space |
|---|---|---|
| Stack | O(n + m) | O(n + m) |
| Two Pointers | O(n + m) | O(1) |

**Takeaway:** Both approaches have optimal linear time complexity, but reverse Two Pointers achieves constant auxiliary space.
