# 645. Set Mismatch

| Property | Value |
| :--- | :--- |
| **Difficulty** | Easy |
| **Category** | Arrays and Hashing / Cyclic Sort |
| **LeetCode** | [645. Set Mismatch](https://leetcode.com/problems/set-mismatch/) |
| **Solution** | [645. Set Mismatch.java](./645.%20Set%20Mismatch.java) |

---

## Problem Statement

You have a set of integers `s`, which originally contains all the numbers from `1` to `n`. Unfortunately, due to some error, one of the numbers in `s` got duplicated to another number in the set, which results in **repetition of one number** and **loss of another number**.

You are given an integer array `nums` representing the data status of this set after the error.

Find the number that occurs twice and the number that is missing and return them in the form of an array `[duplicate, missing]`.

---

## Examples & Test Cases

### Example 1
```text
Input: nums = [1,2,2,4]
Output: [2,3]
```

### Example 2
```text
Input: nums = [1,1]
Output: [1,2]
```

### Additional Edge-Case Test Cases
| Input (`nums`) | Expected Output | Notes |
| :--- | :--- | :--- |
| `[2,2]` | `[2,1]` | Missing value is `1` (at index `0`) |
| `[3,2,3,4,6,5]` | `[3,1]` | Unsorted input with missing value `1` |
| `[1,2,3,3]` | `[3,4]` | Missing value is `n` (at last index) |

---

## Constraints

- `2 <= nums.length <= 10⁴`
- `1 <= nums[i] <= nums.length` (Guaranteed by the problem statement: originally `1..n` with one duplicate and one missing.)

---

## Approach & Intuition

**Technique:** Cyclic Sort (In-Place Index Placement)

This combines the ideas from **442 (Find All Duplicates)** and **448 (Find All Numbers Disappeared)**:
- Since every element belongs in `[1, n]`, move each element `nums[i]` to its correct index `correct = nums[i] - 1`.
- After cyclic sort completes, exactly **one** index `j - 1` will be out of place:
  - The value sitting at that index (`nums[j - 1]`) is the **duplicate**.
  - The value expected at that index (`j`) is the **missing** number.

### Algorithm
1. Initialize `i = 0`.
2. While `i < nums.length`:
   - Set `correct = nums[i] - 1`.
   - If `correct < nums.length && nums[i] != nums[correct]`, swap `nums[i]` and `nums[correct]`.
   - Else increment `i`.
3. Scan `j` from `1` to `nums.length`: stop at the first `j` where `nums[j - 1] != j`.
4. Return `new int[] { nums[j - 1], j }`.

### Dry Run (`nums = [1, 2, 2, 4]`)
- `i = 0`: `1` is already at index `0`.
- `i = 1`: `2` is already at index `1`.
- `i = 2`: `correct = 1`, `nums[2] == nums[1] == 2` → advance `i`.
- `i = 3`: `4` is already at index `3`.
- Second pass:
  - `j = 1`: `nums[0] == 1`
  - `j = 2`: `nums[1] == 2`
  - `j = 3`: `nums[2] == 2 != 3` → stop!
- Returns `{ nums[2], 3 }` = `[2, 3]`.

---

## Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :--- | :--- |
| **Time** | $O(n)$ | Cyclic sort performs at most $n$ swaps, followed by a single linear scan to locate the mismatch. |
| **Space** | $O(1)$ | Operates in-place without hash maps or frequency arrays. |

---

## Alternative Approaches

- **Frequency Array / HashSet:** Count occurrences in an array of size `n + 1`; count `2` is the duplicate, count `0` is the missing number. $O(n)$ time and $O(n)$ space, without mutating `nums`.
- **Math (Sum & Sum of Squares):** Compute differences from expected $\sum i$ and $\sum i^2$ (using `long` to avoid overflow). Finds `(duplicate, missing)` in $O(n)$ time and $O(1)$ space without mutation.
