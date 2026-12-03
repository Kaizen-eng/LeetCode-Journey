# 📝 Day 484 – Learning Notes
## LeetCode 1496: Path Crossing

### 🧩 Problem Understanding

We are given a movement string containing `N`, `S`, `E`, and `W`.

Starting at `(0, 0)`, we must determine whether we ever revisit a coordinate.

**Important distinction:**

Repeating a direction is not the same as crossing a path.

For example:

```text
NNNNEE
```

Repeated movements in the same direction do not necessarily cause a crossing.

### 💡 Approach 1 – String-Based HashSet (Java)

- Maintain `x` and `y` coordinates.
- Convert each coordinate into a string such as `"2,3"`.
- Store visited coordinates in a HashSet.
- Check for duplicates after every movement.

**Time:** O(n) expected  
**Space:** O(n)

### ⚡ Approach 2 – Long-Based Coordinate Encoding (Java)

Instead of creating strings, encode both integer coordinates into a single `long`.

```java
private long encode(int x, int y) {
    return ((long) x << 32) | (y & 0xffffffffL);
}
```

**How it works:**

- The upper 32 bits store `x`.
- The lower 32 bits store `y`.
- Both coordinates can be recovered without losing information.

We can use:

```java
if (!visited.add(position)) {
    return true;
}
```

`HashSet.add()` returns `false` if the element already exists.

**Time:** O(n) expected  
**Space:** O(n)

### 🐍 Approach 3 – Conditional Movement (Python)

Use `if-elif` conditions to update coordinates.

Represent each coordinate as a tuple:

```python
position = (x, y)
```

Python tuples are hashable, making them suitable for HashSet-style duplicate tracking through `set`.

**Time:** O(n) expected  
**Space:** O(n)

### 🚀 Approach 4 – Direction Mapping (Python)

Use a dictionary to map every direction to its coordinate changes.

```python
moves = {
    'N': (0, 1),
    'S': (0, -1),
    'E': (1, 0),
    'W': (-1, 0)
}
```

Retrieve the movement using:

```python
dx, dy = moves[direction]
```

This separates movement definitions from the simulation logic and makes the implementation cleaner.

**Time:** O(n) expected  
**Space:** O(n)

---

## 🔬 Important Observations

1. The initial coordinate `(0, 0)` must be inserted before processing the path.
2. A crossing occurs whenever a previously visited coordinate is encountered again.
3. A path can cross itself even if no direction is repeated.
4. A repeated direction does not automatically indicate a crossing.
5. Each movement changes exactly one coordinate by one unit.

## 📊 Complexity Comparison

| Implementation | Time | Space |
|---|---|---|
| Java String HashSet | O(n) | O(n) |
| Java Long Encoding | O(n) | O(n) |
| Python Conditional | O(n) | O(n) |
| Python Direction Mapping | O(n) | O(n) |

## 🏁 Final Learning

The key lesson from this problem:

**Position matters more than movement frequency.**

Coordinate simulation combined with HashSet gives us a straightforward and efficient solution.

### 🔥 Day 484 Complete!
