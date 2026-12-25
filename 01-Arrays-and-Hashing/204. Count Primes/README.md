# 204. Count Primes

| Property | Value |
| :--- | :--- |
| **Difficulty** | Medium |
| **Category** | Arrays and Hashing / Math / Sieve of Eratosthenes |
| **LeetCode** | [204. Count Primes](https://leetcode.com/problems/count-primes/) |
| **Solution** | [204. Count Primes.java](./204.%20Count%20Primes.java) |

---

## Problem Statement

Given an integer `n`, return *the number of prime numbers that are strictly less than `n`*.

---

## Examples & Test Cases

### Example 1
```text
Input: n = 10
Output: 4
Explanation: There are 4 prime numbers less than 10, they are 2, 3, 5, 7.
```

### Example 2
```text
Input: n = 0
Output: 0
```

### Example 3
```text
Input: n = 1
Output: 0
```

### Additional Edge-Case Test Cases
| Input (`n`) | Expected Output | Notes |
| :--- | :--- | :--- |
| `2` | `0` | Primes must be *strictly less* than `n` |
| `3` | `1` | Only `2` is strictly less than `3` |
| `25` | `9` | Boundary where `n = 5²` (`2, 3, 5, 7, 11, 13, 17, 19, 23`) |
| `100` | `25` | Standard sanity check |

---

## Constraints

- `0 <= n <= 5 * 10⁶`

---

## Approach & Intuition

**Technique:** Sieve of Eratosthenes

Checking every integer individually for primality takes $O(n\sqrt{n})$, which exceeds the time limit when $n = 5 \times 10^6$.

The **Sieve of Eratosthenes** solves this efficiently by marking multiples of each prime as composite (not prime):
- Maintain an array `primeArray` of size `n`, initialized to `1` for indices `2` through `n - 1` (assuming all are prime initially).
- For each `k` starting from `2` while `k < Math.sqrt(n)`:
  - If `primeArray[k] == 1` (`k` is prime), mark all multiples `k*k, k*k + k, ... < n` as `0`.
  - **Why start at `k * k`?** Any smaller multiple `k * m` (with `m < k`) has already been marked by a smaller prime factor of `m`.
  - **Why stop at `k < Math.sqrt(n)`?** If `k >= √n`, then `k * k >= n`, so there are no unmarked multiples strictly less than `n`.
- Count the remaining entries with value `1`.

### Algorithm
1. Allocate `int[] primeArray = new int[n]`.
2. Mark indices `2` to `n - 1` as `1`.
3. For `k = 2` while `k < Math.sqrt(n)`:
   - If `primeArray[k] == 1`, set `primeArray[j] = 0` for `j = k * k, k * k + k, ... < n`.
4. Count all indices `g` in `[2, n - 1]` where `primeArray[g] == 1` and return the count.

### Dry Run (`n = 10`)
- Initially prime candidates: `[2, 3, 4, 5, 6, 7, 8, 9]`
- `k = 2` (`2 < √10 ≈ 3.16`): marks `4, 6, 8` as `0`
- `k = 3` (`3 < 3.16`): marks `9` as `0`
- Loop ends (`k = 4 >= 3.16`).
- Remaining marked as `1`: `2, 3, 5, 7` → returns `4`.

---

## Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :--- | :--- |
| **Time** | $O(n \log \log n)$ | The inner loop performs $\sum_{p \le \sqrt{n}} \frac{n}{p}$ operations, which by Mertens' theorem sums to $O(n \log \log n)$. |
| **Space** | $O(n)$ | An `int` array of length `n` stores the primality state of each number below `n`. |

---

## Implementation Notes & Optimizations

- Using `boolean[] isComposite = new boolean[n]` instead of `int[]` reduces memory consumption by **4×** (1 byte per element vs. 4 bytes) and eliminates the initial fill loop.
- Writing `k * k < n` instead of `k < Math.sqrt(n)` avoids repeated floating-point square root calls and potential precision edge cases.
- When `n = 0` or `n = 1`, all loops safely skip execution and return `0`.
