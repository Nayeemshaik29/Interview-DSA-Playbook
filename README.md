# Interview DSA Playbook 🎯

<p align="center"><img src="docs/banner.svg" width="100%" alt="Interview DSA Playbook banner"/></p>

> A pattern-first Java playbook for coding interviews: learn the pattern, see the optimized solution, know the complexity.

![Java](https://img.shields.io/badge/Java-orange?logo=openjdk)
![Focus](https://img.shields.io/badge/focus-patterns%20over%20problems-blueviolet)

## 🧩 Pattern map

```mermaid
flowchart LR
    P["Problem"] --> Q{"Which pattern?"}
    Q --> TP["Two Pointers"]
    Q --> SW["Sliding Window"]
    Q --> BS["Binary Search"]
    Q --> TR["Trees / Graphs"]
    Q --> DP["Dynamic Programming"]
    TP --> S["Solution + complexity + dry run"]
```

## ✅ Available now

| Pattern | Problems |
|---|---|
| Two Pointers | Two Sum · Remove Duplicates from Sorted Array |

Each solution lives in `src/<Pattern>/` with the problem statement, brute-force to optimal approaches, and time and space complexity in the header comment. More patterns are being added.

## 🚀 Run

```bash
javac -d out src/TwoPointers/*.java && java -cp out TwoSum
```

Related: [DSA_BLIND_75](https://github.com/Nayeemshaik29/DSA_BLIND_75) · [DSA notes](https://github.com/Nayeemshaik29/DSA)

---

<p align="center">Built by <a href="https://github.com/Nayeemshaik29"><b>Shaik Nayeem Basha</b></a> · <a href="https://nayeem-shaik.vercel.app">Portfolio</a></p>
