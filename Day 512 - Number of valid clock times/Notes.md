# 📝 Notes — LeetCode 2437: Number of Valid Clock Times

**Day:** 512  
**Difficulty:** Easy  
**Topics:** String, Math, Combinatorics  
**Core idea:** Count valid hour and minute combinations independently.

---

## 1. Intuition

A digital clock uses the `hh:mm` format:

- Hours: `00` through `23` → 24 possibilities.
- Minutes: `00` through `59` → 60 possibilities.

The unknown characters (`?`) can be replaced with digits, but the resulting hour and minute must stay within their valid ranges.

The key observation is that the hour choices do not affect the minute choices.

Therefore:

\[
\boxed{\text{Answer} = H \times M}
\]

where `H` is the number of valid hour combinations and `M` is the number of valid minute combinations.

## 2. Counting the Hours

| Pattern | Number of choices | Why? |
|:--|--:|:--|
| `??` | 24 | Every hour from 00 to 23 |
| `?d`, `d` in 0–3 | 3 | First digit can be 0, 1, or 2 |
| `?d`, `d` in 4–9 | 2 | First digit can only be 0 or 1 |
| `0?` or `1?` | 10 | Any second digit is valid |
| `2?` | 4 | Second digit can be 0, 1, 2, or 3 |
| Fixed valid hour | 1 | No unknown hour digit |

## 3. Counting the Minutes

| Pattern | Number of choices | Why? |
|:--|--:|:--|
| `??` | 60 | Every minute from 00 to 59 |
| `?d` | 6 | First digit can be 0 through 5 |
| `d?`, `d` in 0–5 | 10 | Any second digit is valid |
| Fixed minute | 1 | No unknown minute digit |

## 4. Dry Run

**Input:** `"?5:00"`

### Hours

- `time[0] == '?'`
- `time[1] == '5'`
- Since `5 > 3`, the first digit can only be `0` or `1`.
- Valid hours: `05`, `15`.

So, `H = 2`.

### Minutes

- `time[3] == '0'`
- `time[4] == '0'`
- The minute is fixed at `00`.

So, `M = 1`.

### Final result

\[
H \times M = 2 \times 1 = \boxed{2}
\]

## 5. Edge Cases

| Input | Hours | Minutes | Answer |
|:--|--:|--:|--:|
| `??:??` | 24 | 60 | 1440 |
| `0?:0?` | 10 | 10 | 100 |
| `2?:??` | 4 | 60 | 240 |
| `?5:00` | 2 | 1 | 2 |
| `23:59` | 1 | 1 | 1 |

## 6. Complexity

- **Time:** `O(1)` — only a constant number of checks.
- **Space:** `O(1)` — only two counters are needed.

## 7. What I Learned

- Split a problem into independent components when possible.
- Use valid ranges to count combinations without generating them.
- Apply the multiplication principle of counting.

**One clean observation can eliminate unnecessary enumeration.**
