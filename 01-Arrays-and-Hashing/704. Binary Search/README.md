# 704. Binary Search

| Property | Value |
| :--- | :--- |
| **Difficulty** | Easy |
| **Category** | Arrays and Hashing / Binary Search |
| **LeetCode** | [704. Binary Search](https://leetcode.com/problems/binary-search/) |
| **Solution** | [704. Binary Search.java](./704.%20Binary%20Search.java) |

---

## Problem Statement

Given an array of integers `nums` which is sorted in ascending order, and an integer `target`, write a function to search `target` in `nums`. If `target` exists, then return its index. Otherwise, return `-1`.

You must write an algorithm with **`O(log n)`** runtime complexity.

---

## Examples & Test Cases

### Example 1
```text
Input: nums = [-1,0,3,5,9,12], target = 9
Output: 4
Explanation: 9 exists in nums and its index is 4
```

### Example 2
```text
Input: nums = [-1,0,3,5,9,12], target = 2
Output: -1
Explanation: 2 does not exist in nums so return -1
```

### Additional Edge-Case Test Cases
| Input (`nums`, `target`) | Expected Output | Notes |
| :--- | :--- | :--- |
| `[5]`, `5` | `0` | Single-element match |
| `[5]`, `-5` | `-1` | Single-element miss |
| `[-1,0,3,5,9,12]`, `-1` | `0` | Target at left boundary |
| `[-1,0,3,5,9,12]`, `12` | `5` | Target at right boundary |

---

## Constraints

- `1 <= nums.length <= 10⁴`
- `-10⁴ < nums[i], target < 10⁴`
- All the integers in `nums` are **unique**.
- `nums` is sorted in **ascending** order.

---

## Approach & Intuition

**Technique:** Iterative Binary Search

Because `nums` is sorted in strictly ascending order, comparing `target` against the middle element immediately eliminates half of the remaining search range:
- If `nums[middle] == target`, we found it—return `middle`.
- If `nums[middle] > target`, `target` can only lie in the left half `[start, middle - 1]`.
- If `nums[middle] < target`, `target` can only lie in the right half `[middle + 1, end]`.

If the search window becomes empty (`start > end`), `target` does not exist in `nums`, so return `-1`.

### Algorithm
1. Set `start = 0`, `end = nums.length - 1`, `middle = (start + end) / 2`.
2. While `start <= end`:
   - If `nums[middle] > target`: `end = middle - 1`, recompute `middle`.
   - Else if `nums[middle] < target`: `start = middle + 1`, recompute `middle`.
   - Else: return `middle`.
3. Return `-1`.

### Dry Run (`nums = [-1, 0, 3, 5, 9, 12]`, `target = 9`)
| Iteration | `start` | `end` | `middle` | `nums[middle]` | Action |
| :--- | :--- | :--- | :--- | :--- | :--- |
| 1 | `0` | `5` | `2` | `3` | `3 < 9` → `start = 3` |
| 2 | `3` | `5` | `4` | `9` | `9 == 9` → return `4` |

---

## Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :--- | :--- |
| **Time** | $O(\log n)$ | Half of the remaining array is discarded on every comparison. |
| **Space** | $O(1)$ | Iterative implementation uses constant extra variables (unlike recursion, which uses $O(\log n)$ call stack). |

---

## Best-Practice Note

- **Overflow-safe midpoint:** Computing `int middle = start + (end - start) / 2;` inside the loop avoids potential signed 32-bit integer overflow when `start + end > Integer.MAX_VALUE`.
