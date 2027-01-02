# Find All Pairs With Given Sum – HashMap

## 1. Problem

Given an array `arr[]` and a target value, find all pairs of indices `(i, j)` such that:

- `i < j`
- `arr[i] + arr[j] == target`

Return all pairs in lexicographical order.

## 2. Example

**Input:**
```java
arr = [10, 20, 30, 20, 10, 30]
target = 50
```

**Output:**
```text
[[1,2], [1,5], [2,3], [3,5]]
```

## 3. Expected Approach – Using Hashing

Use a HashMap to store each number and all the indices where it appeared previously.

```java
HashMap<Integer, List<Integer>> map = new HashMap<>();
```

- **Key:** Array element.
- **Value:** List of indices where that element appeared.

Traverse the array from left to right. For each `arr[i]`, calculate its complement:

```java
complement = target - arr[i];
```

If the complement exists in the map, pair `i` with each previously stored index for that complement. Then store `i` under `arr[i]`. Checking before inserting ensures each pair has distinct indices and is generated once.

The map lookup and pair generation take `O(n + k)` average time, where `k` is the number of matching pairs. If lexicographical order is required, sorting the result adds `O(k log k)` time. When few pairs match, this avoids checking every possible pair; when many pairs match, generating the required output itself takes `O(k)` time.

### Algorithm Steps

1. Create a result list to store valid pairs.
2. Create a HashMap to store elements and their previous indices.
3. Traverse the array from left to right.
4. Calculate the complement: `target - arr[i]`.
5. Check whether the complement exists in the HashMap.
6. If it exists, iterate through all its stored indices and add pairs `[index, i]` to the result.
7. Insert the current element and its index into the HashMap.
8. Sort the result lexicographically.
9. Return the result.


## 4. Understanding the Traversal

Input:

```java
arr = [10, 20, 30, 20, 10, 30]
target = 50
```

Initially:

```text
map = {}
result = []
```

At every iteration, perform three operations:

1. Calculate the complement.
2. Search for the complement in the HashMap and generate pairs.
3. Store the current element and its index.

### Iteration 1: i = 0

Current element = `10`

```text
complement = 50 - 10 = 40
```

- Check whether `40` exists in the map.
- Map is empty, so no pair is found.
- Store `10` at index `0`.

Map:
```text
10 → [0]
```

Result:
```text
[]
```

### Iteration 2: i = 1

Current element = `20`

```text
complement = 50 - 20 = 30
```

- Check whether `30` exists in the map.
- No match is found.
- Store `20` at index `1`.

Map:
```text
10 → [0]
20 → [1]
```

Result:
```text
[]
```

### Iteration 3: i = 2

Current element = `30`

```text
complement = 50 - 30 = 20
```

- Check whether `20` exists in the map.
- Yes, it exists at index `1`.
- Create the pair `[1,2]`.
- Store `30` at index `2`.

Map:
```text
10 → [0]
20 → [1]
30 → [2]
```

Result:
```text
[[1,2]]
```

### Iteration 4: i = 3

Current element = `20`

```text
complement = 50 - 20 = 30
```

- Check whether `30` exists in the map.
- Yes, it exists at index `2`.
- Create the pair `[2,3]`.
- Store the current index `3` under key `20`.

Since `20` already exists, append the new index instead of replacing the previous one.

Map:
```text
10 → [0]
20 → [1,3]
30 → [2]
```

Result:
```text
[[1,2], [2,3]]
```

### Iteration 5: i = 4

Current element = `10`

```text
complement = 50 - 10 = 40
```

- Check whether `40` exists in the map.
- No match is found.
- Store index `4` under key `10`.

Map:
```text
10 → [0,4]
20 → [1,3]
30 → [2]
```

Result:
```text
[[1,2], [2,3]]
```

### Iteration 6: i = 5

Current element = `30`

```text
complement = 50 - 30 = 20
```

- Check whether `20` exists in the map.
- Yes, it exists at two previous indices: `[1,3]`.

Now execute:

