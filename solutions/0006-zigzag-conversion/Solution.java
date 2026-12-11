/**
 * LeetCode Problem 6: Zigzag Conversion
 * 
 * Simulation with Direction Tracking
 * 
 * Problem:
 * Write string in zigzag pattern across rows, then read line by line.
 * 
 * Example:
 * "PAYPALISHIRING", numRows = 3
 * 
 * Pattern:
 * P   A   H   N     (row 0)
 * A P L S I I G     (row 1)
 * Y   I   R         (row 2)
 * 
 * Result: "PAHNAPLSIIGYIR"
 * 
 * Key Insight:
 * Simulate the zigzag writing pattern!
 * - Use array of StringBuilder (one per row)
 * - Track current row and direction
 * - Direction changes at top (0) and bottom (numRows-1)
 * 
 * Movement Pattern:
 * 
 * numRows = 4
 * 
 * Row index over time:
 *   0 → 1 → 2 → 3 → 2 → 1 → 0 → 1 → 2 → 3 → ...
 *   ↓   ↓   ↓   ↓   ↑   ↑   ↑   ↓   ↓   ↓
 * 
 * Direction = 1 (down):   row increases
 * Direction = -1 (up):    row decreases
 * 
 * Changes:
 * - At row 0: change to down (direction = 1)
 * - At row numRows-1: change to up (direction = -1)
 * 
 * Example Execution:
 * 
 * Input: s = "PAYPALISHIRING", numRows = 3
 * 
 * Initialize:
 *   rows = [StringBuilder(), StringBuilder(), StringBuilder()]
 *   row = 0
 *   direction = 1 (going down)
 * 
 * Process each character:
 * 
 * i=0, 'P': row=0
 *   rows[0].append('P')
 *   rows = ["P", "", ""]
 *   At top → direction = 1
 *   row = 0 + 1 = 1
 * 
 * i=1, 'A': row=1
 *   rows[1].append('A')
 *   rows = ["P", "A", ""]
 *   Not at boundary
 *   row = 1 + 1 = 2
 * 
 * i=2, 'Y': row=2
 *   rows[2].append('Y')
 *   rows = ["P", "A", "Y"]
 *   At bottom → direction = -1
 *   row = 2 + (-1) = 1
 * 
 * i=3, 'P': row=1
 *   rows[1].append('P')
 *   rows = ["P", "AP", "Y"]
 *   Not at boundary
 *   row = 1 + (-1) = 0
 * 
 * i=4, 'A': row=0
 *   rows[0].append('A')
 *   rows = ["PA", "AP", "Y"]
 *   At top → direction = 1
 *   row = 0 + 1 = 1
 * 
 * i=5, 'L': row=1
 *   rows[1].append('L')
 *   rows = ["PA", "APL", "Y"]
 *   Not at boundary
 *   row = 1 + 1 = 2
 * 
 * i=6, 'I': row=2
 *   rows[2].append('I')
 *   rows = ["PA", "APL", "YI"]
 *   At bottom → direction = -1
 *   row = 2 + (-1) = 1
 * 
 * ...and so on
 * 
 * Final rows:
 *   ["PAHN", "APLSIIG", "YIR"]
 * 
 * Concatenate:
 *   "PAHN" + "APLSIIG" + "YIR" = "PAHNAPLSIIGYIR" ✓
 * 
 * Why Direction After Append?
 * 
 * Order matters!
 * 
 * Current approach:
 *   rows[row].append(char)  // Add to current row
 *   check boundaries        // Update direction
 *   row += direction        // Move for NEXT iteration
 * 
 * This ensures:
 * - Current character goes to current row
 * - Direction updated for next character
 * - Clean state for next iteration
 * 
 * Wrong approach:
 *   row += direction
 *   rows[row].append(char)  // Wrong row!
 * 
 * Edge Cases:
 * 
 * 1. numRows == 1:
 *    No zigzag possible
 *    Return original string
 * 
 * 2. numRows >= s.length():
 *    Each character in its own row
 *    Result same as input
 * 
 * 3. Empty rows:
 *    Some rows might be empty
 *    StringBuilder handles gracefully
 * 
 * Example: s = "ABC", numRows = 4
 *   A     (row 0)
 *   B     (row 1)
 *   C     (row 2)
 *         (row 3 - empty)
 *   Result: "ABC"
 * 
 * Why StringBuilder?
 * 
 * String concatenation:
 *   str = str + char;  // Creates new string each time
 *   Time: O(n²) due to immutability
 * 
 * StringBuilder:
 *   sb.append(char);   // Efficient append
 *   Time: O(n)
 * 
 * For repeated appends, StringBuilder is essential!
 * 
 * Pattern: Zigzag
 * 
 * Cycle length = 2 * numRows - 2
 * 
 * Example: numRows = 4
 *   Down: 4 steps (0 → 1 → 2 → 3)
 *   Up:   2 steps (2 → 1)
 *   Total: 6 steps per cycle
 * 
 * This repeating pattern is what creates zigzag!
 * 
 * Alternative: Mathematical Approach
 * 
 * Can calculate indices directly:
 * 
 * Row 0: indices 0, cycle, 2*cycle, ...
 * Row i (middle): indices i, cycle-i, i+cycle, 2*cycle-i, ...
 * Row numRows-1: indices numRows-1, numRows-1+cycle, ...
 * 
 * Example: numRows = 4, cycle = 6
 *   Row 0: 0, 6, 12, ...
 *   Row 1: 1, 5, 7, 11, 13, ...
 *   Row 2: 2, 4, 8, 10, 14, ...
 *   Row 3: 3, 9, 15, ...
 * 
 * More complex but avoids direction tracking.
 * 
 * Your simulation is cleaner!
 * 
 * Common Mistakes:
 * 
 * 1. Off-by-one error:
 *    if (row == numRows) // Wrong!
 *    Should be: row == numRows - 1
 * 
 * 2. Not initializing StringBuilders:
 *    StringBuilder[] rows = new StringBuilder[numRows];
 *    rows[0].append('x');  // NullPointerException!
 *    Must initialize each element
 * 
 * 3. Using String instead of StringBuilder:
 *    Causes O(n²) time complexity
 * 
 * 4. Wrong direction update:
 *    if (row == 0 || row == numRows - 1) {
 *        direction = -direction;  // Wrong!
 *    }
 *    Should check separately
 * 
 * 5. Forgetting edge cases:
 *    numRows == 1 causes issues without check
 * 
 * Similar Problems:
 * - Spiral Matrix (54)
 * - Diagonal Traverse (498)
 * - Print Matrix in Zigzag
 * 
 * Pattern Type: Simulation with State
 * 
 * Use when:
 * - Simulating physical pattern
 * - State changes at boundaries
 * - Direction/mode switches
 * - Building result incrementally
 * 
 * Time Complexity: O(n)
 *   - Single pass through string: O(n)
 *   - Each append: amortized O(1)
 *   - Concatenate rows: O(n) total
 *   - Overall: O(n)
 * 
 * Space Complexity: O(n)
 *   - Array of numRows StringBuilders
 *   - Total characters stored: n
 *   - Result string: O(n)
 *   - Overall: O(n)
 */
