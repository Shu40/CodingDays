# 🔍 LeetCode 2573 - Find the String with LCP

## 🚀 Problem Summary

We are given an `n x n` LCP matrix where:

* `lcp[i][j]` = longest common prefix of suffixes starting at `i` and `j`.

We must construct the **lexicographically smallest string** that satisfies this matrix.

---

## 🧠 Key Observations

1. **Diagonal Constraint**

   ```
   lcp[i][i] = n - i
   ```

   If violated → No valid string exists.

2. **Character Matching**
   If:

   ```
   lcp[i][j] > 0
   ```

   Then:

   ```
   word[i] == word[j]
   ```

3. **Recursive Relation**

   ```
   lcp[i][j] = lcp[i+1][j+1] + 1
   ```

---

## ⚡ Approach

### Step 1: Initialize Result

* Create a character array filled with placeholders.

### Step 2: Greedy Assignment

* Assign smallest possible characters (`a → z`)
* Ensure all positions with `lcp[i][j] > 0` share same character.

### Step 3: Validate

* Recompute LCP matrix using DP
* Compare with given matrix

---

## 🧮 Complexity

* Time: **O(n²)**
* Space: **O(n²)**

---

## ✅ Example

Input:

```
[[4,0,2,0],
 [0,3,0,1],
 [2,0,2,0],
 [0,1,0,1]]
```

Output:

```
"abab"
```

---

## 💡 Key Insight

> Construct first, validate later — ensures correctness with optimal lexicographic order.

---

## 🏁 Conclusion

This problem combines:

* Greedy
* String construction
* Dynamic Programming validation

A perfect example of **constraint-based string building**.

---

🔥 Follow for more daily LeetCode breakdowns!
