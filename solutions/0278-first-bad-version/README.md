# 278. First Bad Version

**Difficulty:** Easy

## Problem Description

You are a product manager and currently leading a team to develop a new product. Unfortunately, the latest version of your product fails the quality check. Since each version is developed based on the previous version, all the versions after a bad version are also bad.

Suppose you have `n` versions `[1, 2, ..., n]` and you want to find out the first bad one, which causes all the following ones to be bad.

You are given an API `bool isBadVersion(version)` which returns whether `version` is bad. Implement a function to find the first bad version. You should **minimize the number of calls to the API**.

## Examples

**Example 1:**
```
Input: n = 5, bad = 4
Output: 4

Explanation:
call isBadVersion(3) -> false
call isBadVersion(5) -> true
call isBadVersion(4) -> true
Then 4 is the first bad version.
```

**Example 2:**
```
Input: n = 1, bad = 1
Output: 1
```

## Constraints

- `1 <= bad <= n <= 2^31 - 1`

## Solution Approach

This is a **classic binary search problem** on a monotonic sequence. The key insight: **Once a version is bad, all following versions are bad - creating a boundary to find!**

### Binary Search Solution (Provided)

**The Pattern:**
```
Versions: [1, 2, 3, 4, 5, 6, 7, 8]
Status:   [G, G, G, B, B, B, B, B]
                     ↑
              Find this boundary!

G = Good version
B = Bad version
```

**Why Binary Search?**
- **Monotonic property:** Good versions followed by bad versions
- **Boundary exists:** First bad version separates good from bad
- **Can eliminate half:** Each check narrows search space by 50%

**Comparison:**

Linear search:
```java
for (int i = 1; i <= n; i++) {
    if (isBadVersion(i)) return i;
}
// Time: O(n)
// API calls: up to n
```

Binary search:
```java
// Time: O(log n)
// API calls: log₂(n)
```

**For n = 1,000,000:**
- Linear: up to 1,000,000 API calls
- Binary: ~20 API calls
- **50,000× improvement!**

### Algorithm Steps

```java
1. Initialize left = 1, right = n
2. While left < right:
   a. Calculate mid = left + (right - left) / 2
   b. If isBadVersion(mid):
      - First bad is at mid or earlier
      - Set right = mid (keep mid as candidate)
   c. Else:
      - First bad is after mid
      - Set left = mid + 1 (exclude mid)
3. Return left (equals right at exit)
```

### Detailed Example Walkthrough

**Input: n = 5, first bad = 4**

```
Versions: [1, 2, 3, 4, 5]
Status:   [G, G, G, B, B]

Initial state:
  left = 1, right = 5

─────────────────────────
Iteration 1:

  mid = 1 + (5 - 1) / 2
      = 1 + 4 / 2
      = 1 + 2
      = 3
  
  Call: isBadVersion(3)
  Result: false (version 3 is good)
  
  Logic: First bad must be after 3
  Update: left = 3 + 1 = 4
  
  State: left = 4, right = 5

─────────────────────────
Iteration 2:

  mid = 4 + (5 - 4) / 2
      = 4 + 1 / 2
      = 4 + 0
      = 4
  
  Call: isBadVersion(4)
  Result: true (version 4 is bad)
  
  Logic: First bad is at 4 or earlier
  Update: right = 4
  
  State: left = 4, right = 4

─────────────────────────
Loop condition: left < right?
  4 < 4 = false
  Exit loop

Return: left = 4 ✓

Total API calls: 2
```

### Why left + (right - left) / 2?

**Critical:** Prevents integer overflow!

**Wrong approach:**
```java
mid = (left + right) / 2;

// When left = 2,000,000,000, right = 2,000,000,000
// left + right = 4,000,000,000
// Exceeds Integer.MAX_VALUE (2,147,483,647)
// Integer overflow → wrong result!
```

**Correct approach:**
```java
mid = left + (right - left) / 2;

// Calculates: left + offset
// No overflow risk
// Mathematically equivalent to (left + right) / 2
```

**Proof of equivalence:**
```
left + (right - left) / 2
= left + right/2 - left/2
= left/2 + right/2
= (left + right) / 2 ✓

Same result, but safe from overflow!
```

### Why right = mid (not mid - 1)?

**Critical:** mid might BE the first bad version!

```
Scenario:
  [G, G, B, B]
  left = 1, right = 4, mid = 2
  isBadVersion(2) = false → left = 3
  
  left = 3, right = 4, mid = 3
  isBadVersion(3) = true
  
  If we do right = mid - 1 = 2:
    Excludes version 3 (the answer!)
    Wrong!
  
  If we do right = mid = 3:
    Keeps version 3 as candidate
    Correct! ✓
```

**Rule:** When target might be current position, keep it in range!

### Why left < right (not left <= right)?

**This is "find leftmost" binary search variant!**

**With left < right:**
```java
while (left < right) {
    // ...
}
return left;  // Clean exit

// Loop exits when left == right
// Answer is at that position
```

**With left <= right:**
```java
while (left <= right) {
    if (isBadVersion(mid)) {
        answer = mid;
        right = mid - 1;
    } else {
        left = mid + 1;
    }
}
return answer;  // Need extra variable

// More complex logic
// Easy to introduce bugs
```

Your approach is cleaner!

## Complexity Analysis

### Binary Search (Provided):

- **Time Complexity:** O(log n)
  - Each iteration eliminates half the search space
  - At most log₂(n) iterations
  - Example: n=1024 → 10 iterations max

