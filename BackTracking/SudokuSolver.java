public class SudokuSolver {
    public static void main(String[] args) {

        int[][] board = {
            {5, 3, 0, 0, 7, 0, 0, 0, 0},
            {6, 0, 0, 1, 9, 5, 0, 0, 0},
            {0, 9, 8, 0, 0, 0, 0, 6, 0},
            {8, 0, 0, 0, 6, 0, 0, 0, 3},
            {4, 0, 0, 8, 0, 3, 0, 0, 1},
            {7, 0, 0, 0, 2, 0, 0, 0, 6},
            {0, 6, 0, 0, 0, 0, 2, 8, 0},
            {0, 0, 0, 4, 1, 9, 0, 0, 5},
            {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };

        sudoko(board);

        for(int[] row : board){
            for(int num : row){
                System.out.print(num + " ");
            }
            System.out.println();
        }
        
    }

    static boolean sudoko(int[][] board){
        int n = board.length;
        int row = -1;
        int col = -1;
        boolean emptyLeft = true;

        for(int i=0; i < n; i++){
            for(int j=0; j < n; j++){
                // here we are looking for an empty value in every recursion call 
                if(board[i][j] == 0){
                    row = i;
                    col = j;
                    emptyLeft = false;
                    break;
                }
            }

            // if we are founding an empty value we are breaking the loop so that we can find the suitable value
            if(!emptyLeft){
                break;
            }
        }

        // else if dont get an empty value entirly in the board, that means sudoko is solved
        if(emptyLeft){
            return true;
        }

        // now if we find a empty values, find a suitable example
        // backtrack
        for(int num = 1; num <= 9; num++){
            if(isSafe(board, row, col, num)){
                board[row][col] = num;
                if(sudoko(board)){
                    return true;
                }else{
                    board[row][col] = 0;
                }
                // sudoko(board);
                // board[row][col] = 0;
            }
        }

        return true;

    }



    static boolean isSafe(int[][] board, int row, int col, int num){
        // Check for row or vertical
        for(int i = 0; i < board.length; i++){
            // if the num present in the row or not;
            if(board[row][i] == num){
                return false;
            }
        }

        // Check for col or horizental
        for(int i = 0; i < board.length; i++){
            // if the num present in the col or not;
            if(board[i][col] == num){
                return false;
            }
        }

        // Find the 3x3 matrix's fisrt position
        int rowStart = row - row % 3;
        int colStart = col - col % 3;

        // Check if the num present in the matrix or not
        for(int i= rowStart; i < rowStart + 3; i++){
            for(int j = colStart; j < colStart + 3; j++){
                if(board[i][j] == num){
                    return false;
                }
            }
        }

        return true;
    } 

}
