import java.util.*;

/**
 * LeetCode Problem 442: Find All Duplicates in an Array
 * 
 * In-place negation marking - O(n) time, O(1) space
 * 
 * Problem:
 * Find all numbers that appear twice in array.
 * Constraints:
 * - O(n) time
 * - O(1) space (excluding output)
 * - Numbers in range [1, n]
 * - Array length is n
 * 
 * Key Insight:
 * Use array indices as hash map!
 * - Numbers are 1 to n
 * - Indices are 0 to n-1
 * - Map number X to index X-1
 * - Mark visited by negating value
 * - If already negative → duplicate!
 * 
 * Why This Works:
 * 
 * Perfect mapping:
 *   Number 1 → Index 0
 *   Number 2 → Index 1
 *   Number 3 → Index 2
 *   ...
 *   Number n → Index n-1
 * 
 * State tracking:
 *   Positive value = not visited yet
 *   Negative value = visited once
 *   Already negative = visited twice (duplicate!)
 * 
 * Example: nums = [4,3,2,7,8,2,3,1]
 * 
 * Initial state:
 *   [4, 3, 2, 7, 8, 2, 3, 1]
 *    ↑
 *   Start here
 * 
 * i=0, nums[0]=4:
 *   index = 4-1 = 3
 *   nums[3] = 7 (positive, first time)
 *   Mark: nums[3] = -7
 *   [4, 3, 2, -7, 8, 2, 3, 1]
 * 
 * i=1, nums[1]=3:
 *   index = 3-1 = 2
 *   nums[2] = 2 (positive, first time)
 *   Mark: nums[2] = -2
 *   [4, 3, -2, -7, 8, 2, 3, 1]
 * 
 * i=2, nums[2]=-2 (now negative!):
 *   Use Math.abs: |-2| = 2
 *   index = 2-1 = 1
 *   nums[1] = 3 (positive, first time)
 *   Mark: nums[1] = -3
 *   [4, -3, -2, -7, 8, 2, 3, 1]
 * 
 * i=3, nums[3]=-7 (negative):
 *   Use Math.abs: |-7| = 7
 *   index = 7-1 = 6
 *   nums[6] = 3 (positive, first time)
 *   Mark: nums[6] = -3
 *   [4, -3, -2, -7, 8, 2, -3, 1]
 * 
 * i=4, nums[4]=8:
 *   index = 8-1 = 7
 *   nums[7] = 1 (positive, first time)
 *   Mark: nums[7] = -1
 *   [4, -3, -2, -7, 8, 2, -3, -1]
 * 
 * i=5, nums[5]=2:
 *   index = 2-1 = 1
 *   nums[1] = -3 (NEGATIVE! Already visited)
 *   Found duplicate: add index+1 = 1+1 = 2
 *   [4, -3, -2, -7, 8, 2, -3, -1]
 *   Result: [2]
 * 
 * i=6, nums[6]=-3 (negative):
 *   Use Math.abs: |-3| = 3
 *   index = 3-1 = 2
 *   nums[2] = -2 (NEGATIVE! Already visited)
 *   Found duplicate: add index+1 = 2+1 = 3
 *   [4, -3, -2, -7, 8, 2, -3, -1]
 *   Result: [2, 3]
 * 
 * i=7, nums[7]=-1 (negative):
 *   Use Math.abs: |-1| = 1
 *   index = 1-1 = 0
 *   nums[0] = 4 (positive, first time)
 *   Mark: nums[0] = -4
 *   [-4, -3, -2, -7, 8, 2, -3, -1]
 * 
 * Final Result: [2, 3]
 * 
 * Why Math.abs?
 * 
 * As we process, we negate values:
 * - nums[i] might be negative from earlier marking
 * - But we need original number to find index
 * - Math.abs recovers original value
 * 
 * Example:
 *   nums[3] = -7 (was negated)
 *   We need: 7 (to map to index 6)
 *   Math.abs(-7) = 7 ✓
 * 
 * Without Math.abs:
 *   nums[3] = -7
 *   index = -7 - 1 = -8
 *   ArrayIndexOutOfBoundsException!
 * 
 * Why Add index + 1?
 * 
 * When we find duplicate:
 * - We have index (0-based)
 * - Need original number (1-based)
 * - Reverse mapping: number = index + 1
 * 
 * Example:
 *   index = 1 → number = 2
 *   index = 2 → number = 3
 * 
 * Wrong: add Math.abs(nums[i])
 *   Could add same number multiple times
 *   Doesn't directly identify the duplicate number
 * 
 * Right: add index + 1
 *   index tells us which number duplicated
 * 
 * Why This Satisfies O(1) Space:
 * 
 * Space used:
 * - Input array: given (doesn't count)
 * - Output list: required (doesn't count)
 * - Variables: i, index (constant)
 * 
 * No extra data structures:
 * - No HashSet
 * - No extra arrays
 * - No recursion stack
 * 
 * Total: O(1) auxiliary space ✓
 * 
 * Alternative: HashSet (violates constraint)
 * 
 * Set<Integer> seen = new HashSet<>();
 * for (int num : nums) {
 *     if (!seen.add(num)) {
 *         result.add(num);
 *     }
 * }
 * 
 * Problems:
 * - HashSet takes O(n) space
 * - Violates O(1) space constraint
 * 
 * Alternative: Sorting (violates time)
 * 
 * Arrays.sort(nums);  // O(n log n)
 * for (int i = 1; i < nums.length; i++) {
 *     if (nums[i] == nums[i-1]) {
 *         result.add(nums[i]);
 *     }
 * }
 * 
 * Problems:
 * - Sorting takes O(n log n)
 * - Violates O(n) time constraint
 * 
 * Negation marking is OPTIMAL!
 * 
 * Edge Cases:
 * 
 * 1. No duplicates:
 *    [1,2,3,4] → []
 *    All values get marked once
 *    None are negative when checked
 * 
 * 2. All duplicates:
 *    [1,1,2,2] → [1,2]
 *    Each appears twice
 *    All found
 * 
 * 3. Single element:
 *    [1] → []
 *    Can't have duplicate
 * 
 * 4. Two same:
 *    [1,1] → [1]
 *    First marks, second finds
 * 
 * Related Problem: 448 (Find Disappeared Numbers)
 * 
 * Same technique, different question:
 * - 448: Which numbers never appeared?
 *   Check which indices stay positive
 * 
 * - 442: Which numbers appeared twice?
 *   Check which indices already negative
 * 
 * Both use:
 * - Index as hash
 * - Negation for marking
 * - O(n) time, O(1) space
 * 
 * Common Mistakes:
 * 
 * 1. Forgetting Math.abs:
 *    int index = nums[i] - 1;  // Wrong!
 *    If nums[i] negative, index is negative
 *    ArrayIndexOutOfBoundsException
 * 
 * 2. Adding wrong value:
 *    ans.add(nums[i]);  // Wrong!
 *    Should add index+1, not current value
 * 
 * 3. Negating current instead of target:
 *    nums[i] = -nums[i];  // Wrong!
 *    Should negate nums[index]
 * 
 * 4. Using >= instead of <:
 *    if (nums[index] >= 0)  // Wrong!
 *    Should check < 0 for negative
 * 
 * Pattern: Index as Hash with Negation
 * 
 * Use when:
 * - Numbers in specific range [1,n] or [0,n-1]
 * - Array size matches range
 * - Need O(1) space
 * - Can modify input
 * - Need to track "visited" state
 * 
 * Similar problems:
 * - Find All Numbers Disappeared (448)
 * - First Missing Positive (41)
 * - Set Mismatch (645)
 * - Find Duplicate Number (287)
 * 
 * Time Complexity: O(n)
 *   - Single pass through array
 *   - Each element: constant work
 *     - Math.abs: O(1)
 *     - Array access: O(1)
 *     - Negation: O(1)
 *   - Total: O(n)
 * 
 * Space Complexity: O(1)
 *   - No extra data structures
 *   - Only few variables
 *   - Modify input in-place
 *   - Output doesn't count toward space
 *   - Satisfies constraint!
 */
class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        // Result list to store duplicates
        List<Integer> ans = new ArrayList<>();

        // Process each element
        for (int i = 0; i < nums.length; i++) {
            // Get absolute value (in case already negated)
            // This gives us the original number
            // Map number to index: number 1 → index 0, etc.
            int index = Math.abs(nums[i]) - 1;

            // Check value at mapped index
            if (nums[index] < 0) {
                // Already negative = visited before
                // This is a duplicate!
                // Add the original number (index + 1)
                ans.add(index + 1);
            } else {
                // Positive = first time seeing this number
                // Mark as visited by negating
                nums[index] = -nums[index];
            }
        }

        return ans;
    }
}
