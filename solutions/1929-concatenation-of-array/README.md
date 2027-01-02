# 1929. Concatenation of Array

**Difficulty:** Easy

## Problem Description

Given an integer array `nums` of length `n`, you want to create an array `ans` of length `2n` where `ans[i] == nums[i]` and `ans[i + n] == nums[i]` for `0 <= i < n` (0-indexed).

Specifically, `ans` is the **concatenation** of two `nums` arrays.

Return the array `ans`.

## Examples

**Example 1:**
```
Input: nums = [1,2,1]
Output: [1,2,1,1,2,1]

Explanation: 
The array ans is formed as follows:
- ans = [nums[0],nums[1],nums[2],nums[0],nums[1],nums[2]]
- ans = [1,2,1,1,2,1]
```

**Example 2:**
```
Input: nums = [1,3,2,1]
Output: [1,3,2,1,1,3,2,1]

Explanation:
The array ans is formed as follows:
- ans = [nums[0],nums[1],nums[2],nums[3],nums[0],nums[1],nums[2],nums[3]]
- ans = [1,3,2,1,1,3,2,1]
```

## Constraints

- `n == nums.length`
- `1 <= n <= 1000`
- `1 <= nums[i] <= 1000`

## Solution Approach

This is a **straightforward array duplication problem**. The key insight: **Use a single loop to fill both halves simultaneously!**

### Single Loop Solution (Provided)

**The Approach:**
- Create array of size 2n
- Loop through original array once
- For each element at index i:
  - Place at position i (first half)
  - Place at position i+n (second half)

**Why This Works:**

```
Original: [1, 2, 3]
Indices:   0  1  2

Target: [1, 2, 3, 1, 2, 3]
Indices: 0  1  2  3  4  5

Mapping:
  i=0: ans[0]=1, ans[3]=1
  i=1: ans[1]=2, ans[4]=2
  i=2: ans[2]=3, ans[5]=3
```

**Visual Example:**

```
nums = [1,2,1]
n = 3

Initialize ans[6] = [0,0,0,0,0,0]

i=0:
  ans[0] = nums[0] = 1
  ans[3] = nums[0] = 1
  Result: [1,0,0,1,0,0]

i=1:
  ans[1] = nums[1] = 2
  ans[4] = nums[1] = 2
  Result: [1,2,0,1,2,0]

i=2:
  ans[2] = nums[2] = 1
  ans[5] = nums[2] = 1
  Result: [1,2,1,1,2,1] ✓
```

### Algorithm Steps

```java
1. Get length n of input array
2. Create new array ans of size 2*n
3. Loop i from 0 to n-1:
   a. ans[i] = nums[i]       (first half)
   b. ans[i+n] = nums[i]     (second half)
4. Return ans
```

### Why Single Loop?

**Two loops approach:**
```java
// First half
for (int i = 0; i < n; i++) {
    ans[i] = nums[i];
}
// Second half
for (int i = 0; i < n; i++) {
    ans[i + n] = nums[i];
}
```

**Single loop approach:**
```java
// Both halves at once
for (int i = 0; i < n; i++) {
    ans[i] = nums[i];
    ans[i + n] = nums[i];
}
```

**Benefits:**
- Fewer lines of code
- Better cache locality
- More elegant
- Same O(n) complexity

## Complexity Analysis

### Single Loop (Provided):

- **Time Complexity:** O(n)
  - Single pass through array
  - Two assignments per iteration
  - Each assignment: O(1)
  - Total: O(n)

- **Space Complexity:** O(n)
  - New array of size 2n
  - If not counting output: O(1)
  - Only ans array allocated

## Alternative Approaches

**1. Two Separate Loops:**
```java
public int[] getConcatenation(int[] nums) {
    int n = nums.length;
    int[] ans = new int[2 * n];
    
    for (int i = 0; i < n; i++) {
        ans[i] = nums[i];
    }
    
    for (int i = 0; i < n; i++) {
        ans[i + n] = nums[i];
    }
    
    return ans;
}
```
- Time: O(n)
- Space: O(n)
- Less efficient (two passes)
- More code

**2. Modulo Arithmetic:**
```java
public int[] getConcatenation(int[] nums) {
    int n = nums.length;
    int[] ans = new int[2 * n];
    
    for (int i = 0; i < 2 * n; i++) {
        ans[i] = nums[i % n];
    }
    
    return ans;
}
```
- Time: O(n)
- Space: O(n)
- Works but less readable
- Modulo operation slightly slower

**3. System.arraycopy():**
```java
public int[] getConcatenation(int[] nums) {
    int n = nums.length;
    int[] ans = new int[2 * n];
    
    System.arraycopy(nums, 0, ans, 0, n);
    System.arraycopy(nums, 0, ans, n, n);
    
    return ans;
}
```
- Time: O(n)
- Space: O(n)
- Slightly faster (native method)
- Less explicit

**4. Stream API (Java 8+):**
```java
public int[] getConcatenation(int[] nums) {
    return IntStream.concat(
        IntStream.of(nums),
        IntStream.of(nums)
    ).toArray();
}
```
- Time: O(n)
- Space: O(n)
- Functional style
- Less efficient

