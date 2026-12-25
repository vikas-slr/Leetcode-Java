# 268. Missing Number

| Property | Value |
| :--- | :--- |
| **Difficulty** | Easy |
| **Category** | Arrays and Hashing / Cyclic Sort |
| **LeetCode** | [268. Missing Number](https://leetcode.com/problems/missing-number/) |
| **Solution** | [268. Missing Number.java](./268.%20Missing%20Number.java) |

---

## Problem Statement

Given an array `nums` containing `n` distinct numbers in the range `[0, n]`, return *the only number in the range that is missing from the array*.

---

## Examples & Test Cases

### Example 1
```text
Input: nums = [3,0,1]
Output: 2
Explanation: n = 3 since there are 3 numbers, so all numbers are in the range [0,3]. 2 is the missing number in the range since it does not appear in nums.
```

### Example 2
```text
Input: nums = [0,1]
Output: 2
Explanation: n = 2 since there are 2 numbers, so all numbers are in the range [0,2]. 2 is the missing number in the range since it does not appear in nums.
```

### Example 3
```text
Input: nums = [9,6,4,2,3,5,7,0,1]
Output: 8
Explanation: n = 9 since there are 9 numbers, so all numbers are in the range [0,9]. 8 is the missing number in the range since it does not appear in nums.
```

### Additional Edge-Case Test Cases
| Input (`nums`) | Expected Output | Notes |
| :--- | :--- | :--- |
| `[0]` | `1` | Single element `0`, missing `n = 1` |
| `[1]` | `0` | Single element `1`, missing `0` |
| `[1,2,3]` | `0` | Missing value is at index `0` |

---

## Constraints

- `n == nums.length`
- `1 <= n <= 10⁴`
- `0 <= nums[i] <= n`
- All the numbers of `nums` are **unique**.

**Follow-up:** Could you implement a solution using only `O(1)` extra space complexity and `O(n)` runtime complexity?

---

## Approach & Intuition

**Technique:** Cyclic Sort (In-Place Index Placement)

Since the array has length `n` and holds distinct values from `[0, n]`, every value `v < n` belongs at index `v`.
- Place each number at its matching index `correct = nums[i]` by swapping until either `nums[i] == n` (no valid slot in the array) or `nums[i] == nums[correct]` (already in place).
- After this pass, scan the array from left to right. The first index `j` where `nums[j] != j` is the missing number.
- If every index `0` through `n - 1` holds its own value, the missing number is `n` (the loop ends with `j == nums.length`).

### Algorithm
1. Initialize `i = 0`.
2. While `i < nums.length`:
   - Let `correct = nums[i]`.
   - If `correct < nums.length` and `nums[i] != nums[correct]`, swap `nums[i]` and `nums[correct]`.
   - Otherwise, increment `i`.
3. Scan `j` from `0` to `nums.length - 1`: stop at the first `j` where `nums[j] != j`.
4. Return `j`.

### Dry Run (`nums = [3, 0, 1]`)
| `i` | `nums` | `correct = nums[i]` | Action |
| :--- | :--- | :--- | :--- |
| `0` | `[3, 0, 1]` | `3` | `3 >= length`, advance `i` to `1` |
| `1` | `[3, 0, 1]` | `0` | Swap index `1` & `0` → `[0, 3, 1]` |
| `1` | `[0, 3, 1]` | `3` | `3 >= length`, advance `i` to `2` |
| `2` | `[0, 3, 1]` | `1` | Swap index `2` & `1` → `[0, 1, 3]` |
| `2` | `[0, 1, 3]` | `3` | `3 >= length`, advance `i` to `3` (done) |

Second pass: `j = 0` (`0 == 0`), `j = 1` (`1 == 1`), `j = 2` (`3 != 2`) → returns `2`.

---

## Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :--- | :--- |
| **Time** | $O(n)$ | Each swap places at least one element into its final position, so at most $n$ swaps occur in the first loop, followed by one linear scan. |
| **Space** | $O(1)$ | Sorting is performed completely in-place using only a few integer variables. |

---

## Alternative Approaches

- **Gauss Sum Formula:** Compute `expected = n * (n + 1) / 2` and subtract the actual array sum. Doesn't mutate the input array (watch for `int` overflow if `n` were much larger).
- **XOR Bit Manipulation:** XOR all indices `0..n` with all values in `nums`. Duplicate pairs cancel (`a ^ a == 0`), leaving the missing number with zero overflow risk and no input mutation.
