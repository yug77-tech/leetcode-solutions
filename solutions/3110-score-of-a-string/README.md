# 3110. Score of a String

**Difficulty:** Easy

## Problem Description

You are given a string `s`. The **score** of a string is defined as the sum of the **absolute difference** between the **ASCII values** of **adjacent characters**.

Return the score of `s`.

## Examples

**Example 1:**
```
Input: s = "hello"
Output: 13

Explanation:
The ASCII values of the characters in s are:
  'h' = 104
  'e' = 101  
  'l' = 108
  'l' = 108
  'o' = 111

Score calculation:
  |104 - 101| = 3
  |101 - 108| = 7
  |108 - 108| = 0
  |108 - 111| = 3
  
Total: 3 + 7 + 0 + 3 = 13
```

**Example 2:**
```
Input: s = "zaz"
Output: 50

Explanation:
The ASCII values are:
  'z' = 122
  'a' = 97
  'z' = 122

Score calculation:
  |122 - 97| = 25
  |97 - 122| = 25
  
Total: 25 + 25 = 50
```

## Constraints

- `2 <= s.length <= 100`
- `s` consists only of lowercase English letters.

## Solution Approach

This is a **straightforward iteration problem**. The key insight: **Process adjacent pairs and sum their ASCII differences.**

### Single Pass Solution (Provided)

**The Approach:**
- Iterate through string (stop at second-to-last character)
- For each position i, calculate absolute difference with next character
- Accumulate the differences

**Why This Works:**
- Adjacent means consecutive positions (i and i+1)
- ASCII values are obtained automatically via `charAt()`
- Math.abs() handles direction (ensures positive difference)
- Single pass accumulates total score

**Visual Example:**

```
String: "hello"

Index:   0   1   2   3   4
Char:   'h' 'e' 'l' 'l' 'o'
ASCII: 104 101 108 108 111

Pairs to process:
  i=0: 'h' and 'e' → |104 - 101| = 3
  i=1: 'e' and 'l' → |101 - 108| = 7
  i=2: 'l' and 'l' → |108 - 108| = 0
  i=3: 'l' and 'o' → |108 - 111| = 3

Total score: 3 + 7 + 0 + 3 = 13
```

### Algorithm Steps

```java
1. Initialize score = 0
2. Loop from i = 0 to s.length() - 2:
   a. Get char at position i: s.charAt(i)
   b. Get char at position i+1: s.charAt(i+1)
   c. Calculate absolute difference
   d. Add to score
3. Return score
```

### Why Loop to s.length() - 1?

**Important:** We access `s.charAt(i+1)`, so must stop before last character!

```
String length: n
Valid indices: 0 to n-1

Loop i from 0 to n-2:
  At i = n-2:
    Access charAt(n-2) ✓
    Access charAt(n-1) ✓ (last character)
    
  If we went to i = n-1:
    Access charAt(n-1) ✓
    Access charAt(n) ✗ (out of bounds!)
```

**Example:**
```
s = "hello" (length 5)

Valid loop: i < 4 (s.length() - 1)
  i=0: chars[0] and chars[1] ✓
  i=1: chars[1] and chars[2] ✓
  i=2: chars[2] and chars[3] ✓
  i=3: chars[3] and chars[4] ✓
  
Wrong loop: i < 5 (s.length())
  i=4: chars[4] and chars[5] ✗ (out of bounds!)
```

### Why Math.abs()?

**Absolute difference ensures positive result:**

```
'z' - 'a' = 122 - 97 = 25
'a' - 'z' = 97 - 122 = -25

|25| = 25
|-25| = 25

Both give same distance!
```

Without Math.abs():
```java
// Wrong: can get negative values
score += s.charAt(i) - s.charAt(i+1);

// For "za": 122 - 97 = 25 ✓
// For "az": 97 - 122 = -25 ✗ (wrong!)
```

With Math.abs():
```java
// Right: always positive
score += Math.abs(s.charAt(i) - s.charAt(i+1));

// For "za": |122 - 97| = 25 ✓
// For "az": |97 - 122| = 25 ✓
```

## Complexity Analysis

### Single Pass (Provided):

- **Time Complexity:** O(n)
  - Single loop through string
  - Process n-1 pairs
  - Each pair: O(1) operations
  - Total: O(n)

- **Space Complexity:** O(1)
  - Only score variable
  - No extra data structures
  - Constant space

## Edge Cases Handled

✓ **Minimum length (2):** "ab" → |97-98| = 1  
✓ **Same characters:** "aa" → |97-97| = 0  
✓ **All same:** "aaaa" → 0  
✓ **Max distance:** "az" → |97-122| = 25  
✓ **Alternating:** "aba" → |97-98| + |98-97| = 2  

## Pattern Recognition

This problem teaches **Adjacent Element Processing**:

**Use this pattern when:**
- Need to process consecutive elements
- Calculate differences or relationships
- Sliding window of size 2
- Pairwise operations

**Key techniques:**
- Loop to length-1 to safely access i+1
- Accumulator variable
- Math.abs() for distance
- Direct ASCII arithmetic

**Similar problems:**
- Maximum Ascending Subarray Sum
- Number of Students Unable to Eat Lunch
- Count Hills and Valleys in an Array
- Sign of the Product of an Array
- Monotonic Array

## Key Insights

✓ **Adjacent pairs** - Consecutive positions i and i+1  
✓ **ASCII arithmetic** - Direct char subtraction  
✓ **Absolute value** - Distance, not direction  
✓ **Loop boundary** - Stop at length-1 for safety  
✓ **Single pass** - No need to revisit  
✓ **Simple accumulation** - Running sum pattern  

