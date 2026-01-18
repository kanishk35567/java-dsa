
// import java.util.Scanner;

// public class arr{
//     public static void main(String[] args) {
//         int marks [] = new int[100];
//         Scanner input = new Scanner(System.in);
//          marks [0] = input.nextInt();
//          marks [1] = input.nextInt();
//          marks [2] = input.nextInt();
//          System.out.println("phy"+ marks[0]);
//          System.out.println("math"+ marks[1]);
//          System.out.println("chemhy"+ marks[2]);
//         // marks [2] = 100;
//         // System.out.println("math"+marks[2]);
//         int parsentage = marks [0]+marks [1]+marks [2] /3;
//     System.out.println("hyvh"+parsentage+"%");
// }}


// public class arr{

//     public static void nanu(int marks[]){
//         for(int i=0 ; i<marks.length; i++){
//             marks[i] = marks [i] +1;
//         }
//     }
//     public static void main(String[] args) {
//         int marks[] = {98 ,78, 78};
//         nanu(marks);
//         for(int i=0 ; i<marks.length; i++){
//             System.out.println(marks[i]+ "  ");

//         }
        
        
//     }
// }
// linearsearch//
// public class arr{

//     public static int baba(int number[],int key){

//         for( int i = 0; i < number.length; i++){
//             if(number[i] == key){
//                 return i;
//             }
//         }
//         return -1;


//     }
//     public static void main(String[] args) {
//         int number [] = {4,5,6,7,8,9,0,};
//         int key = 4;
//                 int index = baba(number, key);
//                 if (index ==-1){
//                     System.out.println("mkc");
//                 }
//                 else{
//                     System.out.println("sahi ha kfjv" +index);
//                 }
//     }
//
//}
public class arr{
    public static int getlarges(int num[]){
        int largest = Integer.MIN_VALUE; //-infinity
        int small = Integer.MAX_VALUE; //+infinity
        for(int i =0 ;i<num.length; i++){
            if (largest<num[i]){
                largest = num [i];
            }
            if(small>num[i]){
                small = num[i];
            }

        }
        System.out.println("smallest: "+small);
        return largest;

    }
    public static void main(String[] args) {
        int num[] = {4,5,8,7,9};
        System.out.println("sher"+getlarges(num));
    }
}