# 905. Sort Array By Parity

| Property | Value |
| :--- | :--- |
| **Difficulty** | Easy |
| **Category** | Arrays and Hashing / Two Pointers |
| **LeetCode** | [905. Sort Array By Parity](https://leetcode.com/problems/sort-array-by-parity/) |
| **Solution** | [905. Sort Array By Parity.java](./905.%20Sort%20Array%20By%20Parity.java) |

---

## Problem Statement

Given an integer array `nums`, move all the even integers at the beginning of the array followed by all the odd integers.

Return ***any array** that satisfies this condition*.

---

## Examples & Test Cases

### Example 1
```text
Input: nums = [3,1,2,4]
Output: [2,4,3,1]
Explanation: The outputs [4,2,3,1], [2,4,1,3], and [4,2,1,3] would also be accepted.
```

### Example 2
```text
Input: nums = [0]
Output: [0]
```

### Additional Edge-Case Test Cases
| Input (`nums`) | Valid Output Example | Notes |
| :--- | :--- | :--- |
| `[2,4,6]` | `[2,4,6]` | Already all even (exits after 1 pass) |
| `[1,3,5]` | `[1,3,5]` | Already all odd (exits after 1 pass) |
| `[1,2,1,2,1,2]` | `[2,2,2,1,1,1]` | Alternating parity |
| `[0,1,2]` | `[0,2,1]` | `0` is an even integer |

---

## Constraints

- `1 <= nums.length <= 5000`
- `0 <= nums[i] <= 5000`

---

## Approach & Intuition

**Implemented Technique:** In-Place Bubble-Sort-Style Parity Pass (with Early Exit)

The implemented solution treats parity like a sort order (`even < odd`) and repeatedly performs adjacent passes over the array:
- Whenever an **odd** element is immediately followed by an **even** element (`!isEven(nums[j - 1]) && isEven(nums[j])`), they are swapped.
- This pushes even values toward the front while preserving the **relative order** of even elements and odd elements (making it **stable**).
- A boolean flag `isSwap` allows early termination if a full pass completes with zero swaps (the array is already partitioned).

### Algorithm
1. Loop `i` from `0` to `nums.length - 1`:
   - Initialize `isSwap = false`.
   - Loop `j` from `1` to `nums.length - 1`:
     - If `nums[j - 1]` is odd and `nums[j]` is even, swap them and set `isSwap = true`.
   - If `!isSwap`, break early.
2. Return `nums`.

### Dry Run (`nums = [3, 1, 2, 4]`)
- **Pass 1 (`i = 0`):** `[3, 1, 2, 4]` → swap `(1, 2)` → `[3, 2, 1, 4]` → swap `(1, 4)` → `[3, 2, 4, 1]` (`isSwap = true`)
- **Pass 2 (`i = 1`):** `[3, 2, 4, 1]` → swap `(3, 2)` → `[2, 3, 4, 1]` → swap `(3, 4)` → `[2, 4, 3, 1]` (`isSwap = true`)
- **Pass 3 (`i = 2`):** No swaps (`isSwap = false`) → break!

Returns `[2, 4, 3, 1]`.

---

## Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :--- | :--- |
| **Time (Worst / Average)** | $O(n^2)$ | Nested loops over `nums` when even numbers start near the end (e.g., all odds followed by all evens). |
| **Time (Best)** | $O(n)$ | If already partitioned, `isSwap` stays `false` and the loop breaks after a single pass. |
| **Space** | $O(1)$ | Partitioning is performed in-place using only constant auxiliary variables. |

---

## Optimal Alternative (Interview Recommended)

Since the problem does **not** require stability (preserving relative order), a **Two-Pointer** partition achieves optimal **$O(n)$** time and **$O(1)$** space:
- Initialize `left = 0` and `right = nums.length - 1`.
- While `left < right`:
  - If `nums[left] % 2 > nums[right] % 2`, swap `nums[left]` and `nums[right]`.
  - If `nums[left] % 2 == 0`, increment `left`.
  - If `nums[right] % 2 == 1`, decrement `right`.
