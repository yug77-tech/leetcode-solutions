# 6. Zigzag Conversion

**Difficulty:** Medium

## Problem Description

The string `"PAYPALISHIRING"` is written in a zigzag pattern on a given number of rows like this:

```
P   A   H   N
A P L S I I G
Y   I   R
```

And then read line by line: `"PAHNAPLSIIGYIR"`

Write the code that will take a string and make this conversion given a number of rows:

```
string convert(string s, int numRows);
```

## Examples

**Example 1:**
```
Input: s = "PAYPALISHIRING", numRows = 3
Output: "PAHNAPLSIIGYIR"

Explanation:
P   A   H   N
A P L S I I G
Y   I   R
```

**Example 2:**
```
Input: s = "PAYPALISHIRING", numRows = 4
Output: "PINALSIGYAHRPI"

Explanation:
P     I    N
A   L S  I G
Y A   H R
P     I
```

**Example 3:**
```
Input: s = "A", numRows = 1
Output: "A"
```

## Constraints

- `1 <= s.length <= 1000`
- `s` consists of English letters (lower-case and upper-case), `','` and `'.'`.
- `1 <= numRows <= 1000`

## Solution Approach

This problem is about **simulating the zigzag writing pattern**. The key insight: **Use an array of StringBuilder to collect characters for each row, and track direction!**

### Simulation with Direction Tracking (Provided Solution)

**The Pattern:**
```
numRows = 4

Indices: 0 1 2 3 4 5 6 7 8 9 10 11 12 13
String:  P A Y P A L I S H I R  I  N  G
Rows:    0 1 2 3 2 1 0 1 2 3 2  1  0  1

Direction changes at top (row 0) and bottom (row numRows-1)
```

**Visual Movement:**
```
Start at row 0, going DOWN (direction = 1):
  0 → 1 → 2 → 3
            ↓ Hit bottom, change to UP (direction = -1)
  0 ← 1 ← 2 ← 3
  ↑ Hit top, change to DOWN (direction = 1)
  0 → 1 → 2 → 3
            ↓ ...and so on
```

**Example: "PAYPALISHIRING", numRows = 3**

```
Character by character:

i=0, 'P': row=0, direction=1
  Row 0: P
  Row 1: 
  Row 2: 
  Next: row=0+1=1

i=1, 'A': row=1, direction=1
  Row 0: P
  Row 1: A
  Row 2: 
  Next: row=1+1=2

i=2, 'Y': row=2, direction=1
  Row 0: P
  Row 1: A
  Row 2: Y
  At bottom! direction=-1
  Next: row=2+(-1)=1

i=3, 'P': row=1, direction=-1
  Row 0: P
  Row 1: A P
  Row 2: Y
  Next: row=1+(-1)=0

i=4, 'A': row=0, direction=-1
  Row 0: P A
  Row 1: A P
  Row 2: Y
  At top! direction=1
  Next: row=0+1=1

i=5, 'L': row=1, direction=1
  Row 0: P A
  Row 1: A P L
  Row 2: Y
  Next: row=1+1=2

i=6, 'I': row=2, direction=1
  Row 0: P A
  Row 1: A P L
  Row 2: Y I
  At bottom! direction=-1
  Next: row=2+(-1)=1

i=7, 'S': row=1, direction=-1
  Row 0: P A
  Row 1: A P L S
  Row 2: Y I
  Next: row=1+(-1)=0

i=8, 'H': row=0, direction=-1
  Row 0: P A H
  Row 1: A P L S
  Row 2: Y I
  At top! direction=1
  Next: row=0+1=1

i=9, 'I': row=1, direction=1
  Row 0: P A H
  Row 1: A P L S I
  Row 2: Y I
  Next: row=1+1=2

i=10, 'R': row=2, direction=1
  Row 0: P A H
  Row 1: A P L S I
  Row 2: Y I R
  At bottom! direction=-1
  Next: row=2+(-1)=1

i=11, 'I': row=1, direction=-1
  Row 0: P A H
  Row 1: A P L S I I
  Row 2: Y I R
  Next: row=1+(-1)=0

i=12, 'N': row=0, direction=-1
  Row 0: P A H N
  Row 1: A P L S I I
  Row 2: Y I R
  At top! direction=1
  Next: row=0+1=1

i=13, 'G': row=1, direction=1
  Row 0: P A H N
  Row 1: A P L S I I G
  Row 2: Y I R

Final result: "PAHNAPLSIIGYIR"
```

### Algorithm Steps

