public class BoardValidator {

    // Public entry
    public static boolean validate(Grid g) {
        return validateRows(g, 0, Grid.SIZE - 1);
    }
   // “The validate method is the entry point. It initiates validation by passing the entire range of rows, from the first row to the last row, to a recursive function.”
    

    // Divide & Conquer on rows
    private static boolean validateRows(Grid g, int start, int end) {
/*his method implements the Divide and Conquer strategy. It validates rows between a given start and end index.”*/
        // Base case: single row
        if (start == end) {
            return checkRowBalance(g, start);
        }

        int mid = (start + end) / 2;
        //First half → start to mid

//Second half → mid+1 to end
/*Here, the problem is divided into two nearly equal subproblems by calculating the midpoint of the row range.”*/





        // Divide
        boolean upper = validateRows(g, start, mid);
        boolean lower = validateRows(g, mid + 1, end);

    //Each half is solved recursively. The same validation logic is applied until the base case is reached.”   
        return upper && lower;
    }
//The results from both halves are combined using a logical AND operation. The board is considered valid only if all rows in both halves are valid.”
    // Conquer: validate one row
    private static boolean checkRowBalance(Grid g, int r) {
    	//Once the recursion reaches a single row, this method validates that row by counting the number of black and white pieces.”
//Validates one row at index r
        int b = 0, w = 0;
        
        char[][] board = g.get();

        for (int c = 0; c < Grid.SIZE; c++) {
            if (board[r][c] == 'B') b++;
            if (board[r][c] == 'W') w++;
        }//Loop through all columns of row r
        //Count B and W
//This loop performs a linear scan of the row. It is a brute force approach, but it is efficient because it operates only at the leaf level of recursion.”


        return b <= Grid.SIZE / 2 && w <= Grid.SIZE / 2;
    }
}
/*


“The goal of this code is to validate a game board by checking whether each row satisfies a balance condition, using concepts from Design and Analysis of Algorithms.”
//This project demonstrates multiple DAA concepts including constraint satisfaction, backtracking, greedy strategy, divide and conquer validation, sorting techniques

//Black count ≤ N/2

White count ≤ N/2
“A row is considered valid if the number of black and white pieces does not exceed half of the board size.”
Instead of checking all rows sequentially, I used the Divide and Conquer technique to break the board into smaller row segments and validate them recursively.”*/

/*Unruly game is modeled as a CSP where each cell is a variable with domain {0,1}. The constraints ensure equal number of zeros and ones in every row and column, and prevent three consecutive identical values. A solution is a valid board configuration that satisfies all these constraints.*/
















/*
 This class BoardValidator is responsible for validating whether the game board satisfies the row balance constraint in the Unruly game.”

What does it check?

Each row must not contain more than half black (B) or half white (W) pieces.

If board size is N, then:

Black pieces ≤ N/2

White pieces ≤ N/2



This implementation uses the Divide and Conquer technique to validate the board rows recursively.”

Instead of checking rows one by one sequentially,
we divide the board into smaller row segments and validate them recursively.
 
 */




























