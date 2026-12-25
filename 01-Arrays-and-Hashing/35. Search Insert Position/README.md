# 35. Search Insert Position

| Property | Value |
| :--- | :--- |
| **Difficulty** | Easy |
| **Category** | Arrays and Hashing / Binary Search |
| **LeetCode** | [35. Search Insert Position](https://leetcode.com/problems/search-insert-position/) |
| **Solution** | [35. Search Insert Position.java](./35.%20Search%20Insert%20Position.java) |

---

## Problem Statement

Given a sorted array of distinct integers and a target value, return the index if the target is found. If not, return the index where it would be if it were inserted in order.

You must write an algorithm with **`O(log n)`** runtime complexity.

---

## Examples & Test Cases

### Example 1
```text
Input: nums = [1,3,5,6], target = 5
Output: 2
```

### Example 2
```text
Input: nums = [1,3,5,6], target = 2
Output: 1
```

### Example 3
```text
Input: nums = [1,3,5,6], target = 7
Output: 4
```

### Additional Edge-Case Test Cases
| Input (`nums`, `target`) | Expected Output | Notes |
| :--- | :--- | :--- |
| `[1,3,5,6]`, `0` | `0` | Target smaller than all elements (insert at front) |
| `[1]`, `1` | `0` | Single-element exact match |
| `[1]`, `0` | `0` | Single-element insert before |
| `[1]`, `2` | `1` | Single-element insert after |

---

## Constraints

- `1 <= nums.length <= 10⁴`
- `-10⁴ <= nums[i] <= 10⁴`
- `nums` contains **distinct** values sorted in **ascending** order.
- `-10⁴ <= target <= 10⁴`

---

## Approach & Intuition

**Technique:** Binary Search

Because `nums` is sorted in ascending order with distinct elements, we can halve the search space at every step:
- If `nums[middle] == target`, return `middle` immediately.
- If `nums[middle] > target`, discard the right half (`end = middle - 1`).
- If `nums[middle] < target`, discard the left half (`start = middle + 1`).

When the loop finishes without finding `target`:
- If `end < 0`, `target` is smaller than `nums[0]`, and Java integer division keeps `middle == 0`, so returning `middle` yields `0`.
- Otherwise, `middle` equals the last checked index just below `target`, so returning `middle + 1` gives the exact insertion index.

### Algorithm
1. Initialize `start = 0`, `end = nums.length - 1`, `middle = (start + end) / 2`.
2. While `start <= end`:
   - If `nums[middle] > target`, set `end = middle - 1`.
   - Else if `nums[middle] < target`, set `start = middle + 1`.
   - Else return `middle`.
   - Recompute `middle = (start + end) / 2`.
3. If `end < 0 || start < 0`, return `middle`; otherwise return `middle + 1`.

### Dry Run (`nums = [1, 3, 5, 6]`, `target = 2`)
| Iteration | `start` | `end` | `middle` | `nums[middle]` | Action |
| :--- | :--- | :--- | :--- | :--- | :--- |
| 1 | `0` | `3` | `1` | `3` | `3 > 2` → `end = 0`, `middle = 0` |
| 2 | `0` | `0` | `0` | `1` | `1 < 2` → `start = 1`, `middle = 0` |
| End | `1` | `0` | `0` | — | Loop exits; `end >= 0` → return `middle + 1 = 1` |

---

## Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :--- | :--- |
| **Time** | $O(\log n)$ | The search interval is cut in half on every iteration. |
| **Space** | $O(1)$ | Only three index pointers (`start`, `end`, `middle`) are used. |

---

## Implementation Notes & Best Practices

- **Cleaner exit condition:** After a standard binary search loop (`while (start <= end)`), `start` always points directly to the insertion position (even when `target < nums[0]`), so `return start;` eliminates the extra `if/else` check.
- **Overflow-safe midpoint:** Prefer `int middle = start + (end - start) / 2;` over `(start + end) / 2` to prevent integer overflow on very large arrays.
