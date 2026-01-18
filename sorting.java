

// public class sorting {

//     public static void bubblesort(int arr[]) {
//         for (int turn = 0; turn < arr.length - 1; turn++) {
//             for (int j = 0; j < arr.length - 1 - turn; j++) {

//                 if (arr[j] > arr[j + 1]);
//                 //swap
//                 int temp = arr[j];
//                 arr[j] = arr[j + 1];
//                 arr[j + 1] = temp;

//             }

//         }

//     }
//     public static void printarr(int arr[]) {
//         for (int i = 0; i < arr.length; i++) {
//             System.out.print(i + "");

            
//         }
        
//     }

//     public static void main(String[] args) {
//         int arr[] = {5, 4, 1, 3, 2};
//         bubblesort(arr);
//         printarr(arr);

//     }
// }
//selection sort//

// public class sorting{
//     public static void seletionsort(int arr[]) {
//         for (int i = 0; i < arr.length - 1; i++) {
//             int minpos = i;
//             for (int j = i + 1; j < arr.length; j++) 
//             {
//                 if (arr[minpos] > arr[j]) {
//                     minpos =j;

                    
//                 }
                
//             }
//             //sawp//
//             int temp = arr [minpos];
//             arr [minpos] = arr[i];
//             arr [i] = temp;

//         }
        
//     }
//     public static void printarr(int arr[]) {
//         for (int i = 0; i < arr.length; i++) {
//             System.out.print(arr[i] + " ");           
//         }
//         System.out.println();
        
//     }
//     public static void main(String[] args) {
//         int arr[] = {4,6,7,2,3};
//         seletionsort(arr);
//         printarr(arr);
//     }
// }
//insertionsorting//

public class sorting{
    public static void printarr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");           
        }
        System.out.println();
        
    }
    public static void insertionsort(int arr[]) {
        for (int i = 1; i < arr.length; i++) {
            int curr = arr[i];
            int prve = i-1;
            while (prve >=0 && arr[prve]>curr) {
                arr[prve+1] = arr[prve];
                 prve--;
                
            }
            //insertion//
            arr[prve+1] = curr;
            
        }
        
    }
    public static void main(String[] args) {
        int arr[] = {3,6,1,8,4};
        insertionsort(arr);
        printarr(arr);

    }
}
