# 217. Contains Duplicate

**Difficulty:** Easy

## Problem Description

Given an integer array `nums`, return `true` if any value appears **at least twice** in the array, and return `false` if every element is distinct.

## Examples

**Example 1:**
```
Input: nums = [1,2,3,1]
Output: true
```

**Example 2:**
```
Input: nums = [1,2,3,4]
Output: false
```

**Example 3:**
```
Input: nums = [1,1,1,3,3,4,3,2,4,2]
Output: true
```

## Constraints

- `1 <= nums.length <= 10^5`
- `-10^9 <= nums[i] <= 10^9`

## Solution Approach

This is a **classic duplicate detection problem**. The key insight: **Use a HashSet to track seen elements with O(1) lookup!**

### HashSet Solution (Provided)

**The Approach:**
- Use HashSet to remember elements we've seen
- For each element:
  - If already in set → duplicate found, return true
  - Otherwise → add to set and continue
- If loop completes → no duplicates, return false

**Why HashSet?**
- O(1) average time for `contains()` and `add()`
- Automatically handles uniqueness
- Perfect for "have I seen this before?" questions

**Visual Example:**

```
Input: [1,2,3,1]

Step 1: num=1
  seen = {}
  1 not in seen
  Add 1
  seen = {1}

Step 2: num=2
  seen = {1}
  2 not in seen
  Add 2
  seen = {1, 2}

Step 3: num=3
  seen = {1, 2}
  3 not in seen
  Add 3
  seen = {1, 2, 3}

Step 4: num=1
  seen = {1, 2, 3}
  1 already in seen! ← Duplicate found
  Return true ✓
```

### Algorithm Steps

```java
1. Create empty HashSet
2. For each element in array:
   a. Check if element is in set
   b. If yes: return true (duplicate found)
   c. If no: add element to set
3. If loop completes: return false (no duplicates)
```

### Why Early Exit?

**Important optimization:** Return immediately when duplicate found!

```
Example: [1,2,3,1,5,6,7,8,9]

Process:
  1 → add to set
  2 → add to set
  3 → add to set
  1 → already in set, return true

Never checks 5,6,7,8,9!
Saves time and memory ✓
```

## Complexity Analysis

### HashSet Solution (Provided):

- **Time Complexity:** O(n) average
  - Loop through array once: O(n)
  - Each `contains()`: O(1) average
  - Each `add()`: O(1) average
  - Total: O(n) average
  - Worst case (hash collisions): O(n²) but very rare

- **Space Complexity:** O(n)
  - HashSet stores up to n elements
  - Best case (early duplicate): O(1)
  - Worst case (all distinct): O(n)

## Alternative Approaches

**1. Sorting Approach:**
```java
public boolean containsDuplicate(int[] nums) {
    Arrays.sort(nums);
    
    for (int i = 0; i < nums.length - 1; i++) {
        if (nums[i] == nums[i + 1]) {
            return true;
        }
    }
    
    return false;
}
```
- Time: O(n log n) - slower than HashSet
- Space: O(1) if in-place sort
- Modifies input array
- No early exit benefit

**2. Brute Force (Nested Loops):**
```java
public boolean containsDuplicate(int[] nums) {
    for (int i = 0; i < nums.length; i++) {
        for (int j = i + 1; j < nums.length; j++) {
            if (nums[i] == nums[j]) {
                return true;
            }
        }
    }
    return false;
}
```
- Time: O(n²) - too slow!
- Space: O(1)
- Not practical for large arrays

**3. Stream API (Java 8+):**
```java
public boolean containsDuplicate(int[] nums) {
    return nums.length != Arrays.stream(nums)
                                .distinct()
                                .count();
}
```
- Time: O(n)
- Space: O(n)
- No early exit
- Less efficient than explicit loop

**4. Compact HashSet (Alternative):**
```java
public boolean containsDuplicate(int[] nums) {
    HashSet<Integer> seen = new HashSet<>();
    for (int num : nums) {
        if (!seen.add(num)) {  // add() returns false if duplicate
            return true;
        }
    }
    return false;
}
```
- Time: O(n)
- Space: O(n)
- More compact but less explicit
- `add()` returns false if element already exists

Your explicit approach is **clearer and equally efficient**!

## Edge Cases Handled

✓ **Single element:** [1] → false  
✓ **Two same:** [1,1] → true  
✓ **All distinct:** [1,2,3,4,5] → false  
✓ **All same:** [1,1,1,1] → true  
✓ **Duplicate at start:** [1,1,2,3] → true  
✓ **Duplicate at end:** [1,2,3,1] → true  
✓ **Large numbers:** [-10^9, 10^9] → handled  

## Pattern Recognition

This problem teaches **Set-Based Duplicate Detection**:

**Use this pattern when:**
- Need to find duplicates
- Need to track seen elements
- Fast lookup required
- Order doesn't matter

**Key techniques:**
- HashSet for O(1) lookup
- Early exit on first match
- Simple contains() check
- Efficient memory usage

