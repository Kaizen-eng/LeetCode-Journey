# 📝 Day 494 — Problem Notes

## 1592. Rearrange Spaces Between Words

**Difficulty:** Easy 🟢

**Topics:** String | Simulation

**Approach:** String Construction

---

### 💡 Core Idea

Count all spaces, extract the words, calculate the number of gaps, and distribute the spaces evenly.

Construct the answer separately using a new string.

### 🧮 Formulas

Let:

- `S` = Total spaces
- `W` = Total words
- `G` = Number of gaps

```text
G = W - 1

SpacesPerGap = S / G

ExtraSpaces = S % G
```

Remember: Integer division truncates the decimal portion.

### 🔄 Execution Steps

1. Count spaces.
2. Extract words.
3. Calculate gaps.
4. Calculate spaces per gap.
5. Calculate leftover spaces.
6. Append words and distributed spaces.
7. Append leftover spaces at the end.

### ⚠️ Special Case

If `W == 1`:

```text
Result = Word + AllSpaces
```

No division is required.

### 🧪 Dry Run

Input:

```text
"  this   is  a sentence "
```

| Variable | Value |
|:---|:---|
| Total Spaces | 9 |
| Total Words | 4 |
| Gaps | 3 |
| Spaces Per Gap | 3 |
| Extra Spaces | 0 |

Result:

```text
"this   is   a   sentence"
```

### ⏱️ Complexity

- **Time:** O(N)
- **Space:** O(N)

### 🧠 Important Observations

- Integer division simplifies space distribution.
- Modulo identifies leftover spaces.
- Extra spaces must always be placed at the end.
- A single-word sentence requires separate handling.
- Java `StringBuilder` and Python `join()` avoid inefficient repeated immutable string concatenation.

---

**Day 494 Complete! 🚀**
