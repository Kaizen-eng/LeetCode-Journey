

# 💡 LeetCode 3842 — Toggle the Bulbs


<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-3842-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Day-507-purple?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-Array-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Technique-Simulation-ff69b4?style=for-the-badge" />
</p>

<p align="center">
  <b>💡 100 Bulbs. Two States. One Simple Toggle Operation.</b>
</p>


---

## 📌 Problem Statement

You are given an integer array `bulbs`, containing values between `1` and `100`.

There are 100 light bulbs, initially switched OFF.

For each element in the array:

- If the corresponding bulb is OFF, switch it ON.
- If the corresponding bulb is ON, switch it OFF.

Return all bulbs that remain ON, sorted in ascending order.

## 🧠 Approach: Boolean Array Simulation

We use a Boolean array of size `101` to represent the states of the 100 bulbs.

**Algorithm:**

1. Initialize all bulb states to `false` (OFF).
2. Traverse the input array.
3. Toggle the corresponding bulb using logical negation.
4. Traverse bulb numbers from `1` to `100`.
5. Add every bulb that remains ON to the result list.

Since we collect the bulbs in ascending order, no additional sorting is required.

## 💻 Example

**Input:**

```text
bulbs = [10, 20, 10, 30, 20, 40]
```

**Toggle Simulation:**

| Bulb | Occurrences | Final State |
| :--: | :---------: | :---------: |
|  10  |      2      |     OFF     |
|  20  |      2      |     OFF     |
|  30  |      1      |      ON     |
|  40  |      1      |      ON     |

**Output:**

```text
[30, 40]
```

## ⚡ Complexity Analysis

Let `n` represent the length of the input array.

| Complexity |    Value   | Explanation                          |
| :--------- | :--------: | :----------------------------------- |
| Time       | O(n + 100) | Input traversal and state collection |
| Space      |   O(100)   | Boolean state array                  |

Since the number of bulbs is fixed:

- **Time Complexity:** O(n)
- **Auxiliary Space:** O(1)

## 🎯 Key Takeaways

- Boolean arrays provide efficient state tracking.
- Logical negation makes toggling straightforward.
- Even occurrences result in OFF.
- Odd occurrences result in ON.
- Fixed-size state tracking eliminates the need for sorting.

## 🛠️ Languages Implemented

- ☕ Java
- 🐍 Python

---

\<p align="center">   \<b>Consistency Over Perfection. Progress Over Excuses.\</b> \</p>

\<p align="center">   💜 Day 507 — Another Problem Solved, Another Concept Mastered! 🚀 \</p>

