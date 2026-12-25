# 448. Find All Numbers Disappeared in an Array

| Property | Value |
| :--- | :--- |
| **Difficulty** | Easy |
| **Category** | Arrays and Hashing / Cyclic Sort |
| **LeetCode** | [448. Find All Numbers Disappeared in an Array](https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/) |
| **Solution** | [448. Find All Numbers Disappeared in an Array.java](./448.%20Find%20All%20Numbers%20Disappeared%20in%20an%20Array.java) |

---

## Problem Statement

Given an array `nums` of `n` integers where `nums[i]` is in the range `[1, n]`, return *an array of all the integers in the range `[1, n]` that do not appear in `nums`*.

---

## Examples & Test Cases

### Example 1
```text
Input: nums = [4,3,2,7,8,2,3,1]
Output: [5,6]
```

### Example 2
```text
Input: nums = [1,1]
Output: [2]
```

### Additional Edge-Case Test Cases
| Input (`nums`) | Expected Output | Notes |
| :--- | :--- | :--- |
| `[1]` | `[]` | Single element, nothing missing |
| `[2,2,2]` | `[1,3]` | Value can appear more than twice |
| `[1,2,3,4]` | `[]` | Complete range present |

---

## Constraints

- `n == nums.length`
- `1 <= n <= 10⁵`
- `1 <= nums[i] <= n`

**Follow-up:** Could you do it without extra space and in `O(n)` runtime? You may assume the returned list does not count as extra space.

---

## Approach & Intuition

**Technique:** Cyclic Sort (In-Place Index Placement)

Every value `v` in `[1, n]` belongs at index `v - 1`. This is the exact dual of LeetCode **442 (Find All Duplicates in an Array)**:
- Place each number at `correct = nums[i] - 1` by swapping until either it is already in place or its target slot already contains the same value (duplicate).
- In the second pass, whenever `nums[j - 1] != j`, the value **`j`** (not `nums[j - 1]`) is missing from the array.

### Algorithm
1. Initialize `i = 0`.
2. While `i < nums.length`:
   - Set `correct = nums[i] - 1`.
   - If `correct < nums.length && nums[i] != nums[correct]`, swap `nums[i]` and `nums[correct]`.
   - Else increment `i`.
3. Create `List<Integer> list = new ArrayList<>()`.
4. For `j = 1` to `nums.length`:
   - If `nums[j - 1] != j`, add `j` to `list`.
5. Return `list`.

### Dry Run (`nums = [4, 3, 2, 7, 8, 2, 3, 1]`)
After Cyclic Sort:
```text
Index:  0  1  2  3  4  5  6  7
Ideal:  1  2  3  4  5  6  7  8
Actual: 1  2  3  4  3  2  7  8
                    ^  ^
```
- At `j = 5`: `nums[4] = 3 != 5` → add `5`
- At `j = 6`: `nums[5] = 2 != 6` → add `6`

Returns `[5, 6]`.

---

## Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :--- | :--- |
| **Time** | $O(n)$ | Each swap positions at least one element correctly (at most $n$ swaps), followed by a single linear scan. |
| **Space** | $O(1)$ auxiliary | Sorting occurs in-place; only the returned output list uses extra space. |

---

## Alternative Approaches

- **In-Place Sign Marking:** Mark `nums[Math.abs(val) - 1]` as negative for every seen value. Afterward, every index `i` holding a positive number means `i + 1` never appeared.
- **HashSet:** Insert all elements into a `HashSet` and check which values from `1..n` are absent. Simple and non-mutating, at the cost of $O(n)$ extra space.
