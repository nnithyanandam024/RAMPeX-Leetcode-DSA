# Day 8: Two Pointers & Sliding Window Patterns (Java)

> Quick reference guide covering **Two Pointer** techniques (Same Direction & Opposite Direction) and **Sliding Window** patterns (Fixed Size & Variable Size) with dry runs, Java implementations, and complexity comparisons.

## Table of Contents

1. [Two Pointers Pattern](#1-two-pointers-pattern)
   - [A. Same Direction: Remove Duplicates from Sorted Array (LeetCode 26)](#a-same-direction-remove-duplicates-from-sorted-array-leetcode-26)
   - [B. Merge Sorted Array (LeetCode 88)](#b-merge-sorted-array-leetcode-88)
   - [C. Opposite Direction: Squares of a Sorted Array (LeetCode 977)](#c-opposite-direction-squares-of-a-sorted-array-leetcode-977)
   - [D. Opposite Direction: Container With Most Water (LeetCode 11)](#d-opposite-direction-container-with-most-water-leetcode-11)
   - [E. Opposite Direction: 3Sum (LeetCode 15)](#e-opposite-direction-3sum-leetcode-15)
2. [Sliding Window Pattern](#2-sliding-window-pattern)
   - [A. Fixed-Size Sliding Window](#a-fixed-size-sliding-window)
   - [B. Variable-Size Sliding Window (e.g., Fruit Into Baskets - LeetCode 904)](#b-variable-size-sliding-window-eg-fruit-into-baskets---leetcode-904)
3. [Quick Complexity Summary](#3-quick-complexity-summary)
4. [Day 8 Solved Problems](#4-day-8-solved-problems)

---

## 1. Two Pointers Pattern

- **Definition:** An algorithmic technique that uses two index variables to track and compare elements across a linear data structure (like an array or string), typically reducing nested `O(n^2)` loops down to `O(n)`.
- **Core Variations:**
  1. **Same Direction (Slow & Fast Pointers):** Both pointers start at the beginning and move forward at different speeds or conditions.
  2. **Opposite Direction:** Pointers start at opposite ends (`left = 0`, `right = n - 1`) and move toward each other (or start at the end of valid elements and move backward).

---

### A. Same Direction: Remove Duplicates from Sorted Array (LeetCode 26)

- **Idea:** Maintain a slow pointer `i` for the position of the last unique element and a fast pointer `j` to scan the array. Whenever `arr[i] != arr[j]`, increment `i` and copy `arr[j]` into `arr[i]`.
- **Prerequisite:** The array **must be sorted**.
- **Time Complexity:** `O(n)`
- **Space Complexity:** `O(1)` (in-place)

**Dry Run:** `[0, 0, 1, 1, 1, 2, 2, 3, 3, 4]`
```text
Initial: i = 0, j = 1 -> arr[0] == arr[1] (0 == 0) -> skip
j = 2:   arr[0] != arr[2] (0 != 1) -> i becomes 1, arr[1] = 1
j = 5:   arr[1] != arr[5] (1 != 2) -> i becomes 2, arr[2] = 2
j = 7:   arr[2] != arr[7] (2 != 3) -> i becomes 3, arr[3] = 3
j = 9:   arr[3] != arr[9] (3 != 4) -> i becomes 4, arr[4] = 4
Result:  Return i + 1 = 5 unique elements
```

```java
public static int removeDuplicates(int[] arr) {
    if (arr.length == 0) return 0;

    int i = 0; // Slow pointer (tracks unique elements)
    for (int j = 1; j < arr.length; j++) { // Fast pointer
        if (arr[i] != arr[j]) {
            i++;
            arr[i] = arr[j];
        }
    }
    return i + 1;
}
```

---

### B. Merge Sorted Array (LeetCode 88)

- **File:** [../Day_07/0088-merge-sorted-array/solution.java](../Day_07/0088-merge-sorted-array/solution.java)
- **Idea:** Merge `nums2` (size `n`) into `nums1` (size `m + n`, with trailing zeros) in-place without overwriting unread elements in `nums1` by comparing from the **back** using three pointers (`i = m - 1`, `j = n - 1`, `k = m + n - 1`).
- **Prerequisite:** Both input arrays are sorted in ascending order.
- **Time Complexity:** `O(m + n)`
- **Space Complexity:** `O(1)`

**Dry Run:** `nums1 = [1, 2, 3, 0, 0, 0]` (`m = 3`), `nums2 = [2, 5, 6]` (`n = 3`)
```text
Initial: i = 2 (val 3), j = 2 (val 6), k = 5
Step 1:  3 < 6 -> nums1[5] = 6, j = 1, k = 4 -> [1, 2, 3, 0, 0, 6]
Step 2:  3 < 5 -> nums1[4] = 5, j = 0, k = 3 -> [1, 2, 3, 0, 5, 6]
Step 3:  3 > 2 -> nums1[3] = 3, i = 1, k = 2 -> [1, 2, 3, 3, 5, 6]
Step 4:  2 == 2 -> nums1[2] = 2, j = -1, k = 1 -> [1, 2, 2, 3, 5, 6]
Loop ends (j < 0) -> Final: [1, 2, 2, 3, 5, 6]
```

```java
public static void merge(int[] nums1, int m, int[] nums2, int n) {
    int i = m - 1;       // Last valid element in nums1
    int j = n - 1;       // Last element in nums2
    int k = m + n - 1;   // Last index of nums1

    while (i >= 0 && j >= 0) {
        if (nums1[i] > nums2[j]) {
            nums1[k] = nums1[i];
            i--;
        } else {
            nums1[k] = nums2[j];
            j--;
        }
        k--;
    }

    // Copy any remaining elements from nums2
    while (j >= 0) {
        nums1[k] = nums2[j];
        j--;
        k--;
    }
}
```

---

### C. Opposite Direction: Squares of a Sorted Array (LeetCode 977)

- **File:** [../Day_07/0977-squares-of-a-sorted-array/solution.java](../Day_07/0977-squares-of-a-sorted-array/solution.java)
- **Idea:** Squaring a sorted array with negative numbers creates a "valley" shape where the largest squared values are always at the two extremes (`left` or `right`). Compare `abs(arr[left])` and `abs(arr[right])` (or their squares) and fill the result array from right to left (`n - 1` down to `0`).
- **Optimization:** Avoids squaring first and sorting (`O(n log n)`), achieving `O(n)`.
- **Time Complexity:** `O(n)`
- **Space Complexity:** `O(n)` (for the result array)

**Dry Run:** `nums = [-4, -1, 0, 3, 10]`
```text
Squares: [16, 1, 0, 9, 100]
i = 4: left=0 (16) vs right=4 (100) -> res[4] = 100, right = 3
i = 3: left=0 (16) vs right=3 (9)   -> res[3] = 16,  left = 1
i = 2: left=1 (1)  vs right=3 (9)   -> res[2] = 9,   right = 2
i = 1: left=1 (1)  vs right=2 (0)   -> res[1] = 1,   left = 2
i = 0: left=2 (0)  vs right=2 (0)   -> res[0] = 0,   left = 3
Final: [0, 1, 9, 16, 100]
```

```java
public static int[] sortedSquares(int[] arr) {
    int n = arr.length;
    int[] res = new int[n];
    int left = 0;
    int right = n - 1;

    for (int i = n - 1; i >= 0; i--) {
        int leftSq = arr[left] * arr[left];
        int rightSq = arr[right] * arr[right];

        if (leftSq < rightSq) {
            res[i] = rightSq;
            right--;
        } else {
            res[i] = leftSq;
            left++;
        }
    }
    return res;
}
```

---

### D. Opposite Direction: Container With Most Water (LeetCode 11)

- **File:** [0011-container-with-most-water/solution.java](0011-container-with-most-water/solution.java)
- **Idea:** Start with the widest possible container (`i = 0`, `j = n - 1`). At each step, calculate the area (`min(height[i], height[j]) * (j - i)`) and move the pointer pointing to the **shorter** line inward, because moving the taller line can never increase the height-limited area while width decreases.
- **Time Complexity:** `O(n)`
- **Space Complexity:** `O(1)`

**Dry Run:** `height = [1, 8, 6, 2, 5, 4, 8, 3, 7]`
```text
i = 0 (1), j = 8 (7): area = min(1, 7) * (8 - 0) = 1 * 8 = 8  -> move i++
i = 1 (8), j = 8 (7): area = min(8, 7) * (8 - 1) = 7 * 7 = 49 -> move j-- (Max = 49)
...
Final Output: 49
```

```java
public static int maxArea(int[] arr) {
    int i = 0;
    int j = arr.length - 1;
    int maxArea = 0;

    while (i < j) {
        int length = Math.min(arr[i], arr[j]);
        int breadth = j - i;
        int area = length * breadth;

        maxArea = Math.max(area, maxArea);

        if (arr[i] < arr[j]) {
            i++;
        } else {
            j--;
        }
    }
    return maxArea;
}
```

---

### E. Opposite Direction: 3Sum (LeetCode 15)

- **File:** [0015-3sum/solution.java](0015-3sum/solution.java)
- **Idea:** Sort the array first. Fix one element `arr[i]` (`i` from `0` to `n - 3`), then reduce the problem to **Two Sum** on the remaining subarray using opposite pointers `l = i + 1` and `r = n - 1` to find triplets where `arr[i] + arr[l] + arr[r] == 0`. Use a `Set` (or skip duplicates) to ensure unique triplets.
- **Time Complexity:** `O(n^2)` (`O(n log n)` sorting + `O(n^2)` nested traversal)
- **Space Complexity:** `O(n)` (for storing unique triplets in a `Set`)

**Dry Run:** `nums = [-1, 0, 1, 2, -1, -4]`
```text
Sorted: [-4, -1, -1, 0, 1, 2]
i = 0 (-4): l = 1 (-1), r = 5 (2) -> sum = -3 < 0 -> l++ ... no triplet
i = 1 (-1): l = 2 (-1), r = 5 (2) -> sum = 0 -> Add [-1, -1, 2], l++, r--
            l = 3 (0),  r = 4 (1) -> sum = 0 -> Add [-1, 0, 1], l++, r--
Final Result: [[-1, -1, 2], [-1, 0, 1]]
```

```java
import java.util.*;

public static List<List<Integer>> threeSum(int[] arr) {
    int n = arr.length;
    Set<List<Integer>> result = new HashSet<>();
    Arrays.sort(arr);

    for (int i = 0; i < n - 2; i++) {
        int l = i + 1;
        int r = n - 1;

        while (l < r) {
            int sum = arr[i] + arr[l] + arr[r];

            if (sum == 0) {
                result.add(new ArrayList<>(Arrays.asList(arr[i], arr[l], arr[r])));
                l++;
                r--;
            } else if (sum < 0) {
                l++;
            } else {
                r--;
            }
        }
    }
    return new ArrayList<>(result);
}
```

---

## 2. Sliding Window Pattern

- **Definition:** An algorithmic pattern used to find or calculate a property across a **contiguous** subarray or substring in a linear data structure (`Array` or `String`).
- **Why Sliding Window?** Instead of recomputing overlapping subarrays from scratch (`O(n^2)`), maintain a window boundary `[l, r]`, add the incoming element on the right, and remove the outgoing element on the left (`O(n)`).

### A. Fixed-Size Sliding Window

- **Idea:** The window size `k` remains constant throughout traversal:
  1. **Generate** the initial window of size `k` (indices `0` to `k - 1`).
  2. **Slide** the window one step at a time (`r` from `k` to `n - 1`): add `arr[r]` and subtract `arr[r - k]`.
- **Time Complexity:** `O(n)`
- **Space Complexity:** `O(1)`

**Dry Run:** `arr = [1, 3, 7, 2, 5]`, `k = 3` (Find max subarray sum of size `k`)
```text
Window 0 [1, 3, 7]: S1 = 11
Window 1 [3, 7, 2]: S2 = 11 - 1 + 2 = 12   (Max)
Window 2 [7, 2, 5]: S3 = 12 - 3 + 5 = 14   (New Max = 14)
```

```java
public static int maxSubarraySumFixed(int[] arr, int k) {
    int windowSum = 0;

    // 1. Generate initial window of size k
    for (int i = 0; i < k; i++) {
        windowSum += arr[i];
    }

    int maxSum = windowSum;

    // 2. Slide the window
    for (int r = k; r < arr.length; r++) {
        windowSum += arr[r] - arr[r - k];
        maxSum = Math.max(maxSum, windowSum);
    }
    return maxSum;
}
```

---

### B. Variable-Size Sliding Window (e.g., Fruit Into Baskets - LeetCode 904)

- **Idea:** The window size dynamically grows and shrinks based on a problem condition (e.g., at most `2` distinct fruit types in contiguous baskets):
  1. **Extend (`r++`):** Keep expanding the right pointer as long as the condition is satisfied (or to explore the next element).
  2. **Shrink (`l++`):** Whenever the condition is **violated** (e.g., `map.size() > 2`), shrink the window from the left until the condition is satisfied again.
  3. **Update Answer:** Track the maximum valid window length (`r - l + 1`).
- **Time Complexity:** `O(n)`
- **Space Complexity:** `O(1)` (since at most 3 keys are ever held in the map at once)

```java
import java.util.*;

public static int totalFruit(int[] fruits) {
    Map<Integer, Integer> basket = new HashMap<>();
    int l = 0;
    int maxFruits = 0;

    for (int r = 0; r < fruits.length; r++) {
        // Extend window
        basket.put(fruits[r], basket.getOrDefault(fruits[r], 0) + 1);

        // Shrink window until condition (at most 2 fruit types) is satisfied
        while (basket.size() > 2) {
            int leftFruit = fruits[l];
            basket.put(leftFruit, basket.get(leftFruit) - 1);
            if (basket.get(leftFruit) == 0) {
                basket.remove(leftFruit);
            }
            l++;
        }

        maxFruits = Math.max(maxFruits, r - l + 1);
    }
    return maxFruits;
}
```

---

## 3. Quick Complexity Summary

| Problem / Pattern | Approach | Time Complexity | Space Complexity | Prerequisite | Solution Link |
| :--- | :--- | :--- | :--- | :--- | :--- |
| Remove Duplicates (LC 26) | Two Pointers (Same Dir) | `O(n)` | `O(1)` | Sorted Array | — *(in notes above)* |
| Merge Sorted Array (LC 88) | Two Pointers (Reverse) | `O(m + n)` | `O(1)` | Both Arrays Sorted | [Day 7 Solution](../Day_07/0088-merge-sorted-array/solution.java) |
| Squares of Sorted Array (LC 977) | Two Pointers (Opposite) | `O(n)` | `O(n)` | Sorted Array | [Day 7 Solution](../Day_07/0977-squares-of-a-sorted-array/solution.java) |
| Container With Most Water (LC 11) | Two Pointers (Opposite) | `O(n)` | `O(1)` | None | [0011-container-with-most-water](0011-container-with-most-water/solution.java) |
| 3Sum (LC 15) | Sort + Two Pointers | `O(n^2)` | `O(n)` | Array Sorted in-algo | [0015-3sum](0015-3sum/solution.java) |
| Max Subarray Sum of Size `k` | Fixed Sliding Window | `O(n)` | `O(1)` | Contiguous Subarray | — *(in notes above)* |
| Fruit Into Baskets (LC 904) | Variable Sliding Window | `O(n)` | `O(1)` | Contiguous Subarray | — *(in notes above)* |

---

## 4. Day 8 Solved Problems

| # | Problem | Solution | Screenshot |
| :-: | :--- | :--- | :--- |
| 11 | Container With Most Water | [solution.java](0011-container-with-most-water/solution.java) | [0011-container-with-most-water.png](0011-container-with-most-water/0011-container-with-most-water.png) |
| 15 | 3Sum | [solution.java](0015-3sum/solution.java) | [0015-3sum.png](0015-3sum/0015-3sum.png) |
| 27 | Remove Element | [solution.java](0027-remove-element/solution.java) | [0027-remove-element.png](0027-remove-element/0027-remove-element.png) |
| 75 | Sort Colors | [solution.java](0075-sort-colors/solution.java) | [0075-sort-colors.png](0075-sort-colors/0075-sort-colors.png) |
