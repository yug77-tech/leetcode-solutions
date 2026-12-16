/**
 * LeetCode Problem 48: Rotate Image
 * 
 * Two-Step In-Place Matrix Rotation
 * 
 * Problem:
 * Rotate n×n matrix 90° clockwise in-place.
 * No extra O(n²) space allowed.
 * 
 * Key Insight:
 * 90° clockwise rotation = Transpose + Reverse each row
 * 
 * This is a beautiful mathematical decomposition!
 * 
 * Why This Works:
 * 
 * 90° clockwise rotation formula:
 *   (i, j) → (j, n-1-i)
 * 
 * Breaking it down:
 *   Step 1 - Transpose: (i, j) → (j, i)
 *   Step 2 - Reverse row: (j, i) → (j, n-1-i)
 * 
 * Combined: (i, j) → (j, i) → (j, n-1-i) ✓
 * 
 * Example: 3×3 matrix
 * 
 * Original:
 *   1 2 3
 *   4 5 6
 *   7 8 9
 * 
 * Step 1: Transpose (swap across main diagonal)
 * 
 * What is transpose?
 *   Swap matrix[i][j] with matrix[j][i]
 *   This flips matrix over diagonal
 * 
 * Process:
 *   Swap (0,1)↔(1,0): 2↔4
 *   Swap (0,2)↔(2,0): 3↔7
 *   Swap (1,2)↔(2,1): 6↔8
 * 
 * After transpose:
 *   1 4 7
 *   2 5 8
 *   3 6 9
 * 
 * Notice: columns became rows!
 * 
 * Step 2: Reverse each row
 * 
 * Row 0: [1,4,7] → [7,4,1]
 * Row 1: [2,5,8] → [8,5,2]
 * Row 2: [3,6,9] → [9,6,3]
 * 
 * Final (90° clockwise):
 *   7 4 1
 *   8 5 2
 *   9 6 3
 * 
 * Verification:
 *   Original top-left corner (1) → Final top-right corner ✓
 *   Original top-right corner (3) → Final bottom-right corner ✓
 *   Original bottom-right (9) → Final bottom-left corner ✓
 *   Perfect 90° rotation!
 * 
 * Why j Starts from i+1 in Transpose?
 * 
 * CRITICAL: Only process upper triangle!
 * 
 * Consider swapping:
 *   matrix[0][1] ↔ matrix[1][0]  (swap 2 and 4)
 * 
 * If we process full matrix:
 *   At i=0,j=1: swap matrix[0][1]↔matrix[1][0] ✓
 *   At i=1,j=0: swap matrix[1][0]↔matrix[0][1] again!
 *   Result: back to original (double swap = no change)
 * 
 * Solution: only process upper triangle
 *   For each i, start j from i+1
 *   This ensures each pair swapped exactly once
 * 
 * Upper triangle visualization (n=4):
 *   X * * *    (X = on diagonal, skip)
 *   X X * *    (* = process)
 *   X X X *
 *   X X X X
 * 
 * Indices to process:
 *   i=0: j=1,2,3
 *   i=1: j=2,3
 *   i=2: j=3
 *   i=3: none
 * 
 * This covers all off-diagonal elements exactly once!
 * 
 * Order of Operations Matters!
 * 
 * Transpose + Reverse rows = 90° clockwise ✓
 * Reverse rows + Transpose = 90° counter-clockwise ✗
 * 
 * Example showing wrong order:
 * 
 * Original:
 *   1 2 3
 *   4 5 6
 *   7 8 9
 * 
 * If reverse rows first:
 *   3 2 1
 *   6 5 4
 *   9 8 7
 * 
 * Then transpose:
 *   3 6 9
 *   2 5 8
 *   1 4 7
 * 
 * This is 90° COUNTER-clockwise, not clockwise!
 * 
 * Order is CRITICAL!
 * 
 * Alternative: Layer-by-Layer (4-way swap)
 * 
 * Can rotate 4 elements simultaneously:
 * 
 * top = matrix[first][i]
 * matrix[first][i] = matrix[last-offset][first]  (left→top)
 * matrix[last-offset][first] = matrix[last][last-offset]  (bottom→left)
 * matrix[last][last-offset] = matrix[i][last]  (right→bottom)
 * matrix[i][last] = top  (top→right)
 * 
 * This works but is more complex.
 * Your two-step approach is cleaner!
 * 
 * Why This Satisfies In-Place Requirement:
 * 
 * Transpose:
 *   - Only uses one temp variable
 *   - Each swap is in-place
 *   - No extra matrix
 * 
 * Reverse rows:
 *   - Two-pointer technique
 *   - Only uses one temp variable
 *   - No extra array
 * 
 * Total space: O(1) ✓
 * 
 * Edge Cases:
 * 
 * 1×1 matrix:
 *   [[5]] → [[5]]
 *   Transpose: no change (no off-diagonal)
 *   Reverse: no change (single element)
 * 
 * 2×2 matrix:
 *   [[1,2],[3,4]] → [[3,1],[4,2]]
 *   Transpose: [[1,3],[2,4]]
 *   Reverse: [[3,1],[4,2]] ✓
 * 
 * All work correctly!
 * 
 * Common Mistakes:
 * 
 * 1. Processing full matrix in transpose:
 *    for j = 0 to n-1  // Wrong!
 *    Should be: for j = i+1 to n-1
 * 
 * 2. Wrong order of operations:
 *    Reverse first, then transpose → counter-clockwise!
 * 
 * 3. Using extra matrix:
 *    int[][] copy = new int[n][n];  // Violates constraint!
 * 
 * 4. Wrong pointer condition in reverse:
 *    while (left <= right)  // Swaps middle with itself
 *    Should be: while (left < right)
 * 
 * Similar Problems:
 * - Transpose Matrix
 * - Flip Image Horizontally/Vertically  
 * - Rotate Counter-Clockwise
 * - Rotate 180°
 * - Spiral Matrix
 * 
 * Pattern: Matrix Transformation Decomposition
 * 
 * Use when:
 * - In-place matrix rotation/reflection
 * - Cannot use extra O(n²) space
 * - Complex transformation can be broken down
 * 
 * Techniques:
 * - Transpose for diagonal operations
 * - Reversal for reflection
 * - Upper triangle to avoid double-processing
 * - Two-pointer for row/column reversal
 * 
 * Time Complexity: O(n²)
 *   - Transpose: visit n²/2 elements (upper triangle)
 *   - Reverse rows: visit n² elements (all elements)
 *   - Total: O(n²)
 *   - Optimal: must touch every element
 * 
 * Space Complexity: O(1)
 *   - Only temp variables for swapping
 *   - No extra matrix or array
 *   - True in-place transformation
 *   - Satisfies problem constraint
 */