## ASCII Values Reference

**Lowercase letters:**
```
'a' = 97
'b' = 98
'c' = 99
...
'z' = 122

Range: 97-122 (26 letters)
Max difference: |122 - 97| = 25
```

**Java char arithmetic:**
```java
char c1 = 'a';
char c2 = 'b';

int diff = c1 - c2;  // 97 - 98 = -1
// Java automatically converts char to int for arithmetic
```

## Common Mistakes to Avoid

❌ **Wrong loop bound**
```java
// Wrong: causes IndexOutOfBoundsException
for (int i = 0; i < s.length(); i++) {
    score += Math.abs(s.charAt(i) - s.charAt(i+1));
    // When i = length-1, i+1 is out of bounds!
}

// Right: stops before last character
for (int i = 0; i < s.length() - 1; i++) {
    score += Math.abs(s.charAt(i) - s.charAt(i+1));
}
```

❌ **Forgetting Math.abs()**
```java
// Wrong: can produce negative score
score += s.charAt(i) - s.charAt(i+1);

// Right: always positive
score += Math.abs(s.charAt(i) - s.charAt(i+1));
```

❌ **Starting from wrong index**
```java
// Wrong: skips first pair
for (int i = 1; i < s.length() - 1; i++) {
    // Misses chars[0] and chars[1]
}

// Right: start from 0
for (int i = 0; i < s.length() - 1; i++) {
    // Processes all adjacent pairs
}
```

❌ **Off-by-one in comparison**
```java
// Wrong: causes exception
for (int i = 0; i <= s.length() - 1; i++) {
    score += Math.abs(s.charAt(i) - s.charAt(i+1));
    // When i = length-1, accesses charAt(length) → error!
}

// Right: use < not <=
for (int i = 0; i < s.length() - 1; i++) {
    // Correct boundary
}
```

## Detailed Example Walkthrough

**Input: s = "zaz"**

```
String: "zaz"
Length: 3
Indices: 0, 1, 2

ASCII values:
  'z' = 122
  'a' = 97
  'z' = 122

Initial:
  score = 0

───────────────────────
Iteration i = 0:

  s.charAt(0) = 'z' = 122
  s.charAt(1) = 'a' = 97
  
  diff = |122 - 97| = 25
  
  score = 0 + 25 = 25

───────────────────────
Iteration i = 1:

  s.charAt(1) = 'a' = 97
  s.charAt(2) = 'z' = 122
  
  diff = |97 - 122| = |-25| = 25
  
  score = 25 + 25 = 50

───────────────────────
Iteration i = 2:

  Loop condition: i < 2 (which is 3-1)
  i = 2 is NOT < 2
  Exit loop

───────────────────────

Return score = 50 ✓
```

## Why This Problem Is Simple

**Characteristics:**
1. Single pass sufficient
2. No complex data structures
3. Direct ASCII arithmetic
4. No sorting or searching
5. No edge case complexity

**What makes it easy:**
- Clear definition of adjacent
- Straightforward accumulation
- No special cases
- Guaranteed lowercase letters only

## Alternative Approaches

**1. Stream API (Java 8+):**
```java
public int scoreOfString(String s) {
    return IntStream.range(0, s.length() - 1)
        .map(i -> Math.abs(s.charAt(i) - s.charAt(i + 1)))
        .sum();
}
```
- Time: O(n)
- Space: O(1)
- More functional style
- Same performance

**2. For-Each with Index Tracking:**
```java
public int scoreOfString(String s) {
    int score = 0;
    char prev = s.charAt(0);
    
    for (int i = 1; i < s.length(); i++) {
        char curr = s.charAt(i);
        score += Math.abs(prev - curr);
        prev = curr;
    }
    
    return score;
}
```
- Time: O(n)
- Space: O(1)
- Slightly different logic
- Same result

Your straightforward approach is **clean and efficient**!

## When Would This Be Harder?

This problem could be more complex if:
- Need to find max score among all substrings
- Need to minimize score by rearranging
- Different weight for different character pairs
- Need to track which pairs contribute most
- Unicode characters with larger ranges

For this version: **simple iteration is perfect**!

## Interview Tips

**If asked "Why Math.abs()?"**
- Difference should be distance (non-negative)
- Order of subtraction doesn't matter
- Absolute value ensures consistency

**If asked "Can we optimize?"**
- Already O(n) time - optimal!
- Must examine every adjacent pair
- Cannot do better than O(n)
- Space is already O(1)

**If asked "What if string is very long?"**
- Still O(n) - scales linearly
- No memory issues (O(1) space)
- Could parallelize if needed
- Current solution is efficient

## Verification Example

**Input: "hello"**

```
Manual calculation:
  'h' - 'e' = 104 - 101 = 3  → |3| = 3
  'e' - 'l' = 101 - 108 = -7 → |-7| = 7
  'l' - 'l' = 108 - 108 = 0  → |0| = 0
  'l' - 'o' = 108 - 111 = -3 → |-3| = 3
  
  Total: 3 + 7 + 0 + 3 = 13 ✓

Code execution:
  i=0: |charAt(0) - charAt(1)| = |104-101| = 3
  i=1: |charAt(1) - charAt(2)| = |101-108| = 7
  i=2: |charAt(2) - charAt(3)| = |108-108| = 0
  i=3: |charAt(3) - charAt(4)| = |108-111| = 3
  
  Total: 13 ✓

Matches expected output!
```

## Tags

String, ASCII
