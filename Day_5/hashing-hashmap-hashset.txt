# Day 5: Hashing, HashMap & HashSet (Java)

> Quick reference guide covering hashing fundamentals, `HashMap` and `HashSet` APIs, frequency counting patterns, and practice problems.

## Table of Contents
1. [What Is Hashing?](#1-what-is-hashing)
2. [HashMap Basics](#2-hashmap-basics)
3. [HashSet Basics](#3-hashset-basics)
4. [Frequency Counting Template](#4-frequency-counting-template)
5. [Practice Problems & Solutions](#5-practice-problems--solutions)

---

## 1. What Is Hashing?

- **Definition:** Hashing is a technique used to store and retrieve data efficiently in **O(1) average time** using a key.
- **Java Implementations:** Commonly implemented using `HashMap` (key-value pairs) and `HashSet` (unique elements).

---

## 2. HashMap Basics

- Stores data as **Key-Value pairs** (keys must be unique; values can be duplicated).
- Allows **one `null` key** and **multiple `null` values**.

### Common Methods

| Method | Description | Example |
| :--- | :--- | :--- |
| `put(k, v)` | Insert or update key-value pair | `map.put(1, "A")` |
| `get(k)` | Retrieve value for key (or `null`) | `map.get(1)` |
| `getOrDefault(k, def)` | Retrieve value or fallback default | `map.getOrDefault(ch, 0)` |
| `containsKey(k)` | Check if key exists | `map.containsKey(2)` |
| `containsValue(v)` | Check if value exists | `map.containsValue("AB")` |
| `keySet()` | Set view of all keys | `for (Integer k : map.keySet())` |
| `values()` | Collection view of all values | `for (String v : map.values())` |
| `entrySet()` | Set view of all key-value entries | `for (Map.Entry<K, V> e : map.entrySet())` |

### Syntax & Traversal

```java
HashMap<Integer, String> map = new HashMap<>();
map.put(1, "A");
map.put(2, "AB");
map.put(4, "ABCD");

System.out.println(map);                      // {1=A, 2=AB, 4=ABCD}
System.out.println(map.get(1));               // "A"
System.out.println(map.containsKey(2));       // true
System.out.println(map.containsValue("AB"));  // true

// 1. Traverse keys only -> keySet()
for (Integer key : map.keySet()) {
    System.out.println(key);
}

// 2. Traverse values only -> values()
for (String val : map.values()) {
    System.out.println(val);
}

// 3. Traverse both key & value -> entrySet()
for (Map.Entry<Integer, String> entry : map.entrySet()) {
    System.out.println(entry.getKey() + " -> " + entry.getValue());
}
```

---

## 3. HashSet Basics

- Stores **only unique elements** (no key-value pairs, no duplicates).
- Allows at most **one `null` value**.

### Syntax & Common Methods

```java
HashSet<Integer> set = new HashSet<>();
set.add(10);
set.add(20);
set.add(30);
set.add(null);

System.out.println(set);               // [null, 20, 10, 30]
System.out.println(set.contains(20));  // true
```

---

## 4. Frequency Counting Template

> **Why `HashMap` over `int[26]` or `int[256]`?**
> Fixed arrays only work for bounded character ranges (e.g., `'a'-'z'` or ASCII). `HashMap<Character, Integer>` handles **all Unicode characters**.

```java
String str = "hello";
HashMap<Character, Integer> map = new HashMap<>();

// Standard index loop
for (int i = 0; i < str.length(); i++) {
    char ch = str.charAt(i);
    map.put(ch, map.getOrDefault(ch, 0) + 1);
}
System.out.println(map); // {h=1, e=1, l=2, o=1}

// Enhanced for-each loop using char[]
for (char ch : str.toCharArray()) {
    map.put(ch, map.getOrDefault(ch, 0) + 1);
}
```

---

## 5. Practice Problems & Solutions

### Problem Summary

| # | Problem | Structure Used | Optimal Time | Optimal Space |
| :-: | :--- | :--- | :--- | :--- |
| 1 | Two Sum (LeetCode 1) | `HashMap` | O(n) | O(n) |
| 2 | First Unique Character in a String (LeetCode 387) | `HashMap` | O(n) | O(n) |
| 3 | Contains Duplicate (LeetCode 217) | `HashSet` | O(n) | O(n) |
| 4 | Majority Element (LeetCode 169) | `HashMap` | O(n) | O(n) |
| 5 | Isomorphic Strings (LeetCode 205) | Two `HashMap`s | O(n) | O(n) |

---

### Problem 1: Two Sum (LeetCode 1)

- **Example:** `nums = [2, 7, 11, 15], target = 9` -> `[0, 1]`
- **Core Idea:** `a + b = target`  =>  `result = target - nums[i]`

**Approach 1: Brute Force** — O(n^2) Time, O(1) Space
```java
for (int i = 0; i < n; i++) {
    for (int j = i + 1; j < n; j++) {
        if (nums[i] + nums[j] == target) {
            return new int[]{i, j};
        }
    }
}
```

**Approach 2: Optimal HashMap** — O(n) Time, O(n) Space
```java
HashMap<Integer, Integer> map = new HashMap<>();
for (int i = 0; i < nums.length; i++) {
    int result = target - nums[i];
    if (map.containsKey(result)) {
        return new int[]{map.get(result), i};
    }
    map.put(nums[i], i);
}
return new int[]{};
```

---

### Problem 2: First Unique Character in a String (LeetCode 387)

```java
HashMap<Character, Integer> map = new HashMap<>();
for (int i = 0; i < str.length(); i++) {
    char ch = str.charAt(i);
    map.put(ch, map.getOrDefault(ch, 0) + 1);
}
for (int i = 0; i < str.length(); i++) {
    char ch = str.charAt(i);
    if (map.get(ch) == 1) {
        return i; // or return true if checking existence
    }
}
return -1;
```

---

### Problem 3: Contains Duplicate (LeetCode 217)

- **Example:** `nums = [1, 2, 3, 1]` -> `true`
- **Tip:** Use `HashSet` when you only need to check whether an element appeared before (no frequency count needed).

```java
HashSet<Integer> set = new HashSet<>();
for (int num : nums) {
    if (set.contains(num)) {
        return true;
    }
    set.add(num);
}
return false;
```

---

### Problem 4: Majority Element (LeetCode 169)

- **Goal:** Find the element appearing more than `n / 2` times.
- **Example:** `nums = [3, 2, 3]` -> `3`

**Approach 1: Brute Force** — O(n^2) Time, O(1) Space
```java
for (int i = 0; i < n; i++) {
    int count = 0;
    for (int j = 0; j < n; j++) {
        if (nums[i] == nums[j]) {
            count++;
        }
    }
    if (count > n / 2) {
        return nums[i];
    }
}
```

**Approach 2: HashMap** — O(n) Time, O(n) Space
```java
HashMap<Integer, Integer> map = new HashMap<>();
for (int i = 0; i < nums.length; i++) {
    map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
}
for (int key : map.keySet()) {
    if (map.get(key) > nums.length / 2) {
        return key;
    }
}
return -1;
```

---

### Problem 5: Isomorphic Strings (LeetCode 205)

- **Rules:**
  1. Preserve character order.
  2. Enforce a one-to-one mapping (no two characters map to the same character).
- **Examples:**
  - `s1 = "egg"`, `s2 = "add"` -> `true` (`e -> a`, `g -> d`)
  - `s1 = "foo"`, `s2 = "bar"` -> `false` (`o` cannot map to both `a` and `r`)
  - `s1 = "paper"`, `s2 = "title"` -> `true`

```java
HashMap<Character, Character> map1 = new HashMap<>();
HashMap<Character, Character> map2 = new HashMap<>();

for (int i = 0; i < s1.length(); i++) {
    char c1 = s1.charAt(i);
    char c2 = s2.charAt(i);

    if (map1.containsKey(c1) && map1.get(c1) != c2) return false;
    if (map2.containsKey(c2) && map2.get(c2) != c1) return false;

    map1.put(c1, c2);
    map2.put(c2, c1);
}
return true;
```