- **Space Complexity:** O(1)
  - Only three variables (left, right, mid)
  - No recursion
  - No extra data structures

- **API Calls:** O(log n)
  - One call per iteration
  - Minimizes calls as required!

## Edge Cases Handled

✓ **First version is bad:** n=5, bad=1  
✓ **Last version is first bad:** n=5, bad=5  
✓ **Only one version:** n=1, bad=1  
✓ **Two versions:** n=2, bad=1 or 2  
✓ **Large n:** n=2^31-1 (no overflow)  

## Pattern Recognition

This problem teaches **Binary Search on Monotonic Property**:

**Use this pattern when:**
- Sequence has sorted or monotonic property
- Looking for boundary or threshold
- Need to minimize checks/comparisons
- Can eliminate half the search space each time

**Key techniques:**
- Overflow-safe mid calculation
- Preserve potential answer (right = mid)
- Exclude confirmed wrong (left = mid + 1)
- Exit when left == right

**Similar problems:**
- Search Insert Position (35)
- Guess Number Higher or Lower (374)
- Find Minimum in Rotated Sorted Array (153)
- Sqrt(x) (69)
- Valid Perfect Square (367)
- Find Peak Element (162)

## Key Insights

✓ **Monotonic property** - Good then bad creates boundary  
✓ **Binary search** - Optimal O(log n) solution  
✓ **Overflow prevention** - Use left + (right - left) / 2  
✓ **Boundary preservation** - right = mid keeps answer  
✓ **Clean exit** - left < right converges naturally  
✓ **Minimal API calls** - log₂(n) is optimal  

## Common Mistakes to Avoid

❌ **Integer overflow**
```java
// Wrong: can overflow
int mid = (left + right) / 2;

// Right: overflow-safe
int mid = left + (right - left) / 2;
```

❌ **Excluding answer**
```java
// Wrong: might exclude first bad version
if (isBadVersion(mid)) {
    right = mid - 1;  // Bad!
}

// Right: keep potential answer
if (isBadVersion(mid)) {
    right = mid;  // Good!
}
```

❌ **Wrong loop condition**
```java
// More complex
while (left <= right) {
    // Need extra logic
}

// Cleaner
while (left < right) {
    // Natural convergence
}
```

❌ **Starting from 0**
```java
// Wrong: versions start at 1
int left = 0;

// Right: versions are 1-indexed
int left = 1;
```

❌ **Returning mid**
```java
// Wrong: mid not defined after loop
return mid;

// Right: left == right at exit
return left;
```

## Visualization: Binary Search Progress

**n = 8, first bad = 5**

```
Versions: [1, 2, 3, 4, 5, 6, 7, 8]
Status:   [G, G, G, G, B, B, B, B]

Step 1:
  [1, 2, 3, 4, 5, 6, 7, 8]
           ↑
          mid=4 (good)
  Search right: [5, 6, 7, 8]

Step 2:
  [5, 6, 7, 8]
      ↑
    mid=6 (bad)
  Search left: [5, 6]

Step 3:
  [5, 6]
   ↑
  mid=5 (bad)
  Search left: [5]

Found: 5 ✓
API calls: 3
```

## Why This Pattern Works

**Invariant maintained:**
- Everything left of `left` is good
- Everything right of `right` is uncertain
- First bad version is in range [left, right]

**At each step:**
- If mid is bad: first bad is at mid or left
- If mid is good: first bad is right of mid

**Convergence:**
- Range shrinks by half each iteration
- Continues until range is single element
- That element is the first bad version!

## Proof of Correctness

**Initialization:**
- left = 1, right = n
- Range contains all versions
- First bad definitely in range ✓

**Loop invariant:**
- All versions < left are good
- All versions >= right might be bad
- First bad is in [left, right]

**Termination:**
- Loop exits when left == right
- Range reduced to single version
- That version is first bad ✓

## Interview Tips

**If asked "Why not linear search?"**
- Linear: O(n) time, up to n API calls
- Binary: O(log n) time, ~log n calls
- Problem asks to minimize calls
- Binary search is optimal

**If asked "Can you optimize further?"**
- Already O(log n) - optimal for this problem
- Cannot reduce API calls below log₂(n)
- Information-theoretic lower bound

**If asked "What if we can't trust isBadVersion()?"**
- Different problem entirely
- Would need verification strategy
- Multiple checks per version
- This problem assumes API is reliable

**If asked "Handle concurrent version updates?"**
- Would need versioning/locking
- Binary search assumes static sequence
- This problem assumes no changes during search

## Comparison: Different Binary Search Variants

**Find exact match:**
```java
while (left <= right) {
    if (arr[mid] == target) return mid;
    else if (arr[mid] < target) left = mid + 1;
    else right = mid - 1;
}
```

**Find leftmost (this problem):**
```java
while (left < right) {
    if (condition(mid)) right = mid;
    else left = mid + 1;
}
return left;
```

**Find rightmost:**
```java
while (left < right) {
    int mid = left + (right - left + 1) / 2;  // Round up
    if (condition(mid)) left = mid;
    else right = mid - 1;
}
return left;
```

This problem uses **leftmost variant** to find first bad version!

## Real-World Applications

This pattern applies to many scenarios:
- **Version control:** Finding first breaking commit
- **Software testing:** Finding first failing test case
- **Quality control:** Finding first defective product
- **Log analysis:** Finding first error in chronological logs
- **Time series:** Finding when threshold was first crossed

All share the same structure: **monotonic sequence with a boundary to find!**

## Tags

Binary Search, Interactive
