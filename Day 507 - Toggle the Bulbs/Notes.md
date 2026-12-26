

# 📝 LeetCode 3842 — Toggle the Bulbs

**Day:** 507

**Difficulty:** Easy

**Topics:** Array, Simulation, Boolean Logic

---

## 🔍 1. Understanding the Problem

We have 100 bulbs, and initially, every bulb is OFF.

Whenever a bulb number appears in the input:

- OFF → ON
- ON → OFF

The same bulb can appear multiple times, so we must track its current state rather than simply checking whether it exists in the input.

## 💡 2. Intuition

Every toggle reverses the previous state.

Therefore:

- An even number of toggles brings a bulb back to OFF.
- An odd number of toggles leaves a bulb ON.

We can directly simulate these operations using a Boolean array.

## ⚙️ 3. Algorithm

1. Create a Boolean array of size 101.
2. Initially, every element is `false`.
3. For every bulb number `x`, execute:

   `isOn[x] = !isOn[x]`

4. Create an empty result list.
5. Iterate from `1` through `100`.
6. Add every bulb whose state is `true`.
7. Return the result.

## 🔬 4. Dry Run

**Input:**

`bulbs = [5, 10, 5, 20, 10, 30]`

| Operation | Bulb | State After Toggle |
|:---:|:---:|:---:|
| 1 | 5 | ON |
| 2 | 10 | ON |
| 3 | 5 | OFF |
| 4 | 20 | ON |
| 5 | 10 | OFF |
| 6 | 30 | ON |

**Final States:**

| Bulb | State |
|:---:|:---:|
| 5 | OFF |
| 10 | OFF |
| 20 | ON |
| 30 | ON |

**Output:** `[20, 30]`

## 📐 5. Complexity Analysis

Let `n` be the number of elements in the input.

**Time Complexity:**

- Initializing the Boolean array: O(100)
- Processing input elements: O(n)
- Collecting active bulbs: O(100)

Total: O(n + 100) = **O(n)**

**Space Complexity:**

- Boolean array: O(100)
- Result list: O(100) maximum

Auxiliary space excluding output: **O(1)**

## 🧩 6. Important Observations

- Each occurrence independently toggles a bulb.
- We do not need a frequency map.
- We do not need an additional sorting operation.
- Traversing the Boolean array in ascending order automatically produces sorted output.
- The fixed bulb range makes direct indexing ideal.

## 🏁 7. Final Takeaway

A simple Boolean state array combined with logical negation is enough to solve the problem efficiently.

**One toggle changes the state. Two toggles cancel each other.**

