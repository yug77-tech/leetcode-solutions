# 48. Rotate Image

**Difficulty:** Medium

## Problem Description

You are given an `n x n` 2D matrix representing an image, rotate the image by **90 degrees** (clockwise).

You have to rotate the image **in-place**, which means you have to modify the input 2D matrix directly. **DO NOT** allocate another 2D matrix and do the rotation.

## Examples

**Example 1:**
```
Input: matrix = [[1,2,3],[4,5,6],[7,8,9]]
Output: [[7,4,1],[8,5,2],[9,6,3]]

Visual:
1 2 3       7 4 1
4 5 6  -->  8 5 2
7 8 9       9 6 3
```

**Example 2:**
```
Input: matrix = [[5,1,9,11],[2,4,8,10],[13,3,6,7],[15,14,12,16]]
Output: [[15,13,2,5],[14,3,4,1],[12,6,8,9],[16,7,10,11]]

Visual:
5  1  9  11       15 13 2  5
2  4  8  10  -->  14 3  4  1
13 3  6  7        12 6  8  9
15 14 12 16       16 7  10 11
```

## Constraints

- `n == matrix.length == matrix[i].length`
- `1 <= n <= 20`
- `-1000 <= matrix[i][j] <= 1000`

## Solution Approach

This problem requires **in-place rotation without extra O(n²) space**. The key insight: **90° clockwise rotation = Transpose + Reverse each row!**

### Two-Step Transformation (Provided Solution)

**The Mathematical Insight:**

90° clockwise rotation can be decomposed into two simple operations:
1. **Transpose:** Swap elements across main diagonal
2. **Reverse rows:** Flip each row horizontally

**Why This Works:**

```
Original position (i, j) → Final position (j, n-1-i)

Breaking it down:
  Transpose: (i, j) → (j, i)
  Reverse row: (j, i) → (j, n-1-i) ✓

This matches 90° clockwise rotation!
```

**Visual Proof:**

```
Original matrix:
1 2 3
4 5 6
7 8 9

Step 1: Transpose (swap across diagonal)
  Swap (0,1)↔(1,0): 2↔4
  Swap (0,2)↔(2,0): 3↔7
  Swap (1,2)↔(2,1): 6↔8

Result after transpose:
1 4 7
2 5 8
3 6 9

Step 2: Reverse each row
  Row 0: [1,4,7] → [7,4,1]
  Row 1: [2,5,8] → [8,5,2]
  Row 2: [3,6,9] → [9,6,3]

Final result (90° clockwise):
7 4 1
8 5 2
9 6 3

Verify:
  Original (0,0)=1 → Final (0,2)=1 ✓
  Original (0,1)=2 → Final (1,2)=2 ✓
  Original (0,2)=3 → Final (2,2)=3 ✓
  Original (1,0)=4 → Final (0,1)=4 ✓
  ...all correct!
```

### Algorithm Steps

```java
1. Transpose the matrix:
   For i from 0 to n-1:
     For j from i+1 to n-1:  // Only upper triangle!
       Swap matrix[i][j] with matrix[j][i]

2. Reverse each row:
   For each row i:
     Use two pointers: left=0, right=n-1
     While left < right:
       Swap matrix[i][left] with matrix[i][right]
       Move pointers inward
```

### Why j starts from i+1 in Transpose?

**Key observation:** Only swap upper triangle!

```
Matrix indices to swap:
n=3

(0,1) (0,2)
      (1,2)

If we process full matrix:
  Swap (0,1)↔(1,0)  ✓
  Later swap (1,0)↔(0,1) again  ✗ (undo!)
  
Wrong result!

Starting j from i+1:
  Only process upper triangle
  Each pair swapped exactly once ✓
```

**Example of wrong approach:**
```java
// Wrong: j starts from 0
for (int i = 0; i < n; i++) {
    for (int j = 0; j < n; j++) {  // Wrong!
        swap(matrix[i][j], matrix[j][i]);
    }
}

Result: Identity matrix (all swaps cancelled!)

// Right: j starts from i+1
for (int i = 0; i < n; i++) {
    for (int j = i + 1; j < n; j++) {  // Correct!
        swap(matrix[i][j], matrix[j][i]);
    }
}
```

### Detailed Example Walkthrough

**Input: [[1,2,3],[4,5,6],[7,8,9]]**