Your single-loop approach is **clean and efficient**!

## Edge Cases Handled

✓ **Single element:** [1] → [1,1]  
✓ **Two elements:** [1,2] → [1,2,1,2]  
✓ **Maximum size:** n=1000 works fine  
✓ **Duplicate elements:** Handled correctly  

## Pattern Recognition

This problem teaches **Array Duplication**:

**Use this pattern when:**
- Need to repeat array elements
- Create concatenated sequences
- Duplicate data structures
- Build cyclic patterns

**Key techniques:**
- Calculate target size (2n, 3n, etc.)
- Use offset indexing (i+n, i+2n, etc.)
- Single loop for efficiency
- Direct assignment

**Similar problems:**
- Shuffle the Array (1470)
- Build Array from Permutation (1920)
- Running Sum of 1d Array (1480)
- Create Target Array in Given Index (1389)
- Decompress Run-Length Encoded List (1313)

## Key Insights

✓ **Simple duplication** - Append array to itself  
✓ **Double size** - Result is 2n elements  
✓ **Offset indexing** - i+n for second half  
✓ **Single loop** - Fill both halves together  
✓ **Direct assignment** - No complex logic  
✓ **Optimal time** - Must write all elements  

## Common Mistakes to Avoid

❌ **Wrong array size**
```java
// Wrong: too small
int[] ans = new int[n];

// Right: double size
int[] ans = new int[2 * n];
```

❌ **Wrong second half index**
```java
// Wrong: off by one
ans[i + 1] = nums[i];

// Right: offset by n
ans[i + n] = nums[i];
```

❌ **Using two loops unnecessarily**
```java
// Less efficient
for (int i = 0; i < n; i++) ans[i] = nums[i];
for (int i = 0; i < n; i++) ans[i+n] = nums[i];

// Better: single loop
for (int i = 0; i < n; i++) {
    ans[i] = nums[i];
    ans[i + n] = nums[i];
}
```

❌ **Off-by-one in loop**
```java
// Wrong: array out of bounds
for (int i = 0; i <= n; i++) {
    // i can be n, which is invalid!
}

// Right
for (int i = 0; i < n; i++) {
    // i goes from 0 to n-1
}
```

## Detailed Example Walkthrough

**Input: nums = [1,3,2,1]**

```
n = 4
ans = new int[8]

Initial: ans = [0,0,0,0,0,0,0,0]

─────────────────────
i = 0:
  ans[0] = nums[0] = 1
  ans[4] = nums[0] = 1
  
  ans = [1,0,0,0,1,0,0,0]

─────────────────────
i = 1:
  ans[1] = nums[1] = 3
  ans[5] = nums[1] = 3
  
  ans = [1,3,0,0,1,3,0,0]

─────────────────────
i = 2:
  ans[2] = nums[2] = 2
  ans[6] = nums[2] = 2
  
  ans = [1,3,2,0,1,3,2,0]

─────────────────────
i = 3:
  ans[3] = nums[3] = 1
  ans[7] = nums[3] = 1
  
  ans = [1,3,2,1,1,3,2,1]

─────────────────────

Return: [1,3,2,1,1,3,2,1] ✓
```

## Why This Problem Is Simple

**Characteristics:**
1. Clear specification
2. No complex logic
3. Direct array copying
4. No edge cases
5. Straightforward implementation

**What makes it easy:**
- No sorting needed
- No searching needed
- No conditional logic
- Just copy operations
- Fixed output size

## Index Safety Verification

**Maximum index accessed:**
```
Loop: i from 0 to n-1
Maximum i = n-1

First half: ans[i]
  Max index: n-1 ✓

Second half: ans[i+n]
  Max index: (n-1) + n = 2n-1 ✓

Array size: 2n
Valid indices: 0 to 2n-1 ✓

All accesses safe!
```

## Interview Tips

**If asked "Can you optimize?"**
- Already O(n) time - optimal!
- Must write all 2n elements
- Cannot do better
- Space is necessary for output

**If asked "Different approach?"**
- System.arraycopy() for speed
- Streams for functional style
- Modulo for mathematical elegance
- All have same complexity

**If asked "Handle very large arrays?"**
- Current solution scales well
- No memory issues up to constraint limit
- Could stream if needed
- O(n) space is unavoidable

## Verification

**Test case: [1,2,1]**

```
Manual:
  First half: [1,2,1]
  Second half: [1,2,1]
  Concatenate: [1,2,1,1,2,1] ✓

Code execution:
  i=0: ans = [1,_,_,1,_,_]
  i=1: ans = [1,2,_,1,2,_]
  i=2: ans = [1,2,1,1,2,1] ✓

Matches expected output!
```

## Real-World Applications

This pattern appears in:
- **Data processing:** Repeating sequences
- **Signal processing:** Periodic extensions
- **Testing:** Duplicating test data
- **Animations:** Looping frames
- **Audio:** Repeating samples

Simple but fundamental operation!

## Tags

Array, Simulation
