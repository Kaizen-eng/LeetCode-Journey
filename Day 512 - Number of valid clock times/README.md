<div align="center">

# ⏰ LeetCode 2437 — Number of Valid Clock Times

### 𝐃𝐚𝐲 𝟓𝟏𝟐 | 𝐋𝐞𝐞𝐭𝐂𝐨𝐝𝐞 𝐉𝐨𝐮𝐫𝐧𝐞𝐲

<p>
  <img src="https://img.shields.io/badge/LeetCode-2437-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Difficulty-Easy-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Topic-String-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Concept-Combinatorics-purple?style=for-the-badge" />
</p>

**Count every valid time that can be formed by replacing `?` with digits.**

</div>

---

## 📌 Problem

Given a string `time` of length 5 in the format `hh:mm`, some digits may be unknown and represented by `?`.

Replace every `?` with a digit from `0` to `9` so that the resulting time is valid.

- Hours range from `00` to `23`.
- Minutes range from `00` to `59`.

Return the number of valid clock times that can be formed.

## 💡 Approach — Independent Counting

The hour and minute portions can be counted independently. Every valid hour can be paired with every valid minute, so:

\[
\text{Answer} = \text{Valid Hours} \times \text{Valid Minutes}
\]

### Hour combinations

| Hour pattern | Valid choices |
|:--|--:|
| `??` | 24 |
| `?d`, where `d` is `0`–`3` | 3 |
| `?d`, where `d` is `4`–`9` | 2 |
| `d?`, where `d` is `0` or `1` | 10 |
| `2?` | 4 |
| Fixed valid hour | 1 |

### Minute combinations

| Minute pattern | Valid choices |
|:--|--:|
| `??` | 60 |
| `?d` | 6 |
| `d?`, where `d` is `0`–`5` | 10 |
| Fixed valid minute | 1 |

## 🔎 Example Walkthrough

**Input:** `"?5:00"`

- The hour pattern `?5` can form `05` or `15` → 2 choices.
- The minute pattern `00` is already fixed and valid → 1 choice.

\[
2 \times 1 = \boxed{2}
\]

**Output:** `2`

## 🧪 More Examples

| Input | Output | Explanation |
|:--|--:|:--|
| `"?5:00"` | 2 | Hours can be `05` or `15`. |
| `"0?:0?"` | 100 | 10 hour choices × 10 minute choices. |
| `"??:??"` | 1440 | 24 hours × 60 minutes. |
| `"2?:??"` | 240 | 4 hour choices × 60 minute choices. |
| `"23:59"` | 1 | Exactly one valid time. |

## ⚙️ Complexity Analysis

Let the input length be fixed at 5.

| Complexity | Cost | Reason |
|:--|:--|:--|
| Time | **O(1)** | A fixed number of character checks. |
| Space | **O(1)** | Only a constant number of variables. |

## 🧠 Key Takeaway

**When two parts of a problem are independent, count the valid choices for each part and multiply them.**

Instead of generating all possible clock times, we use the constraints of the 24-hour clock to calculate the answer directly.

## 🛠️ Implementations

- [`Solution.java`](./Solution.java) — Java implementation
- [`Solution.py`](./Solution.py) — Python implementation
- [`Notes.md`](./Notes.md) — Intuition, cases, and complexity notes

---

<div align="center">

**𝐃𝐚𝐲 𝟓𝟏𝟐 — 𝐎𝐧𝐞 𝐦𝐨𝐫𝐞 𝐩𝐫𝐨𝐛𝐥𝐞𝐦. 𝐎𝐧𝐞 𝐦𝐨𝐫𝐞 𝐬𝐭𝐞𝐩. 🚀**

</div>