**Similar problems:**
- Contains Duplicate II (219) - with index distance constraint
- Contains Duplicate III (220) - with value difference constraint
- Single Number (136)
- Find All Duplicates in an Array (442)
- Intersection of Two Arrays (349, 350)
- Happy Number (202)

## Key Insights

✓ **HashSet lookup** - O(1) average time  
✓ **Early exit** - Stop at first duplicate  
✓ **Simple logic** - Check then add pattern  
✓ **Efficient** - Linear time complexity  
✓ **Clear intent** - Explicit contains() check  
✓ **Handles all cases** - Works for any input  

## Common Mistakes to Avoid

❌ **Missing import**
```java
// Wrong: compilation error
HashSet<Integer> seen = new HashSet<>();

// Right: import at top
import java.util.HashSet;
```

❌ **Wrong return value**
```java
// Wrong: returns false when duplicate found
if (seen.contains(num)) return false;

// Right: returns true when duplicate found
if (seen.contains(num)) return true;
```

❌ **Forgetting to add to set**
```java
// Wrong: never adds elements
if (seen.contains(num)) return true;
// Missing: seen.add(num);

// Right: add after check
if (seen.contains(num)) return true;
seen.add(num);
```

❌ **Adding before checking**
```java
// Wrong: always finds element after adding
seen.add(num);
if (seen.contains(num)) return true;

// Right: check first, then add
if (seen.contains(num)) return true;
seen.add(num);
```

## Detailed Example Walkthrough

**Input: nums = [1,2,3,4,1]**

```
Initial:
  seen = {}

─────────────────────
num = 1:
  seen.contains(1)? false
  Add 1 to seen
  seen = {1}

─────────────────────
num = 2:
  seen.contains(2)? false
  Add 2 to seen
  seen = {2, 1}

─────────────────────
num = 3:
  seen.contains(3)? false
  Add 3 to seen
  seen = {3, 2, 1}

─────────────────────
num = 4:
  seen.contains(4)? false
  Add 4 to seen
  seen = {4, 3, 2, 1}

─────────────────────
num = 1:
  seen.contains(1)? TRUE
  Return true ✓

Never processes remaining elements (if any)
```

## Why HashSet Over Other Data Structures?

**ArrayList:**
```java
// Would need O(n) for contains()
List<Integer> seen = new ArrayList<>();
if (seen.contains(num)) return true;  // O(n) lookup!
```
- O(n) time for `contains()`
- Overall O(n²) time
- Too slow!

**HashMap:**
```java
// Unnecessarily complex
Map<Integer, Boolean> seen = new HashMap<>();
if (seen.containsKey(num)) return true;
seen.put(num, true);
```
- Works but overkill
- Don't need values, just keys
- HashSet simpler and sufficient

**HashSet:**
```java
// Perfect for this use case
HashSet<Integer> seen = new HashSet<>();
if (seen.contains(num)) return true;
seen.add(num);
```
- O(1) average lookup
- O(1) average insert
- Simple and clear
- Designed for uniqueness checks

**HashSet is the right tool for this job!**

## Performance Analysis

**Best case:** Duplicate at start
```
[1, 1, ...]
- Check 1: not in set, add it
- Check 1: in set, return true
- Time: O(1)
- Space: O(1)
```

**Worst case:** No duplicates
```
[1, 2, 3, ..., n]
- Check all n elements
- Add all to set
- Time: O(n)
- Space: O(n)
```

**Average case:** Duplicate somewhere in middle
```
[1, 2, 3, ..., k, ..., k]
- Check k elements
- Time: O(k) where k ≤ n
- Space: O(k)
```

Early exit makes average case better!

## Interview Tips

**If asked "Can you optimize space?"**
- Sorting uses O(1) space but O(n log n) time
- Trade-off between time and space
- HashSet O(n) space is reasonable

**If asked "What if array is sorted?"**
- Just check adjacent elements
- O(n) time, O(1) space
- But array isn't guaranteed sorted

**If asked "Can you do O(1) space and O(n) time?"**
- Not possible for general case
- Need to remember what we've seen
- Unless we can modify input

**If asked "Handle duplicates frequency?"**
- Use HashMap<Integer, Integer> for counts
- Different problem (Contains Duplicate II)

## Comparison Table

| Approach | Time | Space | Modifies Input | Early Exit |
|----------|------|-------|----------------|------------|
| HashSet (yours) | O(n) | O(n) | No | Yes ✓ |
| Sorting | O(n log n) | O(1) | Yes | No |
| Brute Force | O(n²) | O(1) | No | Yes |
| Stream | O(n) | O(n) | No | No |

**HashSet wins on time complexity and clarity!**

## Real-World Applications

This pattern is used in:
- **Data validation:** Check for unique IDs
- **Deduplication:** Remove duplicates from datasets
- **Caching:** Track visited URLs/pages
- **Security:** Detect replay attacks
- **Databases:** Unique constraint checking

Simple but fundamental operation!

## Tags

Array, Hash Table
