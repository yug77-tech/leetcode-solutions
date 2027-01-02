/**
 * LeetCode Problem 1929: Concatenation of Array
 * 
 * Array Duplication and Concatenation
 * 
 * Problem:
 * Create array of length 2n where first half = nums, second half = nums.
 * Essentially: [nums] + [nums]
 * 
 * Key Insight:
 * Simple array copy with clever indexing!
 * - Copy each element to two positions:
 *   1. Position i (first occurrence)
 *   2. Position i+n (second occurrence)
 * - Single loop handles both copies
 * 
 * Why This Works:
 * 
 * Example: nums = [1,2,3]
 * 
 * Target result: [1,2,3,1,2,3]
 * 
 * Indices mapping:
 *   i=0: ans[0] = 1, ans[3] = 1
 *   i=1: ans[1] = 2, ans[4] = 2
 *   i=2: ans[2] = 3, ans[5] = 3
 * 
 * Pattern:
 *   For each i in [0, n-1]:
 *     ans[i] = nums[i]       (first half)
 *     ans[i+n] = nums[i]     (second half)
 * 
 * Single Loop Optimization:
 * 
 * Why not two separate loops?
 * 
 * Two loops approach:
 *   // First half
 *   for (int i = 0; i < n; i++) {
 *       ans[i] = nums[i];
 *   }
 *   // Second half
 *   for (int i = 0; i < n; i++) {
 *       ans[i + n] = nums[i];
 *   }
 * 
 * Single loop approach:
 *   for (int i = 0; i < n; i++) {
 *       ans[i] = nums[i];
 *       ans[i + n] = nums[i];
 *   }
 * 
 * Benefits:
 * - Fewer lines of code
 * - Single pass through nums
 * - Better cache locality
 * - Same time complexity O(n)
 * 
 * Step-by-Step Example:
 * 
 * Input: nums = [1,2,1]
 * n = 3
 * 
 * Initialize:
 *   ans = new int[6]  // [0,0,0,0,0,0]
 * 
 * i=0:
 *   ans[0] = nums[0] = 1
 *   ans[3] = nums[0] = 1
 *   ans = [1,0,0,1,0,0]
 * 
 * i=1:
 *   ans[1] = nums[1] = 2
 *   ans[4] = nums[1] = 2
 *   ans = [1,2,0,1,2,0]
 * 
 * i=2:
 *   ans[2] = nums[2] = 1
 *   ans[5] = nums[2] = 1
 *   ans = [1,2,1,1,2,1]
 * 
 * Return: [1,2,1,1,2,1] ✓
 * 
 * Why 2*n for Array Size?
 * 
 * Original array length: n
 * Concatenated: nums + nums = 2 arrays
 * Total elements: n + n = 2n
 * 
 * Example:
 *   nums = [1,2,3] (length 3)
 *   result = [1,2,3,1,2,3] (length 6)
 *   6 = 2 * 3 ✓
 * 
 * Index Safety:
 * 
 * Accessing ans[i + n]:
 *   Maximum i = n - 1
 *   Maximum index = (n-1) + n = 2n - 1
 *   Array size = 2n
 *   Valid indices: 0 to 2n-1 ✓
 * 
 * Example: n = 3
 *   ans size = 6
 *   Valid indices: 0,1,2,3,4,5
 *   Loop i = 0,1,2
 *   Maximum access: i+n = 2+3 = 5 ✓
 * 
 * Edge Cases:
 * 
 * 1. Single element:
 *    nums = [1]
 *    result = [1,1]
 *    Works correctly ✓
 * 
 * 2. Two elements:
 *    nums = [1,2]
 *    result = [1,2,1,2]
 *    Works correctly ✓
 * 
 * 3. Empty array not possible:
 *    Constraint: 1 <= n <= 1000
 *    No empty array case
 * 
 * Why Not System.arraycopy()?
 * 
 * Could use:
 *   System.arraycopy(nums, 0, ans, 0, n);      // First half
 *   System.arraycopy(nums, 0, ans, n, n);      // Second half
 * 
 * Comparison:
 *   arraycopy: slightly faster (native method)
 *   Manual loop: more explicit, easier to understand
 *   Both O(n) time
 * 
 * Your approach is clear and efficient!
 * 
 * Why Not Arrays.copyOf()?
 * 
 * Arrays.copyOf() creates new array of specified length:
 *   int[] ans = Arrays.copyOf(nums, 2 * n);
 *   // Now ans = [nums elements, 0s for rest]
 *   // Still need to fill second half manually
 * 
 * Not helpful for this problem.
 * 
 * Alternative Approaches:
 * 
 * 1. Two separate loops:
 *    for (int i = 0; i < n; i++) {
 *        ans[i] = nums[i];
 *    }
 *    for (int i = 0; i < n; i++) {
 *        ans[i + n] = nums[i];
 *    }
 *    Less efficient (two passes)
 * 
 * 2. Modulo arithmetic:
 *    for (int i = 0; i < 2 * n; i++) {
 *        ans[i] = nums[i % n];
 *    }
 *    Works but more complex
 *    Less readable
 * 
 * 3. Stream API:
 *    return IntStream.concat(
 *        IntStream.of(nums),
 *        IntStream.of(nums)
 *    ).toArray();
 *    Functional style
 *    Less efficient
 * 
 * Your single-loop approach is optimal!
 * 
 * Common Mistakes:
 * 
 * 1. Wrong array size:
 *    int[] ans = new int[n];  // Wrong! Too small
 *    Should be: new int[2 * n]
 * 
 * 2. Wrong second half index:
 *    ans[i + 1] = nums[i];  // Wrong!
 *    Should be: ans[i + n]
 * 
 * 3. Two loops (unnecessary):
 *    Less efficient than single loop
 *    More code
 * 
 * 4. Off-by-one in loop:
 *    for (int i = 0; i <= n; i++)  // Wrong!
 *    Should be: i < n
 * 
 * Pattern: Array Duplication
 * 
 * Use when:
 * - Need to repeat array elements
 * - Create concatenated sequences
 * - Duplicate data structures
 * - Cyclic patterns
 * 
 * Key techniques:
 * - Calculate target size (2n, 3n, etc.)
 * - Use offset indexing (i+n, i+2n, etc.)
 * - Single loop for efficiency
 * - Simple direct assignment
 * 
 * Similar problems:
 * - Shuffle the Array (1470)
 * - Build Array from Permutation (1920)
 * - Running Sum of 1d Array (1480)
 * - Create Target Array (1389)
 * 
 * Time Complexity: O(n)
 *   - Single loop through n elements
 *   - Two assignments per iteration: O(1) each
 *   - Total: O(n)
 *   - Optimal: must write 2n elements
 * 
 * Space Complexity: O(n)
 *   - New array of size 2n
 *   - Output doesn't count? Then O(1)
 *   - If counting output: O(n)
 *   - Only ans array allocated
 */
class Solution {
    public int[] getConcatenation(int[] nums) {
        // Get length of input array
        int n = nums.length;
        
        // Create result array of double size
        // Will hold: [nums] + [nums]
        int[] ans = new int[2 * n];
        
        // Single loop to fill both halves
        // More efficient than two separate loops
        for (int i = 0; i < n; i++) {
            // First half: copy element at position i
            ans[i] = nums[i];
            
            // Second half: copy same element at position i+n
            // This creates the concatenation effect
            ans[i + n] = nums[i];
        }
        
        // Return concatenated array
        return ans;
    }
}