class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;

        // ═══════════════════════════════════════════════════
        // STEP 1: TRANSPOSE MATRIX
        // ═══════════════════════════════════════════════════
        // Swap elements across main diagonal
        // Transform: (i,j) → (j,i)
        
        for (int i = 0; i < n; i++) {
            // IMPORTANT: j starts from i+1, not 0!
            // This processes only upper triangle
            // Prevents double-swapping (which would undo changes)
            for (int j = i + 1; j < n; j++) {
                // Swap matrix[i][j] with matrix[j][i]
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        
        // After this step:
        // All rows have become columns
        // All columns have become rows
        // Matrix is "flipped" over main diagonal

        // ═══════════════════════════════════════════════════
        // STEP 2: REVERSE EACH ROW
        // ═══════════════════════════════════════════════════
        // Flip each row horizontally
        // Transform: (j,i) → (j,n-1-i)
        
        for (int i = 0; i < n; i++) {
            // Two-pointer technique to reverse row
            int left = 0;
            int right = n - 1;

            // Swap elements moving from outside to inside
            while (left < right) {
                // Swap matrix[i][left] with matrix[i][right]
                int temp = matrix[i][left];
                matrix[i][left] = matrix[i][right];
                matrix[i][right] = temp;

                // Move pointers inward
                left++;
                right--;
            }
        }
        
        // After this step:
        // Each row is reversed
        // Combined with transpose: 90° clockwise rotation complete!
        
        // Final transformation: (i,j) → (j,n-1-i)
        // This is exactly the formula for 90° clockwise rotation!
    }
}