```java
for (int index : map.get(20)) {
    result.add(Arrays.asList(index, 5));
}
```

First iteration:
```text
index = 1
current index = 5
Pair = [1,5]
```

Second iteration:
```text
index = 3
current index = 5
Pair = [3,5]
```

Both pairs are valid:

```text
arr[1] + arr[5] = 20 + 30 = 50
arr[3] + arr[5] = 20 + 30 = 50
```

Now store the current element at index `5`.

Final map:
```text
10 → [0,4]
20 → [1,3]
30 → [2,5]
```

Result before sorting:
```text
[[1,2], [2,3], [1,5], [3,5]]
```

## 5. Traversal Summary

| Index | Element | Complement | Previous matching indices | New pairs |
|---:|---:|---:|---|---|
| 0 | 10 | 40 | None | None |
| 1 | 20 | 30 | None | None |
| 2 | 30 | 20 | [1] | [1,2] |
| 3 | 20 | 30 | [2] | [2,3] |
| 4 | 10 | 40 | None | None |
| 5 | 30 | 20 | [1,3] | [1,5], [3,5] |

## 6. Important Code Statements

### A. Calculate the complement

```java
int complement = target - arr[i];
```

Find the number needed to form the target sum with the current element.

### B. Check whether the complement exists

```java
if (map.containsKey(complement))
```

If it exists, previously visited elements can form valid pairs with the current element.

### C. Generate all matching pairs

```java
for (int index : map.get(complement)) {
    result.add(Arrays.asList(index, i));
}
```

A complement may have multiple previous occurrences. This loop generates a pair for every occurrence.

### D. Insert the current element

```java
map.putIfAbsent(arr[i], new ArrayList<>());
map.get(arr[i]).add(i);
```

- `putIfAbsent()` creates a new list only if the element is not already present.
- `get().add()` appends the current index to the existing list.

This ensures duplicate elements and all their indices are preserved.

## 7. Why Check Before Inserting?

We check the complement before inserting the current element.

This ensures that we only pair the current element with previously visited elements.

Therefore:

```text
index < i
```

It also prevents an element from pairing with itself.

## 8. Why Sort the Result?

The HashMap traversal does not guarantee lexicographical order.

Before sorting:

```text
[[1,2], [2,3], [1,5], [3,5]]
```

Expected order:

```text
[[1,2], [1,5], [2,3], [3,5]]
```

Sorting logic:

```java
result.sort((a, b) -> {
    if (!a.get(0).equals(b.get(0))) {
        return a.get(0) - b.get(0);
    }
    return a.get(1) - b.get(1);
});
```

First, compare the first indices. If they are equal, compare the second indices.

## 9. Complexity Analysis

Let:
- `n` = number of elements.
- `k` = number of valid pairs.

| Operation | Complexity |
|---|---|
| Array traversal | O(n) average |
| HashMap lookup | O(1) average per lookup |
| Generating pairs | O(k) |
| Sorting pairs | O(k log k) |
| HashMap auxiliary space | O(n) |
| Result space | O(k) |

**Overall Time Complexity:**

```text
O(n + k log k)
```

**Overall Space Complexity (including the result):**

```text
O(n + k)
```

Since `k` can be `O(n^2)`, returning all pairs can require `O(n^2)` output space. With the lexicographical sort used here, the worst-case running time is `O(n^2 log n)`; without sorting, pair generation takes `O(n + k)` average time, which is `O(n^2)` in the worst case.

## 11. Key Takeaways

- Use a HashMap to find complements efficiently.
- Store a list of indices to handle duplicate elements.
- Check the complement before inserting the current element to ensure `index < i`.
- Generate pairs with every previous occurrence of the complement.
- Sort the result when lexicographical ordering is required.

**Remember the traversal pattern:**

```text
1. Calculate complement.
2. Search complement in HashMap.
3. Generate all matching pairs.
4. Store current element and index.
```

**Main idea:** At every index, search for previously visited elements that can form the target sum with the current element. Then store the current element so future iterations can use it.
