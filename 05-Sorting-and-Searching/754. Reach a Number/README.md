# 754. Reach a Number

| Property | Value |
| :--- | :--- |
| **Difficulty** | Medium |
| **Category** | Sorting and Searching / Math / Greedy |
| **LeetCode** | [754. Reach a Number](https://leetcode.com/problems/reach-a-number/) |
| **Solution** | [754. Reach a Number.java](./754.%20Reach%20a%20Number.java) |

---

## Problem Statement

You are standing at position `0` on an infinite number line. There is a destination at position `target`.

You can make some number of moves `numMoves` so that:
- On each move, you can either go left or right.
- During the `i`-th move (starting from `i = 1` to `i = numMoves`), you take `i` steps in the chosen direction.

Given the integer `target`, return *the minimum number of moves required (i.e., the minimum `numMoves`) to reach the destination*.

---

## Examples & Test Cases

### Example 1
```text
Input: target = 2
Output: 3
Explanation:
On the 1st move, we step from 0 to 1 (1 step).
On the 2nd move, we step from 1 to -1 (2 steps).
On the 3rd move, we step from -1 to 2 (3 steps).
```

### Example 2
```text
Input: target = 3
Output: 2
Explanation:
On the 1st move, we step from 0 to 1 (1 step).
On the 2nd move, we step from 1 to 3 (2 steps).
```

### Additional Edge-Case Test Cases
| Input (`target`) | Expected Output | Notes |
| :--- | :--- | :--- |
| `1` | `1` | Exact match on move 1 (`sum = 1`) |
| `-2` | `3` | Symmetry: same answer as `target = 2` |
| `4` | `3` | `1 + 2 + 3 = 6`; `6 - 4 = 2` (even → flip `1`: `-1 + 2 + 3 = 4`) |
| `5` | `5` | `1+2+3=6` (diff `1`, odd), `+4=10` (diff `5`, odd), `+5=15` (diff `10`, even) |

---

## Constraints

- `-10⁹ <= target <= 10⁹`
- `target != 0`

---

## Approach & Intuition

**Technique:** Symmetry + Parity Observation

1. **Symmetry:** Moving left vs. right is completely symmetric, so reaching `-target` requires the exact same minimum moves as reaching `+target`. Hence `target = Math.abs(target)`.
2. **Walk forward first:** Keep adding `1 + 2 + 3 + ... + step` until `sum >= target`.
   - If `sum == target`, we reached the destination directly!
3. **Flip signs to cancel overshoot:** Let `diff = sum - target` (same parity as `target - sum`).
   - Flipping any earlier move `k` from `+k` to `-k` decreases the total sum by **`2k`** — **always an even number**.
   - Therefore, if `diff` is **even** (`diff % 2 == 0`), we can flip a subset of `{1, 2, ..., step}` summing to `diff / 2` to land on `target` exactly (guaranteed possible whenever `0 <= diff/2 <= sum/2` and `step >= 1`).
   - If `diff` is **odd**, we cannot reach `target` in `step` moves. Keep taking extra steps until `(target - sum) % 2 == 0`. This takes at most **2 additional steps** because adding an odd/even step toggles parity cleanly.

### Algorithm
1. Replace `target = Math.abs(target)`.
2. Initialize `sum = 0`, `step = 0`.
3. While `sum < target`: increment `step` and add `step` to `sum`.
4. While `(target - sum) % 2 != 0`: increment `step` and add `step` to `sum`.
5. Return `step`.

### Dry Run (`target = 2`)
| Phase | `step` | `sum` | `target - sum` | Note |
| :--- | :--- | :--- | :--- | :--- |
| Loop 1 | `1` | `1` | `1` | `sum < 2`, continue |
| Loop 1 | `2` | `3` | `-1` | `sum >= 2`, exit Loop 1 |
| Loop 2 | `2` | `3` | `-1` | `(-1) % 2 != 0`, continue |
| Loop 2 | `3` | `6` | `-4` | `(-4) % 2 == 0`, exit! (flip move `2`: `+1 - 2 + 3 = 2`) |

Returns `3`.

---

## Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :--- | :--- |
| **Time** | $O(\sqrt{|\text{target}|})$ | Since $\frac{\text{step}(\text{step} + 1)}{2} \ge |\text{target}|$, the loop runs roughly $\sqrt{2 \cdot |\text{target}|}$ iterations (plus at most 2 extra steps for parity). |
| **Space** | $O(1)$ | Uses only scalar integer variables. |

---

## Optimization Note

- Solving $k(k + 1) / 2 \ge |\text{target}|$ directly via the quadratic formula $k = \lceil \frac{-1 + \sqrt{1 + 8 \cdot |\text{target}|}}{2} \rceil$ (using `long` to avoid overflow) reduces the time complexity to **$O(1)$**.
