# 442. Find All Duplicates in an Array

**Difficulty:** Medium

## Problem Description

Given an integer array `nums` of length `n` where all the integers of `nums` are in the range `[1, n]` and each integer appears **at most twice**, return an array of all the integers that appears **twice**.

You must write an algorithm that runs in **O(n) time** and uses only **constant auxiliary space**, excluding the space needed to store the output.

## Examples

**Example 1:**
```
Input: nums = [4,3,2,7,8,2,3,1]
Output: [2,3]
```

**Example 2:**
```
Input: nums = [1,1,2]
Output: [1]
```

**Example 3:**
```
Input: nums = [1]
Output: []
```

## Constraints

- `n == nums.length`
- `1 <= n <= 10^5`
- `1 <= nums[i] <= n`
- Each element in `nums` appears **once** or **twice**.

## Solution Approach

This problem requires **O(n) time and O(1) space** - the key insight: **Use array indices as hash map by negating values!**

### In-Place Negation Marking (Provided Solution)

**The Genius Insight:**
- Numbers are in range [1, n]
- Array has n positions (indices 0 to n-1)
- Use index (num-1) as "hash key"
- Mark visited by negating value at that index
- If already negative, it's a duplicate!

**Why This Works:**
- First time seeing number X: mark index X-1 negative
- Second time seeing number X: index X-1 already negative → duplicate!
- Values can be negative but Math.abs gives original number
- Negation is reversible, no information lost

**Visual Example:**

```
Input: nums = [4,3,2,7,8,2,3,1]
Indices:       0 1 2 3 4 5 6 7

Step 1: i=0, nums[0]=4
  index = |4| - 1 = 3
  nums[3] = 7 (positive)
  Mark: nums[3] = -7
  Array: [4, 3, 2, -7, 8, 2, 3, 1]

Step 2: i=1, nums[1]=3
  index = |3| - 1 = 2
  nums[2] = 2 (positive)
  Mark: nums[2] = -2
  Array: [4, 3, -2, -7, 8, 2, 3, 1]

Step 3: i=2, nums[2]=-2
  index = |-2| - 1 = 1
  nums[1] = 3 (positive)
  Mark: nums[1] = -3
  Array: [4, -3, -2, -7, 8, 2, 3, 1]

Step 4: i=3, nums[3]=-7
  index = |-7| - 1 = 6
  nums[6] = 3 (positive)
  Mark: nums[6] = -3
  Array: [4, -3, -2, -7, 8, 2, -3, 1]

Step 5: i=4, nums[4]=8
  index = |8| - 1 = 7
  nums[7] = 1 (positive)
  Mark: nums[7] = -1
  Array: [4, -3, -2, -7, 8, 2, -3, -1]

Step 6: i=5, nums[5]=2
  index = |2| - 1 = 1
  nums[1] = -3 (NEGATIVE!)
  Found duplicate: add 1+1=2
  Array: [4, -3, -2, -7, 8, 2, -3, -1]
  Result: [2]

Step 7: i=6, nums[6]=-3
  index = |-3| - 1 = 2
  nums[2] = -2 (NEGATIVE!)
  Found duplicate: add 2+1=3
  Array: [4, -3, -2, -7, 8, 2, -3, -1]
  Result: [2, 3]

Step 8: i=7, nums[7]=-1
  index = |-1| - 1 = 0
  nums[0] = 4 (positive)
  Mark: nums[0] = -4
  Array: [-4, -3, -2, -7, 8, 2, -3, -1]

Done! Result: [2, 3]
```

### Algorithm Steps

```java
1. Create result list
2. For each element in array:
   a. Get absolute value (in case already negative)
   b. Calculate index = abs(value) - 1
   c. Check value at that index:
      - If negative: already seen → duplicate!
        Add (index + 1) to result
      - If positive: first time seeing
        Mark by negating: nums[index] = -nums[index]
3. Return result
```

### Why Math.abs?

**Problem:** Values get negated as we mark them

```
nums = [4, 3, 2, 7, 8, 2, 3, 1]

After processing nums[0]=4:
  nums = [4, 3, -2, -7, 8, 2, 3, 1]
         ↑ We modified index 3

When we reach index 3 later:
  nums[3] = -7 (negative!)
  Need original value 7, not -7
  Math.abs(-7) = 7 ✓
```

**Solution:** Always use `Math.abs(nums[i])` to get original value

### Why index - 1?

**Numbers are 1 to n, indices are 0 to n-1**

```
Number 1 → Index 0
Number 2 → Index 1
Number 3 → Index 2
...
Number n → Index n-1

So: index = number - 1
```

### Why This Satisfies Constraints

**O(n) time:**
- Single pass through array
- Each element processed once
- Constant work per element