class Solution {
    public String convert(String s, int numRows) {
        // Edge case 1: Single row means no zigzag
        // Edge case 2: More rows than characters means each in own row
        // Both cases: result same as input
        if (numRows == 1 || numRows >= s.length()) {
            return s;
        }

        // Create array of StringBuilder, one for each row
        StringBuilder[] rows = new StringBuilder[numRows];

        // Initialize each StringBuilder
        // Important: without this, we get NullPointerException
        for (int i = 0; i < numRows; i++) {
            rows[i] = new StringBuilder();
        }

        // Start at row 0 (top)
        int row = 0;
        
        // Direction: 1 means going down, -1 means going up
        int direction = 1;

        // Process each character in the string
        for (int i = 0; i < s.length(); i++) {
            // Add current character to current row
            rows[row].append(s.charAt(i));

            // Check if we hit top boundary
            if (row == 0) {
                // At top, must go down
                direction = 1;
            } 
            // Check if we hit bottom boundary
            else if (row == numRows - 1) {
                // At bottom, must go up
                direction = -1;
            }

            // Move to next row for next character
            // If going down: row increases
            // If going up: row decreases
            row += direction;
        }

        // Build final result by concatenating all rows
        StringBuilder ans = new StringBuilder();

        // Append each row's characters in order
        for (StringBuilder r : rows) {
            ans.append(r);
        }

        // Convert to String and return
        return ans.toString();
    }
}
