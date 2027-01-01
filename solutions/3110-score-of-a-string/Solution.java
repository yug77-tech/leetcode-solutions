/**
 * LeetCode Problem 3110: Score of a String
 * 
 * Adjacent Character ASCII Difference
 * 
 * Problem:
 * Calculate sum of absolute differences between ASCII values of adjacent characters.
 * 
 * Key Insight:
 * Simple iteration through adjacent pairs!
 * - Process each consecutive pair (i, i+1)
 * - Calculate absolute ASCII difference
 * - Sum all differences
 * 
 * Why This Works:
 * 
 * Adjacent = consecutive positions
 * 
 * Example: "hello"
 *   Indices: 0 1 2 3 4
 *   Chars:   h e l l o
 * 
 * Adjacent pairs:
 *   (0,1): h and e
 *   (1,2): e and l
 *   (2,3): l and l
 *   (3,4): l and o
 * 
 * Each pair processed exactly once!
 * 
 * ASCII Arithmetic in Java:
 * 
 * char is a numeric type (16-bit Unicode)
 * When used in arithmetic, automatically converts to int
 * 
 * Example:
 *   char c1 = 'a';  // 97
 *   char c2 = 'b';  // 98
 *   int diff = c1 - c2;  // 97 - 98 = -1
 * 
 * This automatic conversion is KEY to the solution!
 * 
 * Why Math.abs()?
 * 
 * Difference should represent distance (always positive)
 * 
 * Without abs:
 *   "ab": 'a' - 'b' = 97 - 98 = -1 ✗
 *   "ba": 'b' - 'a' = 98 - 97 = 1 ✗
 *   Different results for same distance!
 * 
 * With abs:
 *   "ab": |97 - 98| = |-1| = 1 ✓
 *   "ba": |98 - 97| = |1| = 1 ✓
 *   Same distance, consistent!
 * 
 * Loop Boundary: Why s.length() - 1?
 * 
 * CRITICAL: We access charAt(i+1)!
 * 
 * String length: n
 * Valid indices: 0 to n-1
 * 
 * Loop to i < n-1 means i goes from 0 to n-2:
 *   At i = n-2:
 *     charAt(n-2) ✓ (valid)
 *     charAt(n-1) ✓ (last character, valid)
 *   
 *   If we looped to i < n:
 *     At i = n-1:
 *       charAt(n-1) ✓
 *       charAt(n) ✗ (out of bounds!)
 * 
 * Example: "hello" (length 5)
 * 
 * Loop: i < 4
 *   i=0: chars[0] and chars[1] → 'h' and 'e' ✓
 *   i=1: chars[1] and chars[2] → 'e' and 'l' ✓
 *   i=2: chars[2] and chars[3] → 'l' and 'l' ✓
 *   i=3: chars[3] and chars[4] → 'l' and 'o' ✓
 *   i=4: condition false, exit
 * 
 * All 4 adjacent pairs processed!
 * 
 * Step-by-Step Example:
 * 
 * Input: "zaz"
 * 
 * ASCII values:
 *   'z' = 122
 *   'a' = 97
 *   'z' = 122
 * 
 * Initial:
 *   score = 0
 * 
 * i=0:
 *   charAt(0) = 'z' = 122
 *   charAt(1) = 'a' = 97
 *   diff = |122 - 97| = 25
 *   score = 0 + 25 = 25
 * 
 * i=1:
 *   charAt(1) = 'a' = 97
 *   charAt(2) = 'z' = 122
 *   diff = |97 - 122| = |-25| = 25
 *   score = 25 + 25 = 50
 * 
 * i=2:
 *   Loop condition: 2 < 2 (false)
 *   Exit loop
 * 
 * Return: 50 ✓
 * 
 * Edge Cases:
 * 
 * 1. Minimum length (2):
 *    "ab" → |97-98| = 1
 *    Loop runs once ✓
 * 
 * 2. Same characters:
 *    "aa" → |97-97| = 0
 *    Score is 0 ✓
 * 
 * 3. All same:
 *    "aaaa"
 *    Every pair: |97-97| = 0
 *    Total: 0 ✓
 * 
 * 4. Maximum distance:
 *    "az" → |97-122| = 25
 *    Maximum possible for lowercase ✓
 * 
 * Why Single Pass?
 * 
 * Each pair processed once:
 *   - No revisiting needed
 *   - No sorting required
 *   - No searching needed
 *   - Just accumulate as we go
 * 
 * This is optimal!
 * 
 * Common Mistakes:
 * 
 * 1. Wrong loop bound:
 *    for (int i = 0; i < s.length(); i++)  // Wrong!
 *    Causes IndexOutOfBoundsException
 * 
 * 2. Missing Math.abs():
 *    score += s.charAt(i) - s.charAt(i+1);  // Wrong!
 *    Can produce negative score
 * 
 * 3. Starting from 1:
 *    for (int i = 1; ...)  // Wrong!
 *    Skips first pair
 * 
 * 4. Off-by-one comparison:
 *    i <= s.length() - 1  // Wrong!
 *    Should be: i < s.length() - 1
 * 
 * Pattern: Adjacent Element Processing
 * 
 * Use when:
 * - Processing consecutive elements
 * - Pairwise operations
 * - Sliding window of size 2
 * - Difference calculations
 * 
 * Key techniques:
 * - Loop to length-1
 * - Access i and i+1
 * - Accumulator variable
 * - Math functions as needed
 * 
 * Similar problems:
 * - Maximum Ascending Subarray Sum
 * - Monotonic Array
 * - Count Hills and Valleys
 * - Array differences
 * 
 * Time Complexity: O(n)
 *   - Single pass through string
 *   - Process n-1 pairs
 *   - Each pair: O(1) operations
 *   - charAt(): O(1)
 *   - Math.abs(): O(1)
 *   - Total: O(n)
 * 
 * Space Complexity: O(1)
 *   - Only score variable (int)
 *   - No extra arrays or data structures
 *   - Constant space regardless of input size
 */
class Solution {
    public int scoreOfString(String s) {
        // Initialize score accumulator
        int score = 0;
        
        // Process all adjacent pairs
        // Loop stops at length-1 to safely access i+1
        for (int i = 0; i < s.length() - 1; i++) {
            // Get ASCII difference between adjacent characters
            // charAt(i) - charAt(i+1) gives signed difference
            // Math.abs() converts to absolute (positive) value
            // Accumulate into total score
            score += Math.abs(s.charAt(i) - s.charAt(i + 1));
        }
        
        // Return total score (sum of all differences)
        return score;
    }
}
