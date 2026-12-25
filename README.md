<div align="center">

# ⚡ LeetCode Solutions in Java

*A structured, documented, and data-tracked repository of LeetCode problem solutions in Java — complete with problem statements, edge-case test suites, dry runs, complexity analyses, and real submission benchmarks.*

<br/>

[![Language](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://github.com/vikas-slr/Leetcode-Java)
[![Solved](https://img.shields.io/badge/Solved-19-2F81F7?style=for-the-badge&logo=leetcode&logoColor=white)](#problem-explorer)
[![Easy](https://img.shields.io/badge/Easy-15-00B8A3?style=for-the-badge)](#problem-explorer)
[![Medium](https://img.shields.io/badge/Medium-4-FFC01E?style=for-the-badge)](#problem-explorer)
[![Hard](https://img.shields.io/badge/Hard-0-FF375F?style=for-the-badge)](#problem-explorer)
[![Avg Runtime Beats](https://img.shields.io/badge/Avg_Time_Beats-80.45%25-3FB950?style=for-the-badge)](#performance-benchmarks)
[![Stats JSON](https://img.shields.io/badge/Data-stats.json-A371F7?style=for-the-badge&logo=json&logoColor=white)](./stats.json)

<br/>

**[Analytics Dashboard](#-analytics-dashboard)** · **[Performance](#-performance-benchmarks)** · **[Technique Map](#-technique-distribution--pattern-map)** · **[Problem Explorer](#-problem-explorer)** · **[Optimization Radar](#-optimization-radar)** · **[stats.json](#-machine-readable-stats)**

</div>

---

## 📊 Analytics Dashboard

<div align="center">
  <img src="./assets/stats-dashboard.svg" alt="LeetCode Java Analytics Dashboard" width="100%" />
</div>

| Metric | Value | Notes |
| :--- | :--- | :--- |
| **Total Solved** | **19** | `15` Easy · `4` Medium · `0` Hard |
| **Average Runtime Beats** | **80.45%** | Computed across all 19 latest Leet2Hub commits |
| **Average Memory Beats** | **53.30%** | Peak: **96.48%** on `#744` |
| **100% Runtime Club** | **9 / 19** | `#7`, `#9`, `#35`, `#704`, `#744`, `#1281`, `#2235`, `#2413`, `#2469` |
| **Last Updated** | **2026-12-25** | Tracked in [stats.json](./stats.json) |

---

## 🚀 Performance Benchmarks

> Hover over any bar pair in the chart below to view the exact problem title, runtime percentile, and memory percentile.

<div align="center">
  <img src="./assets/performance-chart.svg" alt="Runtime and Memory Beats by Problem" width="100%" />
</div>

---

## 🧭 Technique Distribution & Pattern Map

### Problems by Algorithmic Technique

```mermaid
pie showData
    title Algorithmic Techniques Across 19 Solved Problems
    "Cyclic Sort" : 4
    "Binary Search" : 3
    "Math & Digit Manipulation" : 3
    "Math & Number Theory" : 2
    "Direct Arithmetic" : 2
    "Cycle Detection" : 1
    "Sieve of Eratosthenes" : 1
    "Two Pointers" : 1
    "Math & Greedy" : 1
    "Parity / Sorting" : 1
```

### Repository Pattern Map

```mermaid
flowchart LR
    Repo["LeetCode-Java<br/>(19 Solved)"]

    Repo --> AH["01. Arrays & Hashing<br/>(10)"]
    Repo --> TP["02. Two Pointers<br/>(1)"]
    Repo --> SS["05. Sorting & Searching<br/>(1)"]
    Repo --> MA["13. Math<br/>(7)"]

    AH --> CS["Cyclic Sort<br/>#268 · #442 · #448 · #645"]
    AH --> BS["Binary Search<br/>#35 · #704 · #744"]
    AH --> OT["Cycle / Sieve / Parity<br/>#202 · #204 · #905"]

    TP --> RV["Opposite Ends<br/>#344"]
    SS --> GR["Symmetry & Parity<br/>#754"]

    MA --> DM["Digit Ops<br/>#7 · #9 · #1281"]
    MA --> NT["Number Theory<br/>#1952 · #2413"]
    MA --> AR["Direct Formula<br/>#2235 · #2469"]
```

---

## 🗂️ Problem Explorer

Click any category below to expand its full table with complexity analysis, real submission percentiles, and direct links to each problem's `README.md`, Java source, and LeetCode page.

<details open>
<summary><strong>01. Arrays and Hashing</strong> — 10 problems (8 Easy · 2 Medium)</summary>

<br/>

| # | Problem | Difficulty | Technique | Time | Space | Time Beats | Mem Beats | Links |
| :---: | :--- | :---: | :--- | :---: | :---: | :---: | :---: | :--- |
| 35 | Search Insert Position | 🟢 Easy | Binary Search | $O(\log n)$ | $O(1)$ | **100.00%** | 62.16% | [Docs](./01-Arrays-and-Hashing/35.%20Search%20Insert%20Position/README.md) · [Java](./01-Arrays-and-Hashing/35.%20Search%20Insert%20Position/35.%20Search%20Insert%20Position.java) · [LC](https://leetcode.com/problems/search-insert-position/) |
| 202 | Happy Number | 🟢 Easy | Cycle Detection | $O(\log n)$ | $O(1)$ | 99.90% | 84.96% | [Docs](./01-Arrays-and-Hashing/202.%20Happy%20Number/README.md) · [Java](./01-Arrays-and-Hashing/202.%20Happy%20Number/202.%20Happy%20Number.java) · [LC](https://leetcode.com/problems/happy-number/) |
| 204 | Count Primes | 🟡 Medium | Sieve of Eratosthenes | $O(n \log \log n)$ | $O(n)$ | 16.52% | 5.44% | [Docs](./01-Arrays-and-Hashing/204.%20Count%20Primes/README.md) · [Java](./01-Arrays-and-Hashing/204.%20Count%20Primes/204.%20Count%20Primes.java) · [LC](https://leetcode.com/problems/count-primes/) |
| 268 | Missing Number | 🟢 Easy | Cyclic Sort | $O(n)$ | $O(1)$ | 27.06% | 62.76% | [Docs](./01-Arrays-and-Hashing/268.%20Missing%20Number/README.md) · [Java](./01-Arrays-and-Hashing/268.%20Missing%20Number/268.%20Missing%20Number.java) · [LC](https://leetcode.com/problems/missing-number/) |
| 442 | Find All Duplicates in an Array | 🟡 Medium | Cyclic Sort | $O(n)$ | $O(1)$ aux | 94.57% | 71.19% | [Docs](./01-Arrays-and-Hashing/442.%20Find%20All%20Duplicates%20in%20an%20Array/README.md) · [Java](./01-Arrays-and-Hashing/442.%20Find%20All%20Duplicates%20in%20an%20Array/442.%20Find%20All%20Duplicates%20in%20an%20Array.java) · [LC](https://leetcode.com/problems/find-all-duplicates-in-an-array/) |
| 448 | Find All Numbers Disappeared in an Array | 🟢 Easy | Cyclic Sort | $O(n)$ | $O(1)$ aux | 55.07% | 80.50% | [Docs](./01-Arrays-and-Hashing/448.%20Find%20All%20Numbers%20Disappeared%20in%20an%20Array/README.md) · [Java](./01-Arrays-and-Hashing/448.%20Find%20All%20Numbers%20Disappeared%20in%20an%20Array/448.%20Find%20All%20Numbers%20Disappeared%20in%20an%20Array.java) · [LC](https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/) |
| 645 | Set Mismatch | 🟢 Easy | Cyclic Sort | $O(n)$ | $O(1)$ | 66.21% | 75.17% | [Docs](./01-Arrays-and-Hashing/645.%20Set%20Mismatch/README.md) · [Java](./01-Arrays-and-Hashing/645.%20Set%20Mismatch/645.%20Set%20Mismatch.java) · [LC](https://leetcode.com/problems/set-mismatch/) |
| 704 | Binary Search | 🟢 Easy | Binary Search | $O(\log n)$ | $O(1)$ | **100.00%** | 66.26% | [Docs](./01-Arrays-and-Hashing/704.%20Binary%20Search/README.md) · [Java](./01-Arrays-and-Hashing/704.%20Binary%20Search/704.%20Binary%20Search.java) · [LC](https://leetcode.com/problems/binary-search/) |
| 744 | Find Smallest Letter Greater Than Target | 🟢 Easy | Binary Search | $O(\log n)$ | $O(1)$ | **100.00%** | **96.48%** | [Docs](./01-Arrays-and-Hashing/744.%20Find%20Smallest%20Letter%20Greater%20Than%20Target/README.md) · [Java](./01-Arrays-and-Hashing/744.%20Find%20Smallest%20Letter%20Greater%20Than%20Target/744.%20Find%20Smallest%20Letter%20Greater%20Than%20Target.java) · [LC](https://leetcode.com/problems/find-smallest-letter-greater-than-target/) |
| 905 | Sort Array By Parity | 🟢 Easy | Parity / Sorting | $O(n^2)$ | $O(1)$ | 4.26% | 79.28% | [Docs](./01-Arrays-and-Hashing/905.%20Sort%20Array%20By%20Parity/README.md) · [Java](./01-Arrays-and-Hashing/905.%20Sort%20Array%20By%20Parity/905.%20Sort%20Array%20By%20Parity.java) · [LC](https://leetcode.com/problems/sort-array-by-parity/) |

</details>

<details>
<summary><strong>02. Two Pointers</strong> — 1 problem (1 Easy)</summary>

<br/>

| # | Problem | Difficulty | Technique | Time | Space | Time Beats | Mem Beats | Links |
| :---: | :--- | :---: | :--- | :---: | :---: | :---: | :---: | :--- |
| 344 | Reverse String | 🟢 Easy | Two Pointers | $O(n)$ | $O(1)$ | 99.49% | 81.88% | [Docs](./02-Two-Pointers/344.%20Reverse%20String/README.md) · [Java](./02-Two-Pointers/344.%20Reverse%20String/344.%20Reverse%20String.java) · [LC](https://leetcode.com/problems/reverse-string/) |

</details>

<details>
<summary><strong>05. Sorting and Searching</strong> — 1 problem (1 Medium)</summary>

<br/>

| # | Problem | Difficulty | Technique | Time | Space | Time Beats | Mem Beats | Links |
| :---: | :--- | :---: | :--- | :---: | :---: | :---: | :---: | :--- |
| 754 | Reach a Number | 🟡 Medium | Math & Greedy | $O(\sqrt{\|\text{target}\|})$ | $O(1)$ | 83.82% | 58.65% | [Docs](./05-Sorting-and-Searching/754.%20Reach%20a%20Number/README.md) · [Java](./05-Sorting-and-Searching/754.%20Reach%20a%20Number/754.%20Reach%20a%20Number.java) · [LC](https://leetcode.com/problems/reach-a-number/) |

</details>

<details>
<summary><strong>13. Math</strong> — 7 problems (6 Easy · 1 Medium)</summary>

<br/>

| # | Problem | Difficulty | Technique | Time | Space | Time Beats | Mem Beats | Links |
| :---: | :--- | :---: | :--- | :---: | :---: | :---: | :---: | :--- |
| 7 | Reverse Integer | 🟡 Medium | Math & Digit Manipulation | $O(\log_{10} \|x\|)$ | $O(1)$ | **100.00%** | 6.59% | [Docs](./13-Math/7.%20Reverse%20Integer/README.md) · [Java](./13-Math/7.%20Reverse%20Integer/7.%20Reverse%20Integer.java) · [LC](https://leetcode.com/problems/reverse-integer/) |
| 9 | Palindrome Number | 🟢 Easy | Math & Digit Manipulation | $O(\log_{10} x)$ | $O(1)$ | **100.00%** | 8.60% | [Docs](./13-Math/9.%20Palindrome%20Number/README.md) · [Java](./13-Math/9.%20Palindrome%20Number/9.%20Palindrome%20Number.java) · [LC](https://leetcode.com/problems/palindrome-number/) |
| 1281 | Subtract the Product and Sum of Digits of an Integer | 🟢 Easy | Math & Digit Manipulation | $O(\log_{10} n)$ | $O(1)$ | **100.00%** | 10.83% | [Docs](./13-Math/1281.%20Subtract%20the%20Product%20and%20Sum%20of%20Digits%20of%20an%20Integer/README.md) · [Java](./13-Math/1281.%20Subtract%20the%20Product%20and%20Sum%20of%20Digits%20of%20an%20Integer/1281.%20Subtract%20the%20Product%20and%20Sum%20of%20Digits%20of%20an%20Integer.java) · [LC](https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/) |
| 1952 | Three Divisors | 🟢 Easy | Math & Number Theory | $O(n)$ | $O(1)$ | 81.63% | 83.07% | [Docs](./13-Math/1952.%20Three%20Divisors/README.md) · [Java](./13-Math/1952.%20Three%20Divisors/1952.%20Three%20Divisors.java) · [LC](https://leetcode.com/problems/three-divisors/) |
| 2235 | Add Two Integers | 🟢 Easy | Direct Arithmetic | $O(1)$ | $O(1)$ | **100.00%** | 6.83% | [Docs](./13-Math/2235.%20Add%20Two%20Integers/README.md) · [Java](./13-Math/2235.%20Add%20Two%20Integers/2235.%20Add%20Two%20Integers.java) · [LC](https://leetcode.com/problems/add-two-integers/) |
| 2413 | Smallest Even Multiple | 🟢 Easy | Math & Number Theory | $O(1)$ | $O(1)$ | **100.00%** | 61.33% | [Docs](./13-Math/2413.%20Smallest%20Even%20Multiple/README.md) · [Java](./13-Math/2413.%20Smallest%20Even%20Multiple/2413.%20Smallest%20Even%20Multiple.java) · [LC](https://leetcode.com/problems/smallest-even-multiple/) |
| 2469 | Convert the Temperature | 🟢 Easy | Direct Arithmetic | $O(1)$ | $O(1)$ | **100.00%** | 10.76% | [Docs](./13-Math/2469.%20Convert%20the%20Temperature/README.md) · [Java](./13-Math/2469.%20Convert%20the%20Temperature/2469.%20Convert%20the%20Temperature.java) · [LC](https://leetcode.com/problems/convert-the-temperature/) |

</details>

---

## 🎯 Optimization Radar

Documented opportunities to improve runtime, memory, or interview readiness (detailed in each problem's `README.md`):

| Problem | Current Approach | Recommended Upgrade | Expected Gain |
| :--- | :--- | :--- | :--- |
| **#905 Sort Array By Parity** | Bubble-style adjacent swap ($O(n^2)$) | Opposite-ends Two-Pointer partition | $O(n^2) \to O(n)$ runtime |
| **#204 Count Primes** | `int[n]` sieve with `Math.sqrt(n)` | `boolean[n]` sieve with `k * k < n` | ~4× less memory & faster loop |
| **#268 Missing Number** | In-place Cyclic Sort | XOR bit manipulation or Gauss sum | No input mutation, fewer ops |
| **#1952 Three Divisors** | Brute-force divisor scan ($O(n)$) | Check if $n = p^2$ for prime $p$ | $O(n) \to O(n^{1/4})$ runtime |
| **#7 Reverse Integer** | Uses 64-bit `long` for overflow check | Pre-multiplication 32-bit `int` guard | Meets strict 32-bit constraint |
| **#9 Palindrome Number** | Reverses full integer | Reverse second half only | Zero overflow risk, half the iterations |

---

## 📁 Machine-Readable Stats

All charts and summary numbers in this repository are backed by **[stats.json](./stats.json)** — useful for automation, dashboards, GitHub Actions, or portfolio websites.

<details>
<summary><strong>Preview <code>stats.json</code> structure</strong></summary>

```json
{
  "repository": "vikas-slr/Leetcode-Java",
  "language": "Java",
  "lastUpdated": "2026-12-25",
  "summary": {
    "totalSolved": 19,
    "byDifficulty": { "Easy": 15, "Medium": 4, "Hard": 0 },
    "byCategory": {
      "Arrays and Hashing": 10,
      "Two Pointers": 1,
      "Sorting and Searching": 1,
      "Math": 7
    },
    "performance": {
      "averageTimeBeats": 80.45,
      "averageMemoryBeats": 53.3,
      "hundredPercentRuntimeCount": 9
    }
  },
  "problems": [ ... ]
}
```

</details>

---

## 🏗️ Repository Structure

```text
Leetcode-Java/
├── 01-Arrays-and-Hashing/          # 10 problems (Binary Search, Cyclic Sort, Sieve, ...)
│   └── <id>. <Title>/
│       ├── <id>. <Title>.java
│       └── README.md
├── 02-Two-Pointers/                # 1 problem
├── 05-Sorting-and-Searching/       # 1 problem
├── 13-Math/                        # 7 problems
├── assets/
│   ├── stats-dashboard.svg         # KPI cards, difficulty donut & category bars
│   └── performance-chart.svg       # Runtime & memory beats bar chart
├── stats.json                      # Machine-readable progress & benchmark dataset
└── README.md
```

<div align="center">

<sub>Built with consistency and curiosity · Happy Coding! 🚀</sub>

</div>