```
Initial matrix:
  [0][1][2]
[0] 1  2  3
[1] 4  5  6
[2] 7  8  9

──────────────────────
TRANSPOSE PHASE
──────────────────────

i=0, j=1: swap matrix[0][1] ↔ matrix[1][0]
  Swap 2 ↔ 4

  [0][1][2]
[0] 1  4  3
[1] 2  5  6
[2] 7  8  9

i=0, j=2: swap matrix[0][2] ↔ matrix[2][0]
  Swap 3 ↔ 7

  [0][1][2]
[0] 1  4  7
[1] 2  5  6
[2] 3  8  9

i=1, j=2: swap matrix[1][2] ↔ matrix[2][1]
  Swap 6 ↔ 8

  [0][1][2]
[0] 1  4  7
[1] 2  5  8
[2] 3  6  9

Transpose complete!

──────────────────────
REVERSE ROWS PHASE
──────────────────────

Row 0: [1, 4, 7]
  left=0, right=2
  Swap matrix[0][0] ↔ matrix[0][2]
  Swap 1 ↔ 7
  Result: [7, 4, 1]

  [0][1][2]
[0] 7  4  1
[1] 2  5  8
[2] 3  6  9

Row 1: [2, 5, 8]
  left=0, right=2
  Swap matrix[1][0] ↔ matrix[1][2]
  Swap 2 ↔ 8
  Result: [8, 5, 2]

  [0][1][2]
[0] 7  4  1
[1] 8  5  2
[2] 3  6  9

Row 2: [3, 6, 9]
  left=0, right=2
  Swap matrix[2][0] ↔ matrix[2][2]
  Swap 3 ↔ 9
  Result: [9, 6, 3]

  [0][1][2]
[0] 7  4  1
[1] 8  5  2
[2] 9  6  3

Final result: [[7,4,1],[8,5,2],[9,6,3]] ✓
```

## Complexity Analysis

### Two-Step Transformation (Provided):

- **Time Complexity:** O(n²)
  - Transpose: visit n²/2 elements (upper triangle)
  - Reverse rows: visit n² elements (all)
  - Total: O(n²)
  - Optimal! Must touch every element

- **Space Complexity:** O(1)
  - Only temporary variables for swapping
  - True in-place transformation
  - **Satisfies constraint!**

## Alternative Approaches

**1. Layer-by-Layer Rotation (Four-Way Swap):**
```java
public void rotate(int[][] matrix) {
    int n = matrix.length;
    
    // Process layer by layer
    for (int layer = 0; layer < n / 2; layer++) {
        int first = layer;
        int last = n - 1 - layer;
        
        for (int i = first; i < last; i++) {
            int offset = i - first;
            
            // Save top
            int top = matrix[first][i];
            
            // left -> top
            matrix[first][i] = matrix[last - offset][first];
            
            // bottom -> left
            matrix[last - offset][first] = matrix[last][last - offset];
            
            // right -> bottom
            matrix[last][last - offset] = matrix[i][last];
            
            // top -> right
            matrix[i][last] = top;
        }
    }
}
```
- Time: O(n²)
- Space: O(1)
- More complex logic
- Rotates 4 elements at once
- Harder to understand and debug

**2. Using Extra Matrix (Violates Constraint):**
```java
public void rotate(int[][] matrix) {
    int n = matrix.length;
    int[][] result = new int[n][n];
    
    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
            result[j][n - 1 - i] = matrix[i][j];
        }
    }
    
    // Copy back
    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
            matrix[i][j] = result[i][j];
        }
    }
}
```
- Time: O(n²)
- Space: O(n²) - **violates constraint!**
- Simple formula
- Not allowed by problem

Your two-step approach is **elegant and optimal**!

## Edge Cases Handled

✓ **1×1 matrix:** [[5]] → [[5]]  
✓ **2×2 matrix:** Works correctly  
✓ **Odd dimension:** 3×3, 5×5, etc.  
✓ **Even dimension:** 2×2, 4×4, etc.  
✓ **Negative numbers:** Handled correctly  
✓ **Zero values:** No special handling needed  

## Pattern Recognition

This problem teaches **Matrix Transformation Decomposition**:

**Use this pattern when:**
- Need in-place matrix transformation
- Rotation or reflection operations
- Cannot use extra O(n²) space
- Can decompose complex operation into simple steps

**Key techniques:**
- Transpose for diagonal swap
- Row/column reversal for reflection
- Upper triangle processing to avoid double-swap
- Two-pointer technique for reversing

