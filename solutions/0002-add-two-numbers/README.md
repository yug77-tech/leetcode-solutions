# 2. Add Two Numbers

**Difficulty:** Medium

## Problem Description

You are given two **non-empty** linked lists representing two non-negative integers. The digits are stored in **reverse order**, and each of their nodes contains a single digit. Add the two numbers and return the sum as a linked list.

You may assume the two numbers do not contain any leading zero, except the number 0 itself.

## Examples

**Example 1:**
```
Input: l1 = [2,4,3], l2 = [5,6,4]
Output: [7,0,8]
Explanation: 342 + 465 = 807

Visual:
  2 → 4 → 3        (represents 342)
  5 → 6 → 4        (represents 465)
  ─────────
  7 → 0 → 8        (represents 807)
```

**Example 2:**
```
Input: l1 = [0], l2 = [0]
Output: [0]
```

**Example 3:**
```
Input: l1 = [9,9,9,9,9,9,9], l2 = [9,9,9,9]
Output: [8,9,9,9,0,0,0,1]
Explanation: 9999999 + 9999 = 10009998

Visual:
  9 → 9 → 9 → 9 → 9 → 9 → 9     (7 nines)
  9 → 9 → 9 → 9                 (4 nines)
  ─────────────────────────
  8 → 9 → 9 → 9 → 0 → 0 → 0 → 1
```

## Constraints

- The number of nodes in each linked list is in the range `[1, 100]`.
- `0 <= Node.val <= 9`
- It is guaranteed that the list represents a number that does not have leading zeros.

## Solution Approach

This is a **classic digit-by-digit addition with carry**, just like elementary school math but working left-to-right (since digits are reversed)!

### Digit Addition with Carry (Provided Solution)

**The Key Insight:**
- Digits already in reverse order (least significant first)
- Process simultaneously from both lists
- Track carry for next digit
- Handle different lengths elegantly

**Why This Works:**
- Addition from right to left (least significant first)
- But list is reversed, so we go left to right naturally!
- Carry propagates forward through list
- Continue until both lists exhausted AND carry is 0

**Visual Example:**

```
Problem: 342 + 465 = 807

Lists (reversed):
  l1: 2 → 4 → 3
  l2: 5 → 6 → 4

Step-by-step:

Initial:
  dummy → null
  curr = dummy
  carry = 0

─────────────────────
Step 1: Add first digits
  l1.val = 2
  l2.val = 5
  carry = 0
  sum = 0 + 2 + 5 = 7
  
  New node: 7 (sum % 10)
  New carry: 0 (sum / 10)
  
  dummy → 7
          ↑
        curr
  
  Move: l1 = l1.next (4)
        l2 = l2.next (6)
        curr = curr.next

─────────────────────
Step 2: Add second digits
  l1.val = 4
  l2.val = 6
  carry = 0
  sum = 0 + 4 + 6 = 10
  
  New node: 0 (10 % 10)
  New carry: 1 (10 / 10)
  
  dummy → 7 → 0
              ↑
            curr
  
  Move: l1 = l1.next (3)
        l2 = l2.next (4)
        curr = curr.next

─────────────────────
Step 3: Add third digits
  l1.val = 3
  l2.val = 4
  carry = 1
  sum = 1 + 3 + 4 = 8
  
  New node: 8 (8 % 10)
  New carry: 0 (8 / 10)
  
  dummy → 7 → 0 → 8
                  ↑
                curr
  
  Move: l1 = l1.next (null)
        l2 = l2.next (null)
        curr = curr.next

─────────────────────
Step 4: Check termination
  l1 = null
  l2 = null
  carry = 0
  
  All conditions false → exit loop

Result: dummy.next = 7 → 0 → 8 ✓
```

### Algorithm Steps

```java
1. Create dummy node (simplifies edge cases)
2. Initialize carry = 0
3. While either list has nodes OR carry exists:
   a. Start with sum = carry
   b. If l1 exists: add l1.val, move l1
   c. If l2 exists: add l2.val, move l2
   d. Calculate new carry: sum / 10
   e. Create node with digit: sum % 10
   f. Move curr pointer
4. Return dummy.next (skip dummy)
```

### Why Dummy Node?

**Without dummy:**
```java
// Complex: need to handle first node specially
ListNode head = null;
ListNode curr = null;

if (/* first iteration */) {
    head = new ListNode(sum % 10);
    curr = head;
} else {
    curr.next = new ListNode(sum % 10);
    curr = curr.next;
}
// Messy!
```