```java
1. Handle edge cases:
   - If numRows == 1: no zigzag, return original
   - If numRows >= length: all in separate rows, return original

2. Create array of StringBuilder (one per row)

3. Initialize:
   - row = 0 (start at top)
   - direction = 1 (going down initially)

4. For each character:
   a. Append character to current row
   b. Check if at top (row == 0):
      - Change direction to down (1)
   c. Check if at bottom (row == numRows - 1):
      - Change direction to up (-1)
   d. Move to next row: row += direction

5. Concatenate all rows and return
```

### Why Direction Toggle Works

**Key observation:** Direction changes happen at boundaries!

```
numRows = 4

Rows:     0  1  2  3  2  1  0  1  2  3  2  1  0
          ↓  ↓  ↓  ↓  ↑  ↑  ↑  ↓  ↓  ↓  ↑  ↑  ↑
Direction: 1  1  1  1 -1 -1 -1  1  1  1 -1 -1 -1

At row 0: always go down (direction = 1)
At row 3 (bottom): always go up (direction = -1)
```

**The pattern:**
- When hitting top → must go down
- When hitting bottom → must go up
- Direction persists until hitting boundary

### Why Check Direction AFTER Appending?

**Order matters!**

```java
// Current approach (correct):
rows[row].append(s.charAt(i));  // Add to current row first

if (row == 0) {                 // Then check boundaries
    direction = 1;
} else if (row == numRows - 1) {
    direction = -1;
}

row += direction;               // Move for NEXT iteration
```

**Why this works:**
- Current character belongs to current row
- Direction check prepares for NEXT character
- row += direction sets up next iteration

**Wrong approach:**
```java
// If we move row first:
row += direction;
rows[row].append(s.charAt(i));  // Wrong row!
```

## Complexity Analysis

### Simulation with Direction (Provided):

- **Time Complexity:** O(n)
  - Single pass through string: O(n)
  - Append to StringBuilder: amortized O(1)
  - Concatenate rows: O(n) total characters
  - Overall: O(n)

- **Space Complexity:** O(n)
  - Array of numRows StringBuilders
  - Each stores characters (total n)
  - Plus result string: O(n)
  - Overall: O(n)

## Alternative Approaches

**1. Mathematical Pattern (More Complex):**
```java
public String convert(String s, int numRows) {
    if (numRows == 1) return s;
    
    StringBuilder result = new StringBuilder();
    int cycleLen = 2 * numRows - 2;
    
    for (int i = 0; i < numRows; i++) {
        for (int j = 0; j + i < s.length(); j += cycleLen) {
            result.append(s.charAt(j + i));
            
            if (i != 0 && i != numRows - 1 && 
                j + cycleLen - i < s.length()) {
                result.append(s.charAt(j + cycleLen - i));
            }
        }
    }
    
    return result.toString();
}
```
- Time: O(n)
- Space: O(n) for result only
- Calculates indices mathematically
- Harder to understand
- More error-prone

**2. 2D Array (Space Wasteful):**
```java
// Create actual 2D zigzag, then read
char[][] grid = new char[numRows][s.length()];
// Fill in zigzag pattern
// Read row by row
```
- Time: O(n)
- Space: O(numRows * n) - wasteful!
- Easier to visualize
- Not practical

Your simulation approach is **intuitive and efficient**!

## Edge Cases Handled

✓ **Single row:** numRows = 1 → no zigzag  
✓ **More rows than length:** Return original  
✓ **Single character:** Works correctly  
✓ **Two rows:** Simple up-down pattern  
✓ **Large strings:** Efficient O(n)  

## Pattern Recognition

This problem teaches **Simulation with State Tracking**:

**Use this pattern when:**
- Need to simulate a physical pattern
- State changes at boundaries
- Direction/mode switches during iteration
- Building result incrementally

**Key techniques:**
- Array/list to track state per category
- Direction variable for movement
- Boundary detection for state changes
- StringBuilder for efficient string building

**Similar problems:**
- Spiral Matrix (54)
- Diagonal Traverse (498)
- Snail Sort
- Print Matrix in Zigzag Order

## Key Insights

✓ **Direction tracking** - Oscillates between 1 and -1  
✓ **Boundary detection** - Changes at row 0 and numRows-1  
✓ **StringBuilder array** - Efficient per-row collection  
✓ **Edge case handling** - Single row, long rows  
✓ **Order matters** - Append before direction check  
✓ **Linear time** - Single pass sufficient  

## Why StringBuilder?

**String concatenation:**
```java
String[] rows = new String[numRows];
// Initialize
for (int i = 0; i < numRows; i++) {
    rows[i] = "";
}

// In loop
rows[row] = rows[row] + s.charAt(i);  // Creates new string each time!
// Time: O(n²) due to string immutability
```

