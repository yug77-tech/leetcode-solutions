/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

/**
 * LeetCode Problem 278: First Bad Version
 * 
 * Binary Search on Monotonic Property
 * 
 * Problem:
 * Find first bad version that causes all following versions to be bad.
 * Minimize API calls to isBadVersion().
 * 
 * Key Insight:
 * This is binary search on a sorted/monotonic sequence!
 * 
 * Pattern:
 *   [good, good, good, BAD, bad, bad, bad]
 *                      ↑
 *                  Find this!
 * 
 * Once a version is bad, ALL following versions are bad.
 * This creates a monotonic property:
 *   - Left side: all good
 *   - Right side: all bad
 *   - Boundary: first bad version
 * 
 * Why Binary Search?
 * 
 * Linear search:
 *   for (int i = 1; i <= n; i++) {
 *       if (isBadVersion(i)) return i;
 *   }
 *   Time: O(n)
 *   API calls: potentially n calls
 * 
 * Binary search:
 *   Eliminate half the search space each iteration
 *   Time: O(log n)
 *   API calls: at most log₂(n) calls
 * 
 * Example: n = 8, first bad = 4
 * 
 * Versions: [1, 2, 3, 4, 5, 6, 7, 8]
 * Status:   [G, G, G, B, B, B, B, B]
 *                      ↑
 * 
 * Linear search: up to 4 calls
 * Binary search: log₂(8) = 3 calls
 * 
 * For n = 1,000,000:
 *   Linear: up to 1,000,000 calls
 *   Binary: log₂(1,000,000) ≈ 20 calls
 * 
 * HUGE difference!
 * 
 * Binary Search Mechanics:
 * 
 * Initialize:
 *   left = 1 (first version)
 *   right = n (last version)
 * 
 * Loop while left < right:
 *   mid = left + (right - left) / 2
 *   
 *   if isBadVersion(mid):
 *     First bad is at mid or earlier
 *     Search left half: right = mid
 *     (Don't exclude mid, might be the answer!)
 *   
 *   else (mid is good):
 *     First bad is after mid
 *     Search right half: left = mid + 1
 *     (Exclude mid, it's good)
 * 
 * Why left + (right - left) / 2?
 * 
 * CRITICAL: Prevents integer overflow!
 * 
 * Wrong:
 *   mid = (left + right) / 2
 *   If left = 2,000,000,000 and right = 2,000,000,000:
 *     left + right = 4,000,000,000
 *     Exceeds Integer.MAX_VALUE (2,147,483,647)
 *     Integer overflow → negative or wrong value!
 * 
 * Right:
 *   mid = left + (right - left) / 2
 *   = left + difference / 2
 *   = left + offset
 *   No overflow risk!
 * 
 * Example calculation:
 *   left = 1, right = 8
 *   mid = 1 + (8 - 1) / 2
 *       = 1 + 7 / 2
 *       = 1 + 3
 *       = 4 ✓
 * 
 * Why left < right, not left <= right?
 * 
 * This is "find leftmost" binary search variant!
 * 
 * With left < right:
 *   Loop exits when left == right
 *   At that point, left (and right) point to answer
 *   Clean exit condition
 * 
 * With left <= right:
 *   Need additional logic
 *   Can miss edge cases
 *   More complex
 * 
 * Why right = mid (not mid - 1)?
 * 
 * CRITICAL: mid might BE the first bad version!
 * 
 * If we do right = mid - 1:
 *   Might exclude the answer
 * 
 * Example:
 *   [G, G, B, B]
 *   left = 1, right = 4, mid = 2
 *   isBadVersion(2) = false (good)
 *   left = mid + 1 = 3 ✓
 *   
 *   left = 3, right = 4, mid = 3
 *   isBadVersion(3) = true (bad!)
 *   right = mid = 3 ✓ (keep it!)
 *   
 *   left = 3, right = 3
 *   Exit: return 3 ✓
 * 
 * If we used right = mid - 1:
 *   right = 2
 *   Would miss answer (3)!
 * 
 * Why left = mid + 1 (not mid)?
 * 
 * Because mid is confirmed GOOD!
 * Can safely exclude it.
 * 
 * Example Execution:
 * 
 * n = 5, first bad = 4
 * Versions: [1, 2, 3, 4, 5]
 * Status:   [G, G, G, B, B]
 * 
 * Initial:
 *   left = 1, right = 5
 * 
 * ─────────────────────
 * Iteration 1:
 *   mid = 1 + (5 - 1) / 2 = 1 + 2 = 3
 *   isBadVersion(3) = false (good)
 *   left = 3 + 1 = 4
 *   
 *   State: left = 4, right = 5
 * 
 * ─────────────────────
 * Iteration 2:
 *   mid = 4 + (5 - 4) / 2 = 4 + 0 = 4
 *   isBadVersion(4) = true (bad!)
 *   right = 4
 *   
 *   State: left = 4, right = 4
 * 
 * ─────────────────────
 * Condition: left < right?
 *   4 < 4 = false
 *   Exit loop
 * 
 * Return: left = 4 ✓
 * 
 * API calls: 2 (optimal!)
 * 
 * Edge Cases:
 * 
 * 1. First version is bad:
 *    n = 5, first bad = 1
 *    [B, B, B, B, B]
 *    mid = 3, bad → right = 3
 *    mid = 2, bad → right = 2
 *    mid = 1, bad → right = 1
 *    Return: 1 ✓
 * 
 * 2. Last version is first bad:
 *    n = 5, first bad = 5
 *    [G, G, G, G, B]
 *    mid = 3, good → left = 4
 *    mid = 4, good → left = 5
 *    Return: 5 ✓
 * 
 * 3. Only one version:
 *    n = 1
 *    left = 1, right = 1
 *    Loop doesn't run
 *    Return: 1 ✓
 * 
 * 4. Two versions:
 *    n = 2, first bad = 2
 *    [G, B]
 *    mid = 1, good → left = 2
 *    Return: 2 ✓
 * 
 * All work correctly!
 * 
 * Why This Is Optimal:
 * 
 * Must check at least log₂(n) versions:
 *   Each check eliminates half the possibilities
 *   Cannot do better than binary search
 *   O(log n) is optimal!
 * 
 * Common Mistakes:
 * 
 * 1. Integer overflow:
 *    mid = (left + right) / 2  // Wrong!
 *    Should: left + (right - left) / 2
 * 
 * 2. Wrong boundary update:
 *    if (isBadVersion(mid)) {
 *        right = mid - 1;  // Wrong! Excludes answer
 *    }
 *    Should: right = mid
 * 
 * 3. Wrong loop condition:
 *    while (left <= right) {  // More complex
 *        // Need extra logic
 *    }
 *    Better: while (left < right)
 * 
 * 4. Wrong return:
 *    return mid;  // Wrong! mid not defined after loop
 *    Should: return left (or right, they're equal)
 * 
 * 5. Starting from 0:
 *    int left = 0;  // Wrong! Versions start at 1
 *    Should: int left = 1
 * 
 * Pattern: Binary Search on Monotonic Property
 * 
 * Use when:
 * - Sorted or monotonic sequence
 * - Looking for boundary/threshold
 * - Can eliminate half each step
 * - Need to minimize checks/comparisons
 * 
 * Similar problems:
 * - Search Insert Position (35)
 * - Find Minimum in Rotated Sorted Array
 * - Sqrt(x)
 * - Guess Number Higher or Lower
 * - Search in Rotated Sorted Array
 * 
 * Key techniques:
 * - Overflow-safe mid calculation
 * - Preserve potential answer (right = mid)
 * - Exclude confirmed wrong (left = mid + 1)
 * - Exit when left == right
 * 
 * Time Complexity: O(log n)
 *   - Binary search reduces by half each time
 *   - At most log₂(n) iterations
 *   - Each iteration: O(1) operations + 1 API call
 *   - Total: O(log n)
 * 
 * Space Complexity: O(1)
 *   - Only three variables: left, right, mid
 *   - No recursion
 *   - No extra data structures
 *   - Constant space
 * 
 * API Calls: O(log n)
 *   - One call per iteration
 *   - At most log₂(n) calls
 *   - Minimizes API usage as required!
 */
public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        // Initialize search range
        // left: first version (versions start at 1, not 0)
        int left = 1;
        
        // right: last version
        int right = n;
        
        // Binary search for first bad version
        // Loop until left and right converge
        while (left < right) {
            // Calculate middle point
            // IMPORTANT: Use left + (right - left) / 2 to avoid overflow
            // NOT (left + right) / 2
            int mid = left + (right - left) / 2;
            
            // Check if middle version is bad
            if (isBadVersion(mid)) {
                // mid is bad, so first bad is at mid or earlier
                // Search left half (including mid)
                // CRITICAL: right = mid, NOT mid - 1
                // Because mid might BE the first bad version!
                right = mid;
            } else {
                // mid is good, so first bad is after mid
                // Search right half (excluding mid)
                // Safe to use mid + 1 because mid is confirmed good
                left = mid + 1;
            }
        }
        
        // When loop exits, left == right
        // Both point to the first bad version
        // Can return either left or right
        return left;
    }
}