**O(1) space:**
- No extra data structures
- Uses input array as "hash map"
- Only result list (doesn't count toward space)

## Complexity Analysis

### In-Place Negation (Provided):

- **Time Complexity:** O(n)
  - Single pass through array
  - Each element: O(1) operations
  - Total: O(n)

- **Space Complexity:** O(1)
  - No extra space (except output)
  - In-place modification
  - Only a few variables
  - **Satisfies constraint!**

## Alternative Approaches

**1. Hash Set (Violates Space Constraint):**
```java
public List<Integer> findDuplicates(int[] nums) {
    List<Integer> result = new ArrayList<>();
    Set<Integer> seen = new HashSet<>();
    
    for (int num : nums) {
        if (!seen.add(num)) {
            result.add(num);
        }
    }
    
    return result;
}
```
- Time: O(n)
- Space: O(n) - violates constraint!
- Simpler but doesn't meet requirements

**2. Sorting (Changes Input):**
```java
public List<Integer> findDuplicates(int[] nums) {
    List<Integer> result = new ArrayList<>();
    Arrays.sort(nums);
    
    for (int i = 1; i < nums.length; i++) {
        if (nums[i] == nums[i-1] && 
            (result.isEmpty() || result.get(result.size()-1) != nums[i])) {
            result.add(nums[i]);
        }
    }
    
    return result;
}
```
- Time: O(n log n) - too slow
- Space: O(1)
- Violates time constraint

**3. Swap to Correct Position:**
```java
public List<Integer> findDuplicates(int[] nums) {
    List<Integer> result = new ArrayList<>();
    
    for (int i = 0; i < nums.length; i++) {
        while (nums[i] != i + 1 && nums[nums[i] - 1] != nums[i]) {
            swap(nums, i, nums[i] - 1);
        }
    }
    
    for (int i = 0; i < nums.length; i++) {
        if (nums[i] != i + 1) {
            result.add(nums[i]);
        }
    }
    
    return result;
}
```
- Time: O(n)
- Space: O(1)
- Works but more complex

Your negation marking is **elegant and optimal**!

## Edge Cases Handled

✓ **No duplicates:** [1,2,3,4] → []  
✓ **All duplicates:** [1,1,2,2] → [1,2]  
✓ **Single element:** [1] → []  
✓ **Two elements same:** [1,1] → [1]  
✓ **Mixed:** [4,3,2,7,8,2,3,1] → [2,3]  

## Pattern Recognition

This problem teaches **Index as Hash Key with Negation**:

**Use this pattern when:**
- Numbers in range [1, n] or [0, n-1]
- Array of size n
- Need O(1) space
- Can modify input array
- Need to mark "visited" state

**Key techniques:**
- Index = value - 1 (or value for 0-indexed)
- Negate to mark visited
- Math.abs to get original value
- Negative check to detect duplicates

**Similar problems:**
- Find All Numbers Disappeared in an Array (448)
- First Missing Positive (41)
- Set Mismatch (645)
- Find the Duplicate Number (287)

## Key Insights

✓ **Index as hash** - Array indices used like hash table  
✓ **Negation for marking** - No extra space needed  
✓ **Math.abs for extraction** - Gets original value  
✓ **Negative check** - Detects duplicates  
✓ **O(1) space** - Only uses input array  
✓ **O(n) time** - Single pass  

## Why This Problem Is Clever

**Constraints enable solution:**
- Values in [1, n]: can use as indices
- Array size n: perfect mapping
- At most twice: negation enough (not counting needed)
- O(1) space: forces creative solution

**Without these constraints:**
- Values outside [1, n]: can't map to indices
- More than twice: negation insufficient
- Different size: mapping breaks

This problem is **perfectly crafted** for the negation technique!

## Related Problem: 448 (Disappeared Numbers)

**Problem 448:** Find missing numbers  
**Problem 442:** Find duplicate numbers

**Both use same technique:**
- Index as hash key
- Negation for marking
- O(n) time, O(1) space

**Difference:**
- 448: Check which indices stay positive (never visited)
- 442: Check which indices become negative twice (visited twice)

## Common Mistakes to Avoid

❌ **Not using Math.abs**
```java
// Wrong: uses possibly negative value
int index = nums[i] - 1;

// Right: uses absolute value
int index = Math.abs(nums[i]) - 1;
```

❌ **Adding wrong value to result**
```java
// Wrong: adds array value
if (nums[index] < 0) {
    ans.add(nums[i]);
}

// Right: adds original number
if (nums[index] < 0) {
    ans.add(index + 1);
}
```

❌ **Negating wrong element**
```java
// Wrong: negates current element
nums[i] = -nums[i];

// Right: negates target index
nums[index] = -nums[index];
```

❌ **Not checking negative**
```java
// Wrong: checks zero
if (nums[index] == 0)

// Right: checks negative
if (nums[index] < 0)
```

## Detailed Example Walkthrough

**Input: nums = [1, 1, 2]**

```
Initial:
  nums = [1, 1, 2]
  ans = []

i=0, nums[0]=1:
  index = |1| - 1 = 0
  nums[0] = 1 (positive)
  Mark: nums[0] = -1
  nums = [-1, 1, 2]

i=1, nums[1]=1:
  index = |1| - 1 = 0
  nums[0] = -1 (NEGATIVE!)
  Duplicate found: add 0+1=1
  nums = [-1, 1, 2]
  ans = [1]

i=2, nums[2]=2:
  index = |2| - 1 = 1
  nums[1] = 1 (positive)
  Mark: nums[1] = -1
  nums = [-1, -1, 2]

Done!
Result: [1]
```

**Input: nums = [4,3,2,7,8,2,3,1]**

See detailed walkthrough in Visual Example section above.

## Why Values Stay Retrievable

**Concern:** If we negate, how do we know original value?

**Answer:** Math.abs recovers it!

```
Original: 7
After negation: -7
Math.abs(-7) = 7 ✓

Original: -7 (already negative)
Math.abs(-7) = 7 ✓

Both cases work!
```

**This is why negation is perfect:**
- Marking is reversible
- Information not lost
- Can always get original value

## Space Complexity Deep Dive

**What counts toward space:**
- Extra arrays/lists (besides output)
- Hash maps/sets
- Recursion stack

**What doesn't count:**
- Input array (given)
- Output array (required)
- Few variables (O(1))

**This solution:**
- Modifies input in-place
- No extra structures
- Only output list
- Few variables (i, index)
- **O(1) space!** ✓

## Tags

Array, Hash Table