**Similar problems:**
- Transpose Matrix (easy version of step 1)
- Flip Image Horizontally
- Rotate Image 180° (transpose twice)
- Rotate Image Counter-Clockwise
- Spiral Matrix
- Set Matrix Zeroes

## Key Insights

✓ **Decomposition** - Complex rotation = simple operations  
✓ **Transpose** - Swap across diagonal  
✓ **Upper triangle** - Prevents double-swapping  
✓ **Row reversal** - Completes rotation  
✓ **In-place** - O(1) extra space  
✓ **Two operations** - Both are standard transformations  

## Mathematical Proof

**Rotation formula:** `(i, j) → (j, n-1-i)`

**Transpose:** `(i, j) → (j, i)`  
**Reverse row:** `(j, i) → (j, n-1-i)`

**Composing:**
```
Original: (i, j)
After transpose: (j, i)
After reverse: (j, n-1-i) ✓

This matches rotation formula!
```

**Why this specific order?**

Try reverse order:
```
Original: (i, j)
Reverse row first: (i, n-1-j)
Then transpose: (n-1-j, i)

This is NOT (j, n-1-i)!
Wrong rotation!
```

Order matters: **Transpose first, then reverse!**

## Other Rotations

**90° Counter-Clockwise:**
- Transpose + Reverse each column (or)
- Reverse each row + Transpose

**180° Rotation:**
- Reverse each row + Reverse order of rows (or)
- Transpose twice

**270° Clockwise (= 90° Counter-Clockwise):**
- Same as 90° counter-clockwise

## Common Mistakes to Avoid

❌ **Processing full matrix in transpose**
```java
// Wrong: processes every element
for (int i = 0; i < n; i++) {
    for (int j = 0; j < n; j++) {
        swap(matrix[i][j], matrix[j][i]);
    }
}
// Swaps twice, cancels out!

// Right: only upper triangle
for (int i = 0; i < n; i++) {
    for (int j = i + 1; j < n; j++) {
        swap(matrix[i][j], matrix[j][i]);
    }
}
```

❌ **Wrong order of operations**
```java
// Wrong: reverse then transpose
reverseRows();  // First
transpose();    // Second
// Wrong result!

// Right: transpose then reverse
transpose();    // First
reverseRows();  // Second
```

❌ **Forgetting to handle pointers correctly**
```java
// Wrong: infinite loop or no swap
while (left <= right) {  // Wrong condition
    swap(...);
    // Swaps middle element with itself!
}

// Right
while (left < right) {
    swap(...);
}
```

❌ **Creating extra array (violates constraint)**
```java
// Wrong: uses O(n²) space
int[][] copy = new int[n][n];
// Not allowed!
```

## Visualization: 4×4 Matrix

**Original:**
```
 1  2  3  4
 5  6  7  8
 9 10 11 12
13 14 15 16
```

**After Transpose:**
```
 1  5  9 13
 2  6 10 14
 3  7 11 15
 4  8 12 16
```

**After Reverse Rows:**
```
13  9  5  1
14 10  6  2
15 11  7  3
16 12  8  4
```

**Verify:**
- Original top-left (1) → Final top-right (1) ✓
- Original top-right (4) → Final bottom-right (4) ✓
- Original bottom-left (13) → Final top-left (13) ✓
- Original bottom-right (16) → Final bottom-left (16) ✓

Perfect 90° clockwise rotation!

## Interview Tips

**If asked "Why transpose first?"**
- Order of operations matters mathematically
- Transpose + Reverse = 90° clockwise
- Reverse + Transpose = 90° counter-clockwise
- Cannot swap order

**If asked "Can we do it in one pass?"**
- Possible with layer-by-layer approach
- Rotates 4 elements simultaneously
- More complex, same O(n²) time
- Two-step is clearer

**If asked "How to rotate counter-clockwise?"**
- Transpose + Reverse each column (or)
- Reverse each row + Transpose
- Just swap the order!

**If asked "Space complexity?"**
- O(1) - true in-place
- Only swap variables
- No extra matrix
- Satisfies constraint perfectly

## Why In-Place Matters

**With extra space:**
```java
result[j][n-1-i] = matrix[i][j];
// Simple formula, but O(n²) space
```

**In-place challenge:**
- Must transform without copying
- Each element moves exactly once
- Cannot use simple formula
- Need clever decomposition

**Solution:**
- Break complex operation into simple ones
- Each simple operation is in-place
- Composition remains in-place
- Elegant and efficient!

## Tags

Array, Matrix, Math
