/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

/**
 * LeetCode Problem 2: Add Two Numbers
 * 
 * Linked List Digit Addition with Carry
 * 
 * Problem:
 * Add two numbers represented as linked lists (digits in reverse order).
 * 
 * Key Insight:
 * Elementary school addition, but left-to-right!
 * - Digits in reverse order (least significant first)
 * - Add digit by digit
 * - Track carry
 * - Continue until both lists exhausted and no carry
 * 
 * Why Reverse Order Helps:
 * 
 * Normal addition (342 + 465):
 *   3 4 2
 * + 4 6 5
 * ───────
 *   8 0 7
 *   ↑ start from rightmost (least significant)
 * 
 * Linked lists in reverse:
 *   l1: 2 → 4 → 3  (represents 342)
 *   l2: 5 → 6 → 4  (represents 465)
 *       ↑ head is least significant digit
 * 
 * Perfect! Can process left-to-right:
 *   Position 0: 2 + 5 = 7
 *   Position 1: 4 + 6 = 10 (digit 0, carry 1)
 *   Position 2: 3 + 4 + 1 = 8
 *   Result: 7 → 0 → 8 ✓
 * 
 * Example Execution:
 * 
 * l1 = [2,4,3]  (342)
 * l2 = [5,6,4]  (465)
 * Expected: [7,0,8]  (807)
 * 
 * Initial state:
 *   dummy → null
 *   curr = dummy
 *   carry = 0
 * 
 * Iteration 1:
 *   sum = 0 (carry)
 *   l1.val = 2 → sum = 2
 *   l2.val = 5 → sum = 7
 *   carry = 7 / 10 = 0
 *   digit = 7 % 10 = 7
 *   
 *   Create: 7
 *   dummy → 7
 *           ↑
 *         curr
 *   
 *   l1 moves to 4
 *   l2 moves to 6
 * 
 * Iteration 2:
 *   sum = 0 (carry)
 *   l1.val = 4 → sum = 4
 *   l2.val = 6 → sum = 10
 *   carry = 10 / 10 = 1
 *   digit = 10 % 10 = 0
 *   
 *   Create: 0
 *   dummy → 7 → 0
 *               ↑
 *             curr
 *   
 *   l1 moves to 3
 *   l2 moves to 4
 * 
 * Iteration 3:
 *   sum = 1 (carry)
 *   l1.val = 3 → sum = 4
 *   l2.val = 4 → sum = 8
 *   carry = 8 / 10 = 0
 *   digit = 8 % 10 = 8
 *   
 *   Create: 8
 *   dummy → 7 → 0 → 8
 *                   ↑
 *                 curr
 *   
 *   l1 moves to null
 *   l2 moves to null
 * 
 * Check condition:
 *   l1 = null
 *   l2 = null
 *   carry = 0
 *   All false → exit loop
 * 
 * Return: dummy.next = 7 → 0 → 8 ✓
 * 
 * Why Dummy Node?
 * 
 * Makes code cleaner by avoiding special case for first node.
 * 
 * Without dummy:
 *   ListNode head = null;
 *   ListNode curr = null;
 *   
 *   // First iteration: special case
 *   if (head == null) {
 *       head = new ListNode(digit);
 *       curr = head;
 *   } else {
 *       curr.next = new ListNode(digit);
 *       curr = curr.next;
 *   }
 *   // Complex!
 * 
 * With dummy:
 *   ListNode dummy = new ListNode(0);
 *   ListNode curr = dummy;
 *   
 *   // All iterations: same code
 *   curr.next = new ListNode(digit);
 *   curr = curr.next;
 *   
 *   return dummy.next;  // Skip dummy
 *   // Clean!
 * 
 * Why Three Conditions?
 * 
 * while (l1 != null || l2 != null || carry != 0)
 * 
 * Need to handle three scenarios:
 * 
 * 1. l1 has more digits:
 *    l1 = [1,2,3]
 *    l2 = [4,5]
 *    After processing 1+4 and 2+5, need to process 3
 * 
 * 2. l2 has more digits:
 *    l1 = [1,2]
 *    l2 = [3,4,5]
 *    After processing 1+3 and 2+4, need to process 5
 * 
 * 3. Carry remains after both exhausted:
 *    l1 = [9]
 *    l2 = [9]
 *    9 + 9 = 18 → digit 8, carry 1
 *    After processing, carry = 1
 *    Need extra node: [8,1]
 * 
 * Missing any condition → bugs!
 * 
 * Carry Mechanics:
 * 
 * When adding two digits:
 *   sum = digit1 + digit2 + carry
 *   new_digit = sum % 10  (ones place)
 *   new_carry = sum / 10  (tens place, 0 or 1)
 * 
 * Examples:
 *   2 + 5 + 0 = 7
 *     digit = 7 % 10 = 7
 *     carry = 7 / 10 = 0
 * 
 *   9 + 9 + 0 = 18
 *     digit = 18 % 10 = 8
 *     carry = 18 / 10 = 1
 * 
 *   9 + 9 + 1 = 19
 *     digit = 19 % 10 = 9
 *     carry = 19 / 10 = 1
 * 
 * Edge Case: Final Carry
 * 
 * Example: l1 = [9,9], l2 = [1]
 * Represents: 99 + 1 = 100
 * 
 * Step 1: 9 + 1 = 10 → digit 0, carry 1
 * Step 2: 9 + 0 + 1 = 10 → digit 0, carry 1
 * Step 3: 0 + 0 + 1 = 1 → digit 1, carry 0
 *         ↑ Both lists exhausted but carry remains!
 * 
 * Result: [0,0,1] ✓
 * 
 * Without carry condition:
 *   Loop exits after step 2
 *   Result: [0,0] ✗ WRONG!
 * 
 * This is why "carry != 0" is critical!
 * 
 * Different Length Lists:
 * 
 * Example: l1 = [9,9,9,9,9,9,9], l2 = [9,9,9,9]
 * 
 * First 4 iterations: both have values
 * Next 3 iterations: only l1 has values
 * 
 * Code handles gracefully:
 *   if (l1 != null) {
 *       sum += l1.val;  // Add if exists
 *       l1 = l1.next;
 *   }
 *   // If l1 is null, just skip
 * 
 * No special logic needed!
 * 
 * Common Mistakes:
 * 
 * 1. Missing carry check:
 *    while (l1 != null || l2 != null)  // Wrong!
 *    Final carry lost
 * 
 * 2. Not checking null:
 *    sum += l1.val;  // NPE if l1 is null
 *    Must check: if (l1 != null)
 * 
 * 3. Not moving pointers:
 *    if (l1 != null) {
 *        sum += l1.val;
 *        // Forgot: l1 = l1.next;
 *    }
 *    Infinite loop!
 * 
 * 4. Returning dummy:
 *    return dummy;  // Wrong!
 *    Should return dummy.next
 * 
 * 5. Wrong digit calculation:
 *    digit = sum / 10;  // Wrong!
 *    Should be: sum % 10
 * 
 * Pattern: Linked List Arithmetic
 * 
 * Use when:
 * - Numbers represented as linked lists
 * - Digit-by-digit operations
 * - Need to handle carry/borrow
 * - Variable length numbers
 * 
 * Key techniques:
 * - Dummy node for clean code
 * - Track carry through iterations
 * - Handle different lengths
 * - Three-condition loop
 * 
 * Similar problems:
 * - Add Two Numbers II (445) - digits not reversed
 * - Plus One Linked List (369)
 * - Multiply Strings (43)
 * - Add Strings (415)
 * 
 * Time Complexity: O(max(m, n))
 *   - m = length of l1
 *   - n = length of l2
 *   - Process each digit once
 *   - Plus one extra for final carry (if exists)
 *   - Total: O(max(m, n))
 * 
 * Space Complexity: O(max(m, n))
 *   - New list of length max(m, n) or max(m, n) + 1
 *   - Each digit becomes a node
 *   - If not counting output: O(1)
 *   - Only variables: dummy, curr, carry, sum
 */
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        // Dummy node simplifies code (avoid special case for first node)
        ListNode dummy = new ListNode(0);
        
        // Current pointer to build result list
        ListNode curr = dummy;
        
        // Carry starts at 0
        int carry = 0;

        // Continue while:
        // 1. l1 has more digits, OR
        // 2. l2 has more digits, OR
        // 3. carry remains (need extra digit)
        while (l1 != null || l2 != null || carry != 0) {
            // Start with carry from previous iteration
            int sum = carry;

            // Add l1's digit if it exists
            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next;  // Move to next digit
            }

            // Add l2's digit if it exists
            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next;  // Move to next digit
            }

            // Calculate new carry (0 or 1)
            // If sum >= 10, carry = 1
            // If sum < 10, carry = 0
            carry = sum / 10;
            
            // Create new node with ones digit (0-9)
            curr.next = new ListNode(sum % 10);
            
            // Move current pointer to new node
            curr = curr.next;
        }

        // Return result list (skip dummy node)
        return dummy.next;
    }
}