**With dummy:**
```java
// Clean: uniform treatment
ListNode dummy = new ListNode(0);
ListNode curr = dummy;

curr.next = new ListNode(sum % 10);
curr = curr.next;
// Always works!

return dummy.next;  // Skip dummy
```

### Why Three Conditions in Loop?

```java
while (l1 != null || l2 != null || carry != 0)
```

**Three scenarios:**

1. **l1 has more digits:** `l1 != null`
   ```
   l1: 1 → 2 → 3
   l2: 4 → 5
   Need to process 3
   ```

2. **l2 has more digits:** `l2 != null`
   ```
   l1: 1 → 2
   l2: 3 → 4 → 5
   Need to process 5
   ```

3. **Carry remains after both exhausted:** `carry != 0`
   ```
   l1: 9
   l2: 9
   sum = 18 → digit 8, carry 1
   Need extra node for carry!
   Result: 8 → 1
   ```

All three conditions ensure completeness!

### Carry Mechanics

**How carry works:**

```
Example: 9 + 7 = 16

sum = 9 + 7 = 16
digit = sum % 10 = 16 % 10 = 6
carry = sum / 10 = 16 / 10 = 1

Next iteration:
sum = carry + ... = 1 + ...
```

**Example with chain:**
```
  9 9 9
+ 0 0 1
───────

Position 0: 9+0 = 9, carry 0
Position 1: 9+0 = 9, carry 0  
Position 2: 9+1 = 10, digit 0, carry 1
Position 3: carry 1 remains
Result: 9 → 9 → 0 → 1
```

## Complexity Analysis

### Digit Addition (Provided):

- **Time Complexity:** O(max(m, n))
  - m = length of l1
  - n = length of l2
  - Process each digit once
  - Plus one extra for carry (if needed)
  - Overall: O(max(m, n))

- **Space Complexity:** O(max(m, n))
  - New list of max(m, n) + 1 nodes
  - Not counting output (required)
  - If counting output: O(max(m, n))
  - Variables only: O(1)

## Edge Cases Handled

✓ **Same length:** [2,4,3] + [5,6,4] = [7,0,8]  
✓ **Different length:** [9,9,9,9,9,9,9] + [9,9,9,9]  
✓ **Single digits:** [5] + [5] = [0,1]  
✓ **Zero:** [0] + [0] = [0]  
✓ **Final carry:** [9] + [1] creates carry  
✓ **Multiple carries:** Chain of 9's  

## Pattern Recognition

This problem teaches **Linked List Digit Arithmetic**:

**Use this pattern when:**
- Adding/subtracting numbers as linked lists
- Need to handle carry/borrow
- Numbers in reverse or forward order
- Variable length numbers

**Key techniques:**
- Dummy node for clean code
- Track carry through iterations
- Handle different lengths gracefully
- Three-condition loop

**Similar problems:**
- Add Two Numbers II (445) - digits in forward order
- Plus One Linked List (369)
- Multiply Two Numbers (represented as lists)
- Subtract Two Numbers

## Key Insights

✓ **Reverse order** - Simplifies addition (start from least significant)  
✓ **Dummy node** - Avoids special casing first node  
✓ **Carry tracking** - Essential for correct addition  
✓ **Three conditions** - Handles all edge cases elegantly  
✓ **Modulo/division** - Extracts digit and carry cleanly  
✓ **Null safety** - Checks before accessing values  

## Why Reverse Order Helps

**Addition rules:**
- Start from least significant digit (rightmost)
- Carry propagates left

**Reverse order:**
```
Normal:  342 = 3 → 4 → 2
Reversed: 342 = 2 → 4 → 3
                ↑ start here (least significant)
```

**Perfect for iteration:**
- Start at list head
- Process least significant first
- Natural left-to-right processing
- Carry flows naturally through list

**If digits were forward:**
- Would need to reverse first OR
- Use recursion/stack
- More complex!

## Common Mistakes to Avoid

❌ **Missing carry condition**
```java
// Wrong: misses final carry
while (l1 != null || l2 != null) {
    // ... carry = 1 at end
    // Loop exits, carry lost!
}

// Right: includes carry
while (l1 != null || l2 != null || carry != 0) {
    // Processes final carry
}
```

❌ **Null pointer errors**
```java
// Wrong: doesn't check null
sum += l1.val;  // NPE if l1 is null

// Right: check first
if (l1 != null) {
    sum += l1.val;
}
```

