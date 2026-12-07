<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset=".github/assets/banner-dark.svg">
    <source media="(prefers-color-scheme: light)" srcset=".github/assets/banner-light.svg">
    <img src=".github/assets/banner-dark.svg" width="100%" alt="Interview DSA Playbook: three bars fill at different speeds for brute force, HashMap and two pointers.">
  </picture>
</p>

A Java playbook for coding interviews. Each problem is solved three ways, from brute force to optimal, with the time and space cost of each written next to the code. It grows one pattern at a time.

![Java](https://img.shields.io/badge/Java-1F1F24?logo=openjdk&logoColor=FFD23F)
![Patterns](https://img.shields.io/badge/patterns-Two_Pointers-1F1F24?labelColor=1F1F24&color=FFD23F)
![Status](https://img.shields.io/badge/status-growing-EE6C4D?labelColor=1F1F24)

## Problems so far

| Pattern | Problem | Brute force | Better | Optimal |
|---|---|---|---|---|
| Two Pointers | Two Sum | Two loops, O(n^2) time, O(1) space | HashMap, O(n) time, O(n) space | Two pointers, O(n) time, O(1) space (needs a sorted array) |
| Two Pointers | Remove Duplicates from Sorted Array | HashSet, O(n) time, O(n) space | Extra array, O(n) time, O(n) space | Two pointers, O(n) time, O(1) space |

Each file opens with a header comment: the problem, an example, then the three approaches with their complexity.

## Run an example

```bash
javac -d out src/TwoPointers/TwoSum.java
java -cp out TwoPointers.TwoSum
```

`TwoSum` prints the result of the brute force, better and optimal methods side by side. `RemoveDuplicatesFromSortedArray` is written as a LeetCode-style `Solution` class with no `main`.

## Project structure

```
src/TwoPointers/
├── TwoSum.java
└── RemoveDuplicatesFromSortedArray.java
```

Related: [DSA_BLIND_75](https://github.com/Nayeemshaik29/DSA_BLIND_75) and the [DSA notes](https://github.com/Nayeemshaik29/DSA).

## Author

**Shaik Nayeem Basha**, Associate Software Engineer.
[GitHub](https://github.com/Nayeemshaik29) · [LinkedIn](https://www.linkedin.com/in/nayeem-shaik29/)
