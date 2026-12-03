# 🧭 LeetCode Day 484 – 1496. Path Crossing

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-1496-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-HashSet-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-Simulation-purple?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Day-484-ff69b4?style=for-the-badge" />
</p>

## 📌 Problem Overview

Given a string `path`, where:

- `N` represents moving north.
- `S` represents moving south.
- `E` represents moving east.
- `W` represents moving west.

Starting from the origin `(0, 0)`, determine whether the path crosses itself.

A path crosses itself if it visits any previously visited coordinate, including the starting position.

**Return `true` if the path crosses itself; otherwise, return `false`.**

🔗 **Problem:** [LeetCode 1496 – Path Crossing](https://leetcode.com/problems/path-crossing/)

---

## 💡 Core Intuition

Instead of tracking how frequently each direction occurs, we track the coordinates visited during the journey.

Every movement updates our current position:

| Direction | Coordinate Update |
|:---:|:---|
| N | `y++` |
| S | `y--` |
| E | `x++` |
| W | `x--` |

We maintain a `HashSet` to store previously visited positions.

1. Initialize the starting coordinate `(0, 0)`.
2. Add it to the visited set.
3. Process each movement and update coordinates.
4. Check whether the new coordinate already exists.
5. If it exists, return `true`.
6. Otherwise, store the coordinate and continue.
7. If the entire path is processed without revisiting a position, return `false`.

---

## 🚀 Implementations

### ☕ Java

| File | Approach |
|---|---|
| `Solution.java` | String-Based Coordinate HashSet |
| `SolutionOptimized.java` | Long-Based Coordinate Encoding |

### 🐍 Python

| File | Approach |
|---|---|
| `Solution.py` | Conditional Movement + Tuple HashSet |
| `SolutionOptimized.py` | Direction Mapping + Tuple HashSet |

---

## 🔍 Example Walkthrough

**Example 1**

```text
Input:  path = "NES"
Output: false
```

The path visits three different coordinates without revisiting any previous position.

**Example 2**

```text
Input:  path = "NESWW"
Output: true
```

The path eventually returns to `(0, 0)`, which was already visited.

**Example 3**

```text
Input:  path = "NESWWNES"
Output: true
```

The path revisits a previously visited coordinate.

---

## ⏱️ Complexity Analysis

Let `n` represent the length of the input path.

| Approach | Time Complexity | Space Complexity |
|---|:---:|:---:|
| Java – String HashSet | O(n) | O(n) |
| Java – Long Encoding | O(n) | O(n) |
| Python – Conditional | O(n) | O(n) |
| Python – Direction Mapping | O(n) | O(n) |

**Why O(n)?**

- Every movement is processed exactly once.
- HashSet insertion and lookup take O(1) expected time.
- At most `n + 1` unique positions are stored.

---

## 🧠 Key Learnings

- Coordinate simulation is useful for grid-based problems.
- Repeated directions do not necessarily indicate path crossing.
- Revisiting a coordinate is the actual condition.
- The starting coordinate must be stored before processing movements.
- HashSet provides efficient duplicate detection.
- Java coordinate encoding can avoid creating coordinate strings.
- Python tuples provide a convenient way to represent coordinate pairs.

---

## 🎯 Final Takeaway

**Don't track how often you move in a direction. Track where you actually go!**

Another problem solved through simulation, coordinate tracking, and the power of HashSet.

<p align="center">
  <b>🔥 Consistency Over Motivation | Day 484 Complete! 🚀</b>
</p>