❌ **Not moving pointers**
```java
// Wrong: infinite loop
if (l1 != null) {
    sum += l1.val;
    // Forgot: l1 = l1.next;
}
```

❌ **Returning dummy instead of dummy.next**
```java
// Wrong: includes dummy
return dummy;

// Right: skip dummy
return dummy.next;
```

## Detailed Example Walkthrough

**Input: l1 = [9,9], l2 = [1]**
**Expected: 99 + 1 = 100 → [0,0,1]**

```
Initial:
  dummy → null
  curr = dummy
  carry = 0
  l1 = [9,9]
  l2 = [1]

─────────────────────
Iteration 1:
  sum = carry = 0
  l1 not null: sum += 9 → sum = 9
    l1 = l1.next = [9]
  l2 not null: sum += 1 → sum = 10
    l2 = l2.next = null
  
  carry = 10 / 10 = 1
  digit = 10 % 10 = 0
  
  curr.next = new ListNode(0)
  curr = curr.next
  
  State: dummy → 0
                 ↑
               curr

─────────────────────
Iteration 2:
  sum = carry = 1
  l1 not null: sum += 9 → sum = 10
    l1 = l1.next = null
  l2 is null: skip
  
  carry = 10 / 10 = 1
  digit = 10 % 10 = 0
  
  curr.next = new ListNode(0)
  curr = curr.next
  
  State: dummy → 0 → 0
                     ↑
                   curr

─────────────────────
Iteration 3:
  sum = carry = 1
  l1 is null: skip
  l2 is null: skip
  
  carry = 1 / 10 = 0
  digit = 1 % 10 = 1
  
  curr.next = new ListNode(1)
  curr = curr.next
  
  State: dummy → 0 → 0 → 1
                         ↑
                       curr

─────────────────────
Check loop condition:
  l1 = null
  l2 = null
  carry = 0
  
  All false → exit

Return: dummy.next = 0 → 0 → 1 ✓
```

## Why This Pattern Works

**Key observations:**
1. **Reverse order = natural processing**
   - Lists already optimal for addition
   - No reversal needed

2. **Dummy node = clean code**
   - No special case for first node
   - Uniform node creation

3. **Carry tracking = correctness**
   - Propagates through digits
   - Handled until zero

4. **Three conditions = completeness**
   - Different lengths handled
   - Final carry handled
   - No missed cases

## Comparison with Array Addition

**Linked List (this problem):**
```java
// Process digit by digit
while (l1 != null || l2 != null || carry != 0) {
    // Build result as we go
}
```

**Array version:**
```java
// Need to know final size first
int maxLen = Math.max(arr1.length, arr2.length);
int[] result = new int[maxLen + 1];  // +1 for carry

// Then process
for (int i = 0; i < maxLen; i++) {
    // ...
}
```

**Linked list advantages:**
- Dynamic size (no pre-allocation)
- Natural sequential processing
- No index management

**Array advantages:**
- Random access
- Fixed size known

For this problem, linked list is more natural!

## Interview Tips

**If asked "Why reverse order?"**
- Addition starts from least significant digit
- Reverse order means head is least significant
- Can process left-to-right naturally
- No need to reverse or use recursion

**If asked "Why three conditions?"**
- Handle different length lists
- Handle final carry
- Ensures completeness
- One condition missing → bugs!

**If asked "Can optimize space?"**
- Must create new list (output required)
- Could reuse l1 or l2 if allowed to modify
- But problem expects new list
- O(max(m,n)) space is optimal

## Alternative: Reusing Input List

```java
// If we can modify l1 (not recommended for this problem)
public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
    ListNode dummy = new ListNode(0);
    dummy.next = l1;
    ListNode curr = dummy;
    int carry = 0;
    
    while (l1 != null || l2 != null || carry != 0) {
        if (l1 == null) {
            curr.next = new ListNode(0);
            l1 = curr.next;
        }
        
        int sum = l1.val + carry;
        if (l2 != null) {
            sum += l2.val;
            l2 = l2.next;
        }
        
        l1.val = sum % 10;
        carry = sum / 10;
        
        curr = l1;
        l1 = l1.next;
    }
    
    return dummy.next;
}
```
- Reuses l1 nodes
- More complex
- Not recommended unless space critical

Your approach (create new list) is **cleaner and standard**!

## Tags

Linked List, Math, Recursion
