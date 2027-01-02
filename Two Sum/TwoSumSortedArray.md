# Two Sum – Two Pointer Approach
https://www.geeksforgeeks.org/problems/two-sum-in-sorted-array/1
### 1. Algorithm / Approach

1. The input array is already sorted in ascending order.
2. Initialize two pointers:
   - `left = 0` – Points to the first element.
   - `right = arr.length - 1` – Points to the last element.
3. Calculate the sum of elements at both pointers.
4. If the sum equals the target, return the pair.
5. If the sum is smaller than the target, increment `left` to increase the sum.
6. If the sum is greater than the target, decrement `right` to decrease the sum.
7. Repeat until the pointers meet.
8. If no pair is found, return an empty array.

### 2. Example

**Input (already sorted):**
```java
arr = [2, 4, 9, 10, 15]
target = 12
```

**Output:**
```java
[2, 10]
```

### 3. Traversal / Dry Run

Initially:
- `left = 0`
- `right = 4`

| Iteration | Left Element | Right Element | Sum | Condition | Action |
|---|---:|---:|---:|---|---|
| 1 | 2 | 15 | 17 | 17 > 12 | `right--` |
| 2 | 2 | 10 | 12 | 12 == 12 | Return pair |

**Step-by-step explanation:**

**Iteration 1:**
- `arr[left] = 2`
- `arr[right] = 15`
- `sum = 2 + 15 = 17`
- Sum is greater than target.
- Decrement `right`.

**Iteration 2:**
- `arr[left] = 2`
- `arr[right] = 10`
- `sum = 2 + 10 = 12`
- Sum equals target.
- Return `[2, 10]`.

### 4. Key Logic

```java
if (sum == target)
```
Target found. Return the pair.

```java
else if (sum < target)
```
Sum is smaller than target. Move `left` forward to get a bigger value.

```java
else
```
Sum is greater than target. Move `right` backward to get a smaller value.

### 5. Complexity Analysis

- **Time Complexity:** `O(n)` – The two-pointer traversal visits at most `n` elements.
- **Auxiliary Space:** `O(1)` – No additional space is used.

### 6. Real-World Use Cases

1. **Shopping:** Find two product prices that add up to a given budget.
2. **Inventory:** Find two item weights that meet a required shipping weight.
3. **Resource Allocation:** Find two resource capacities that meet a target requirement.

### 7. Important Observations

- The input must already be sorted for the two-pointer movement logic.
- Moving `left` increases the sum because the array is sorted.
- Moving `right` decreases the sum because the array is sorted.
- Both pointers must point to different array positions.

**Important:** This approach returns the pair of values, not their indices. If the problem requires original indices, use the HashMap approach or return the two pointer indices.

### 8. Comparison: HashSet vs Two Pointers

| Approach | Time Complexity | Space Complexity |
|---|---|---|
| HashSet | O(n) average | O(n) |
| Two Pointers (sorted input) | O(n) | O(1) auxiliary |

**Remember:** HashSet works without sorted input but uses extra space; the two-pointer approach takes linear time and constant extra space when the input is already sorted.