

// public class twoDarr{
//     public static void main(String[] args) {
//         int matrix [] [] =  new int [3][3];
//         int n = matrix.length , m = matrix[0].length;
//         Scanner sc = new Scanner(System.in);
//         for (int i = 0; i < n; i++) {
//             for (int j = 0; j < m; j++) {
//                 matrix[i][j] = sc.nextInt(); 
                
//             }


            
//         }
//         //for output//
//         for (int i = 0; i < n; i++) {
//             for (int j = 0; j < m; j++) {
//                 System.out.print
//                 (matrix[i][j]);
//     }
//     System.out.println("");
//         }}}

//imp spiral matrix//
public class twoDarr{
    // public static void spiral(int matrix[][]){
    //     int startRow = 0;
    //     int  startcol = 0;
    //     int endRow = matrix.length-1;
    //     int endcol = matrix.length-1;
    //     while (startRow <=endRow && startcol <=endcol) {
    //         //top
    //         for (int j = startcol;  j<=endcol; j++) {
    //             System.out.print(matrix[startcol][j]);
                
    //         } 
    //         //right
    //         for (int i = startRow+1; i <=endRow ; i++) {
    //             System.out.print(matrix[startRow][i]);
                
    //         }
    //         //bottom
    //         for (int j = endcol-1 ; j >=startcol; j--) {

    //              System.out.print(matrix[endRow][j]);
    //         }
    //         for (int i = endRow; i >= startRow; i++) {
    //             System.out.print(matrix[i] [startcol]);
                
    //         }
    //         startcol++;
    //         startRow++;
    //         endcol--;
    //         endRow--;
            
    //     }
    //     System.out.println("");


    // }
public static int  diagonalsum(int matrix[][]) {
    int sum = 0;
    for (int i = 0; i < matrix.length; i++) {
        
    //primary diagonal//
    sum+= matrix[i][i];
    //Secondary diagonal//
    if(i != matrix.length-1-i) {
        
    }
    sum+= matrix[i][matrix.length-i-1];
    
    }

   return sum;
}
    public static void main(String[] args) {
        int matrix [][] = {{2,3,4,5},
                            {3,4,5,6,},
                            {6,78,96,4},
                            {2,3,5,6},
    };
    //spiral(matrix);
    diagonalsum(matrix);


    }
}

