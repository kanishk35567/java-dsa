
// public class Nqueen {

//     public static boolean ifsafe(char board[][], int row, int col) {
//         //vertical
//         for (int i = row - 1; i >= 0; i--) {
//             if (board[i][col] == 'Q') {
//                 return false;
//             }

//         }
// // for left
//         for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
//             if (board[i][j] == 'Q') {
//                 return false;

//             }

//         }
// //for right up
//         for (int i = row - 1, j = col + 1; i >= 0 && j < board[0].length; i--, j++) {
//             if (board[i][j] == 'Q') {
//                 return false;

//             }

//         }
//         return true;
//     }

//     public static void nqueens(char board[][], int row) {
//         // base 
//         if (row == board.length) {
//             printboard(board);
//             return;

//         }
//         //col loop 
//         for (int j = 0; j < board.length; j++) {

//             if (ifsafe(board, row, j)) {
//                 board[row][j] = 'Q';
//                 nqueens(board, row + 1);
//                 board[row][j] = 'x';
//             }

//         }

//     }

//     public static void printboard(char board[][]) {
//         System.out.println("_______chess_______");
//         for (int i = 0; i < board.length; i++) {
//             for (int j = 0; j < board.length; j++) {
//                 System.out.print(board[i][j] + "  ");

//             }
//             System.out.println();
//         }
//         System.out.println();
//     }

//     public static void main(String[] args) {
//         int n = 8;
//         char board[][] = new char[n][n];
//         //initialize
//         for (int i = 0; i < n; i++) {
//             for (int j = 0; j < n; j++) {
//                 board[i][j] = 'x';
//             }

//         }
//         nqueens(board, 0);
//     }

// }

/// grid way code // this is also problem 
// public class Nqueen{
//     public static int gridway (int i, int j, int n, int m){
//         if (i ==n-1 && j == m-1) {
//             return 1;
//         }
//         else if (i==n || j==n) {
//             return 0;
            
//         }
//         int w1 = gridway(i+1, j, n, m);
//         int w2 = gridway(i, j+1, n, m);
//         return w1+w2;
         
        
//     }
//     public static void main(String[] args) {
//         int n = 3 , m =3 ;
// System.out.print (gridway( 0  ,0, n,m));
//     }
// }
// soduko code problem //
public  class Nqueen{
    public static boolean  ifsafe(int soduko[][], int row,int col,int digite) {
        //col
        for (int i = 0; i <=8; i++) {
            if (soduko[i][col] == digite) {
                return false;
                
            }
            
        }//row
        for (int j = 0; j <=8; j++) {
            if (soduko[row][j]==digite) {
                return false;
                
            }
            
        }
        //grid
        int sr = (row/3) * 3;
        int sc = (col/3) * 3;
        //3*3 grid
        for (int i = sr; i < sr+3; i++) {
            for (int j = sc; j < sc+3; j++) {
                if (soduko[i][j]==digite) {
                    return false;
                    
                }
            }
            
        }
        return true;
    }
    public static boolean sodukosolver(int soduko [][], int row,int col) {
        //base case
        if (row==9){ 
            return true;


        }
        int nextrow = row, nextcol= col+1;
    if(col+1 ==9){
        nextrow = row+1;
        nextcol = 0;

    }
    if (soduko[row][col] !=0) {
        return sodukosolver(soduko, nextrow, nextcol);
        
    }
    for (int digite = 1; digite <=9 ; digite++) {
        if (ifsafe(soduko,row,col,digite)) {
            soduko[row][col] = digite;
            if (sodukosolver(soduko, nextrow, nextcol)) {
                return true;
                
            }
            soduko[row][col] = 0;
        }
        
    }
    return false;
    }
    public static void printsoduko(int soduko[][]) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                System.out.print(soduko[i][j]+ " ");
            }
            System.out.println();
        }
    }
    
    public static void main(String[] args) {
        int soduko[][] = {
            {5, 3, 0, 0, 7, 0, 0, 0, 0},
            {6, 0, 0, 1, 9, 5, 0, 0, 0},
            {0, 9, 8, 0, 0, 0, 0, 6, 0},
            {8, 0, 0, 0, 6, 0, 0, 0, 3},
            {4, 0, 0, 8, 0, 3, 0, 0, 1},
            {7, 0, 0, 0, 2, 0, 0, 0, 6},
            {0, 6, 0, 0, 0, 0, 2, 8, 0},
            {0, 0, 0, 4, 1, 9, 0, 0, 5},
            {0, 0, 0, 0, 8, 0, 0, 7, 9},
            
        };
        if (sodukosolver(soduko, 0, 0)) {
            System.out.println("Solution found:");
            printsoduko(soduko);
            
        }
    }
        
        
    
} 