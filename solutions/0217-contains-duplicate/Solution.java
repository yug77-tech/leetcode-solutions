import java.util.HashSet;

/**
 * LeetCode Problem 217: Contains Duplicate
 * 
 * Hash Set for Duplicate Detection
 * 
 * Problem:
 * Return true if any value appears at least twice.
 * Return false if all elements are distinct.
 * 
 * Key Insight:
 * Use HashSet to track seen elements!
 * - HashSet provides O(1) average lookup
 * - If element already in set → duplicate found
 * - Otherwise, add to set and continue
 * 
 * Why HashSet?
 * 
 * HashSet characteristics:
 * - Stores unique elements only
 * - O(1) average time for add/contains
 * - Perfect for "have we seen this before?" questions
 * 
 * Algorithm:
 * 1. Create empty HashSet
 * 2. For each element:
 *    - Check if already in set
 *    - If yes: duplicate found, return true
 *    - If no: add to set, continue
 * 3. If loop completes: no duplicates, return false
 * 
 * Example Execution:
 * 
 * Input: nums = [1,2,3,1]
 * 
 * Initial:
 *   seen = {}
 * 
 * i=0, num=1:
 *   seen.contains(1)? false
 *   seen.add(1)
 *   seen = {1}
 * 
 * i=1, num=2:
 *   seen.contains(2)? false
 *   seen.add(2)
 *   seen = {1, 2}
 * 
 * i=2, num=3:
 *   seen.contains(3)? false
 *   seen.add(3)
 *   seen = {1, 2, 3}
 * 
 * i=3, num=1:
 *   seen.contains(1)? TRUE
 *   Return true ✓
 * 
 * Early Exit Optimization:
 * 
 * As soon as we find a duplicate, return immediately!
 * No need to check remaining elements.
 * 
 * Example:
 *   [1,2,3,1,5,6,7,8,9]
 *   Duplicate found at index 3
 *   Return true
 *   Never check indices 4-8 ✓
 * 
 * Why Not Sorting?
 * 
 * Alternative: Sort then check adjacent elements
 * 
 * Arrays.sort(nums);  // O(n log n)
 * for (int i = 0; i < nums.length - 1; i++) {
 *     if (nums[i] == nums[i + 1]) {
 *         return true;
 *     }
 * }
 * return false;
 * 
 * Problems:
 * - O(n log n) time (slower than O(n))
 * - Modifies input array
 * - More complex
 * 
 * HashSet approach is faster and cleaner!
 * 
 * Why Not Nested Loops?
 * 
 * Brute force:
 * for (int i = 0; i < nums.length; i++) {
 *     for (int j = i + 1; j < nums.length; j++) {
 *         if (nums[i] == nums[j]) {
 *             return true;
 *         }
 *     }
 * }
 * 
 * Problems:
 * - O(n²) time complexity
 * - Very slow for large arrays
 * - Unnecessary when HashSet exists
 * 
 * Why Check Then Add (Not Add Then Check)?
 * 
 * Current approach:
 *   if (seen.contains(num)) return true;  // Check first
 *   seen.add(num);                        // Then add
 * 
 * Why not:
 *   if (!seen.add(num)) return true;      // Add returns false if duplicate
 * 
 * Both work! But current approach is more explicit:
 * - Clear intention: "check if seen"
 * - Easier to understand
 * - Same performance
 * 
 * Alternative compact version is valid too!
 * 
 * Edge Cases:
 * 
 * 1. Empty array:
 *    [] → false (no duplicates in empty)
 *    Wait, constraint: 1 <= nums.length
 *    No empty array case!
 * 
 * 2. Single element:
 *    [1] → false (can't have duplicate)
 *    Loop runs once, adds 1, completes
 *    Return false ✓
 * 
 * 3. All same:
 *    [1,1,1,1]
 *    First 1 added
 *    Second 1 found → return true ✓
 * 
 * 4. All distinct:
 *    [1,2,3,4,5]
 *    All added to set
 *    Loop completes
 *    Return false ✓
 * 
 * 5. Duplicate at end:
 *    [1,2,3,4,5,1]
 *    Checks all elements
 *    Finds 1 at end
 *    Return true ✓
 * 
 * Enhanced One-Liner Alternative:
 * 
 * public boolean containsDuplicate(int[] nums) {
 *     return nums.length != new HashSet<>(Arrays.asList(nums)).size();
 * }
 * 
 * Wait, doesn't work with int[]!
 * Arrays.asList() doesn't work with primitives.
 * 
 * With Java 8+ streams:
 * public boolean containsDuplicate(int[] nums) {
 *     return nums.length != Arrays.stream(nums)
 *                                 .boxed()
 *                                 .collect(Collectors.toSet())
 *                                 .size();
 * }
 * 
 * Works but:
 * - Less efficient (always processes all elements)
 * - No early exit
 * - More memory (stores entire set)
 * - Less readable
 * 
 * Your approach is better!
 * 
 * Why Not HashMap?
 * 
 * Could use HashMap<Integer, Integer> to count:
 * 
 * Map<Integer, Integer> count = new HashMap<>();
 * for (int num : nums) {
 *     count.put(num, count.getOrDefault(num, 0) + 1);
 *     if (count.get(num) > 1) return true;
 * }
 * 
 * But unnecessary complexity:
 * - Don't need counts, just presence
 * - HashSet simpler and sufficient
 * - Same time/space complexity
 * 
 * HashSet is the right tool!
 * 
 * Memory Usage:
 * 
 * Best case: all distinct
 *   HashSet stores all n elements
 *   O(n) space
 * 
 * Best case: immediate duplicate
 *   [1, 1, ...]
 *   HashSet stores 1 element
 *   Return after 2 iterations
 *   O(1) space used
 * 
 * Early exit can save both time and space!
 * 
 * Common Mistakes:
 * 
 * 1. Not importing HashSet:
 *    Compilation error
 *    Must import java.util.HashSet
 * 
 * 2. Wrong return logic:
 *    if (seen.contains(num)) return false;  // Wrong!
 *    Should return true when duplicate found
 * 
 * 3. Not adding to set:
 *    if (seen.contains(num)) return true;
 *    // Forgot: seen.add(num);
 *    Never finds duplicates!
 * 
 * 4. Adding before checking:
 *    seen.add(num);
 *    if (seen.contains(num)) return true;
 *    Always true after add!
 * 
 * 5. Using equals() instead of contains():
 *    Less idiomatic
 *    contains() is clearer
 * 
 * Pattern: Set-Based Duplicate Detection
 * 
 * Use when:
 * - Need to check for duplicates
 * - Need to track seen elements
 * - Fast lookup required
 * - Order doesn't matter
 * 
 * Key techniques:
 * - HashSet for O(1) lookup
 * - Early exit on first duplicate
 * - Simple contains() check
 * - Add only if not found
 * 
 * Similar problems:
 * - Contains Duplicate II (219) - with distance constraint
 * - Contains Duplicate III (220) - with value constraint
 * - Single Number (136)
 * - Find All Duplicates (442)
 * - Find All Numbers Disappeared (448)
 * - Intersection of Two Arrays (349)
 * 
 * Time Complexity: O(n)
 *   - Worst case: check all n elements
 *   - Each contains(): O(1) average
 *   - Each add(): O(1) average
 *   - Total: O(n) average
 *   - Worst case (hash collisions): O(n²) but rare
 * 
 * Space Complexity: O(n)
 *   - HashSet stores up to n elements
 *   - Best case (early duplicate): O(1)
 *   - Worst case (all distinct): O(n)
 *   - Average: O(n)
 */
class Solution {
    public boolean containsDuplicate(int[] nums) {
        // Create HashSet to track elements we've seen
        // HashSet provides O(1) average time for lookup
        HashSet<Integer> seen = new HashSet<>();
        
        // Check each element in array
        for (int num : nums) {
            // If we've seen this element before, duplicate found!
            if (seen.contains(num)) {
                return true;  // Early exit on first duplicate
            }
            
            // First time seeing this element, add to set
            seen.add(num);
        }
        
        // Checked all elements, no duplicates found
        return false;
    }
}
