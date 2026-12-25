# 2469. Convert the Temperature

| Property | Value |
| :--- | :--- |
| **Difficulty** | Easy |
| **Category** | Math |
| **LeetCode** | [2469. Convert the Temperature](https://leetcode.com/problems/convert-the-temperature/) |
| **Solution** | [2469. Convert the Temperature.java](./2469.%20Convert%20the%20Temperature.java) |

---

## Problem Statement

You are given a non-negative floating-point number rounded to two decimal places `celsius`, that denotes the **temperature in Celsius**.

You should convert Celsius into **Kelvin** and **Fahrenheit** and return it as an array `ans = [kelvin, fahrenheit]`.

Return *the array `ans`*. Answers within `10⁻⁵` of the actual answer will be accepted.

Note that:
- `Kelvin = Celsius + 273.15`
- `Fahrenheit = Celsius * 1.80 + 32.00`

---

## Examples & Test Cases

### Example 1
```text
Input: celsius = 36.50
Output: [309.65000,97.70000]
Explanation: Temperature at 36.50 Celsius converted in Kelvin is 309.65 and converted in Fahrenheit is 97.70.
```

### Example 2
```text
Input: celsius = 122.11
Output: [395.26000,251.79800]
Explanation: Temperature at 122.11 Celsius converted in Kelvin is 395.26 and converted in Fahrenheit is 251.798.
```

### Additional Edge-Case Test Cases
| Input (`celsius`) | Expected Output | Notes |
| :--- | :--- | :--- |
| `0.00` | `[273.15000, 32.00000]` | Freezing point of water (lower bound) |
| `100.00` | `[373.15000, 212.00000]` | Boiling point of water |
| `1000.00` | `[1273.15000, 1832.00000]` | Upper constraint boundary |

---

## Constraints

- `0 <= celsius <= 1000`

---

## Approach & Intuition

**Technique:** Direct Formula Evaluation

Apply the two standard temperature conversion formulas directly using Java `double` precision (which provides ~15–17 decimal digits of accuracy, far exceeding the required `10⁻⁵` tolerance) and return both results in a two-element array.

### Algorithm
1. Compute `kelvin = celsius + 273.15`.
2. Compute `fahrenheit = (celsius * 1.80) + 32.00`.
3. Return `new double[] { kelvin, fahrenheit }`.

---

## Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :--- | :--- |
| **Time** | $O(1)$ | Fixed number of floating-point arithmetic operations. |
| **Space** | $O(1)$ | Returns a fixed-size 2-element `double[]` array. |