**StringBuilder:**
```java
StringBuilder[] rows = new StringBuilder[numRows];
// Initialize
for (int i = 0; i < numRows; i++) {
    rows[i] = new StringBuilder();
}

// In loop
rows[row].append(s.charAt(i));  // Efficient append
// Time: O(n)
```

StringBuilder is **essential for efficiency**!

## Common Mistakes to Avoid

❌ **Off-by-one in boundary check**
```java
// Wrong
if (row == numRows) direction = -1;

// Right
if (row == numRows - 1) direction = -1;
```

❌ **Forgetting edge cases**
```java
// Wrong: no edge case handling
StringBuilder[] rows = new StringBuilder[numRows];
// If numRows == 1, still creates zigzag (wrong!)

// Right: handle edge cases
if (numRows == 1 || numRows >= s.length()) {
    return s;
}
```

❌ **Moving row before appending**
```java
// Wrong order
row += direction;
rows[row].append(s.charAt(i));  // Wrong row!

// Right order
rows[row].append(s.charAt(i));
row += direction;
```

❌ **Not initializing StringBuilders**
```java
// Wrong
StringBuilder[] rows = new StringBuilder[numRows];
rows[row].append(s.charAt(i));  // NullPointerException!

// Right
for (int i = 0; i < numRows; i++) {
    rows[i] = new StringBuilder();
}
```

## Detailed Example Walkthrough

**Input: s = "ABCDE", numRows = 4**

```
Expected pattern:
A     (row 0)
B   D (row 1)
C   E (row 2)
      (row 3) - empty!

Result: "ABCED"

Execution:

Initialize:
  rows[0] = ""
  rows[1] = ""
  rows[2] = ""
  rows[3] = ""
  row = 0
  direction = 1

─────────────────────
i=0, 'A':
  rows[0].append('A')
  rows = ["A", "", "", ""]
  row == 0 → direction = 1
  row = 0 + 1 = 1

─────────────────────
i=1, 'B':
  rows[1].append('B')
  rows = ["A", "B", "", ""]
  row not at boundary
  row = 1 + 1 = 2

─────────────────────
i=2, 'C':
  rows[2].append('C')
  rows = ["A", "B", "C", ""]
  row not at boundary
  row = 2 + 1 = 3

─────────────────────
i=3, 'D':
  rows[3].append('D')
  rows = ["A", "B", "C", "D"]
  row == numRows-1 → direction = -1
  row = 3 + (-1) = 2

─────────────────────
i=4, 'E':
  rows[2].append('E')
  rows = ["A", "B", "CE", "D"]
  row not at boundary
  row = 2 + (-1) = 1

Done!

Concatenate:
  "A" + "B" + "CE" + "D" = "ABCED" ✓
```

## Why This Pattern Exists

**Visual pattern:**
```
numRows = 4

Columns:
0: going down (4 chars)
1: going up (2 chars)
2: going down (4 chars)
3: going up (2 chars)
...

Cycle length = numRows + (numRows - 2) = 2 * numRows - 2

For numRows = 4:
  Cycle = 2 * 4 - 2 = 6 characters
  
Pattern: 4 down, 2 up, 4 down, 2 up, ...
```

This repeating pattern is what makes the problem interesting!

## Mathematical Insight

**For pattern-based solution:**

```
Cycle length = 2 * numRows - 2

Row 0 (top): every cycle positions
  0, cycle, 2*cycle, ...

Middle rows: two positions per cycle
  Row i:
    - i (going down)
    - cycle - i (going up)

Row numRows-1 (bottom): every cycle positions
  numRows-1, numRows-1 + cycle, ...
```

**Example: numRows = 4, cycle = 6**
```
Indices:
Row 0: 0, 6, 12, 18, ...
Row 1: 1, 5, 7, 11, 13, 17, ...
Row 2: 2, 4, 8, 10, 14, 16, ...
Row 3: 3, 9, 15, 21, ...
```

Your simulation is **simpler than calculating these**!

## Interview Tips

**If asked "Why not use 2D array?"**
- Wasteful space: numRows * n
- Most cells empty
- StringBuilder array is O(n) total
- More efficient

**If asked "Can optimize space?"**
- Already O(n) which is optimal
- Must store result somehow
- Can't do better than O(n)

**If asked "Why check direction after append?"**
- Current char belongs to current row
- Direction check prepares for next
- Order critical for correctness

## Comparison: Simulation vs Mathematical

**Simulation (Your Approach):**
- Pros: Intuitive, easy to understand, easy to debug
- Cons: Needs direction variable
- Best for: Interviews, maintainability

**Mathematical:**
- Pros: No direction tracking, direct calculation
- Cons: Complex indices, error-prone, hard to understand
- Best for: When space is ultra-critical (saves direction variable)

For this problem, **simulation is preferred**!

## Tags

String, Simulation
