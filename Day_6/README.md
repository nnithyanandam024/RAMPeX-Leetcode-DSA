# Day 6: Searching & Sorting Algorithms (Java)

> Quick reference guide covering Linear Search, Binary Search, and foundational Sorting algorithms (Selection, Bubble, Insertion) with dry runs and complexity comparisons.

## Table of Contents
1. [Searching Algorithms](#1-searching-algorithms)
   - [A. Linear Search](#a-linear-search)
   - [B. Binary Search](#b-binary-search)
2. [Sorting Algorithms](#2-sorting-algorithms-ascending--descending)
   - [A. Selection Sort](#a-selection-sort)
   - [B. Bubble Sort](#b-bubble-sort)
   - [C. Insertion Sort](#c-insertion-sort)
3. [Quick Complexity Summary](#3-quick-complexity-summary)

---

## 1. Searching Algorithms

- **Definition:** Algorithms used to find the position of a target element within a given search space (such as an array).

### A. Linear Search

- **File:** [searching/LinearSearch.java](searching/LinearSearch.java)
- **Idea:** Traverse the entire array from start to end, checking each element against the target.
- **Prerequisite:** Works on both sorted and unsorted arrays.
- **Time Complexity:** `O(n)` worst/average (e.g., 10K items = up to 10K checks), `O(1)` best
- **Space Complexity:** `O(1)`

```java
public static int linearSearch(int[] arr, int target) {
    for (int i = 0; i < arr.length; i++) {
        if (arr[i] == target) {
            return i;
        }
    }
    return -1;
}
```

### B. Binary Search

- **File:** [searching/BinarySearch.java](searching/BinarySearch.java)
- **Idea:** Divide the search space in half at each step by checking the middle element and eliminating the half where the target cannot exist.
- **Prerequisite:** The array/search space **must be sorted**.
- **Loop Conditions:**
  - `low < high`  -> More than one element in search space
  - `low == high` -> Exactly one element left
  - `low > high`  -> Search space exhausted (element not found)
- **Overflow-Safe Mid Formula:**
  `mid = low + (high - low) / 2` *(preferred over `(low + high) / 2`)*
- **Why O(log2 N)?**
  - Step 0: `N / 2^0` elements
  - Step 1: `N / 2^1` elements
  - Step 2: `N / 2^2` elements
  - ...
  - Step k: `N / 2^k = 1`  =>  `2^k = N`  =>  `k = log2(N)`
- **Time Complexity:** `O(log n)` worst/average, `O(1)` best
- **Space Complexity:** `O(1)`

```java
public static int binarySearch(int[] arr, int target) {
    int low = 0;
    int high = arr.length - 1;

    while (low <= high) {
        int mid = low + (high - low) / 2;

        if (arr[mid] == target) {
            return mid;
        } else if (arr[mid] < target) {
            low = mid + 1;
        } else {
            high = mid - 1;
        }
    }
    return -1;
}
```

---

## 2. Sorting Algorithms (Ascending / Descending)

**Common Sorting Algorithms:**
1. Selection Sort
2. Bubble Sort
3. Insertion Sort
4. Merge Sort
5. Quick Sort

### A. Selection Sort

- **File:** [sorting/SelectionSort.java](sorting/SelectionSort.java)
- **Idea:** Divide the array into a sorted left part and an unsorted right part. Repeatedly find the minimum element from the unsorted part and swap it into its correct position at index `i`.
- **Time Complexity:** `O(n^2)`
- **Space Complexity:** `O(1)`

**Dry Run:** `[90, 50, 20, 100, 30]`
```text
Pass 1: [20, 50, 90, 100, 30]   (swapped 90 and 20)
Pass 2: [20, 30, 90, 100, 50]   (swapped 50 and 30)
Pass 3: [20, 30, 50, 100, 90]   (swapped 90 and 50)
Pass 4: [20, 30, 50, 90, 100]   (swapped 100 and 90)
```

```java
public static void selectionSort(int[] arr) {
    int n = arr.length;

    for (int i = 0; i <= n - 2; i++) {
        int mini = i;
        for (int j = i + 1; j <= n - 1; j++) {
            if (arr[j] < arr[mini]) {
                mini = j;
            }
        }
        int temp = arr[i];
        arr[i] = arr[mini];
        arr[mini] = temp;
    }
}
```

### B. Bubble Sort

- **File:** [sorting/BubbleSort.java](sorting/BubbleSort.java)
- **Idea:** Push the largest unsorted element to the end in each pass by repeatedly comparing and swapping adjacent elements if out of order.
- **Time Complexity:** `O(n^2)` worst/average, `O(n)` best (if already sorted with early exit)
- **Space Complexity:** `O(1)`

**Dry Run:** `[8, 40, 30, 60, 15, 7]`
```text
Pass 1: [8, 30, 40, 15, 7, 60]   (60 bubbles to end)
Pass 2: [8, 30, 15, 7, 40, 60]   (40 bubbles to position)
Pass 3: [8, 15, 7, 30, 40, 60]   (30 bubbles to position)
Pass 4: [8, 7, 15, 30, 40, 60]   (15 bubbles to position)
Pass 5: [7, 8, 15, 30, 40, 60]   (Sorted)
```

```java
public static void bubbleSort(int[] arr) {
    int n = arr.length;

    for (int i = 0; i < n - 1; i++) {
        for (int j = 0; j < n - i - 1; j++) {
            if (arr[j] > arr[j + 1]) {
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
            }
        }
    }
}
```

### C. Insertion Sort

- **File:** [sorting/InsertionSort.java](sorting/InsertionSort.java)
- **Idea:** Pick each element (`curr = arr[i]`) and shift larger elements in the sorted left portion one position to the right until `curr` is placed in its exact sorted order.
- **Time Complexity:** `O(n^2)` worst/average, `O(n)` best (if already sorted)
- **Space Complexity:** `O(1)`

**Dry Run:** `[80, 40, 30, 60, 15, 7]`
```text
i = 1 (40): [40, 80, 30, 60, 15, 7]
i = 2 (30): [30, 40, 80, 60, 15, 7]
i = 3 (60): [30, 40, 60, 80, 15, 7]
i = 4 (15): [15, 30, 40, 60, 80, 7]
i = 5 (7) : [7, 15, 30, 40, 60, 80]
```

```java
public static void insertionSort(int[] arr) {
    int n = arr.length;

    for (int i = 1; i < n; i++) {
        int curr = arr[i];
        int j = i - 1;

        while (j >= 0 && curr < arr[j]) {
            arr[j + 1] = arr[j];
            j--;
        }
        arr[j + 1] = curr;
    }
}
```

---

## 3. Quick Complexity Summary

| Algorithm | Time (Best) | Time (Worst) | Space | Prerequisite | Java File |
| :--- | :--- | :--- | :--- | :--- | :--- |
| Linear Search | `O(1)` | `O(n)` | `O(1)` | None | [LinearSearch.java](searching/LinearSearch.java) |
| Binary Search | `O(1)` | `O(log n)` | `O(1)` | Sorted Array | [BinarySearch.java](searching/BinarySearch.java) |
| Selection Sort | `O(n^2)` | `O(n^2)` | `O(1)` | None | [SelectionSort.java](sorting/SelectionSort.java) |
| Bubble Sort | `O(n)` | `O(n^2)` | `O(1)` | None | [BubbleSort.java](sorting/BubbleSort.java) |
| Insertion Sort | `O(n)` | `O(n^2)` | `O(1)` | None | [InsertionSort.java](sorting/InsertionSort.java) |
