# 442. Find All Duplicates in an Array

| Property | Value |
| :--- | :--- |
| **Difficulty** | Medium |
| **Category** | Arrays and Hashing / Cyclic Sort |
| **LeetCode** | [442. Find All Duplicates in an Array](https://leetcode.com/problems/find-all-duplicates-in-an-array/) |
| **Solution** | [442. Find All Duplicates in an Array.java](./442.%20Find%20All%20Duplicates%20in%20an%20Array.java) |

---

## Problem Statement

Given an integer array `nums` of length `n` where all the integers of `nums` are in the range `[1, n]` and each integer appears **once** or **twice**, return *an array of all the integers that appears **twice***.

You must write an algorithm that runs in **`O(n)`** time and uses only constant auxiliary space, excluding the space needed to store the output.

---

## Examples & Test Cases

### Example 1
```text
Input: nums = [4,3,2,7,8,2,3,1]
Output: [2,3]
```

### Example 2
```text
Input: nums = [1,1,2]
Output: [1]
```

### Example 3
```text
Input: nums = [1]
Output: []
```

### Additional Edge-Case Test Cases
| Input (`nums`) | Expected Output | Notes |
| :--- | :--- | :--- |
| `[2,2]` | `[2]` | Minimum array with a duplicate |
| `[1,2,3,4]` | `[]` | No duplicates present |
| `[4,3,2,1,4,3,2,1]` | `[1,2,3,4]` (any order) | Every element appears twice |

---

## Constraints

- `n == nums.length`
- `1 <= n <= 10⁵`
- `1 <= nums[i] <= n`
- Each element in `nums` appears **once or twice**.

---

## Approach & Intuition

**Technique:** Cyclic Sort (In-Place Index Placement)

Since every value lies in `[1, n]`, its target index is `correct = nums[i] - 1`.
- Swap `nums[i]` into index `nums[i] - 1` whenever `nums[i] != nums[correct]`.
- When a number appears twice, the first copy claims its proper index `v - 1`. The second copy cannot swap there (since `nums[i] == nums[correct]`), so it stays stranded in a mismatched index belonging to a missing number.
- In a second linear pass, every index `j - 1` where `nums[j - 1] != j` contains a **duplicate value** `nums[j - 1]`.

### Algorithm
1. Initialize `i = 0`.
2. While `i < nums.length`:
   - Set `correct = nums[i] - 1`.
   - If `correct < nums.length && nums[i] != nums[correct]`, swap `nums[i]` and `nums[correct]`.
   - Else increment `i`.
3. Create an empty `ArrayList<Integer> list`.
4. For `j = 1` to `nums.length`:
   - If `nums[j - 1] != j`, add `nums[j - 1]` to `list`.
5. Return `list`.

### Dry Run (`nums = [4, 3, 2, 7, 8, 2, 3, 1]`)
After Cyclic Sort:
```text
Index:  0  1  2  3  4  5  6  7
Ideal:  1  2  3  4  5  6  7  8
Actual: 1  2  3  4  3  2  7  8
                    ^  ^
```
- At `j = 5`: `nums[4] = 3 != 5` → add `3`
- At `j = 6`: `nums[5] = 2 != 6` → add `2`

Returns `[3, 2]` (LeetCode accepts any order).

---

## Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :--- | :--- |
| **Time** | $O(n)$ | Every swap puts at least one element into its final position (at most $n$ swaps total), followed by a single $O(n)$ collection pass. |
| **Space** | $O(1)$ auxiliary | Rearranging happens in-place; only the required output list uses extra space. |

---

## Alternative Approaches

- **In-Place Sign Marking:** Iterate through `nums`, let `idx = Math.abs(num) - 1`. If `nums[idx] < 0`, `idx + 1` is a duplicate; otherwise negate `nums[idx]`. Also $O(n)$ time and $O(1)$ auxiliary space, and avoids swapping.
