//for reavere//
// public class reversearr{
//     public static void reverse(int num[]){
//         int start = 0, last = num.length-1;
//         while (start<last) {
//             int temp = num[last];
//             num [last] = num[start];
//             num[start] = temp;
//             start++;
//             last--;
             
            
//         } 
//     }
//     public static void main(String[] args) {
//         int num[] =  {3,5,6,7,8,9,};
//         reverse(num);
//         for (int i = 0; i < num.length; i++) {
//             System.out.print(num[i]);
            
//         }
//         System.err.println("");
//     }
// }

//for  two arr pairs//
// public class reversearr{
//     public static void pairs(int num[]){
//         for (int i = 0; i <num.length; i++) {
//             int curr = num[i];//5,4.5,3
//             for (int j = i+1; j < num.length; j++) {
//                 System.out.print("("+ curr+ ","+ num[j] +")");
                
//             }
//             System.out.println("");
//         }
//     }
//     public static void main(String[] args) {
//         int num[] = {5,6,7,8,};
//         pairs( num);
        
//     }
// }
//sub arr//
// public class reversearr{
//     public static void subarr(int num[]){
//         for (int i = 0; i < num.length; i++) {
//             int start =i;
//             for (int j = i+1; j < num.length; j++) {
//                 int end = j;
//                 for (int k = start; k <= end; k++) {
//                     System.out.print("subarr" +num[k]);
                    
//                 }
//                System.out.println(""); 
                
//             }
//             System.out.println("");
            
//         }
//     } 
//     public static void main(String[] args) {
//         int num[] = {5,6,7,8,9,};
//         subarr(num); 
        
//     }
    
// }
//max sub arr sum//
// public class reversearr{
//     public static void max(int num[]){
//         int currsum = 0;
//         int maxsum = Integer.MIN_VALUE;
//         for (int i = 0; i < num.length; i++) {
//             int start = i;
//             currsum = 0;
//             for (int j = i+1; j < num.length; j++) {
//                 int end =j;
//                 for (int k = start; k <= end; k++) {
//                 currsum += num[k];
                    
//                 } System.out.println(currsum);
//                 if ( maxsum < currsum ) {
//                     maxsum = currsum;
                    
//                 }

                
//             }
            
//         }
//         System.out.println("maxxxxx  "+ " =" + maxsum);


//     }
//     public static void main(String[] args) {
//         int num [] = {3,4,5,6,7,8,};
//         max(num);
        
//     }
// }

//priefix subarr sum//
public class reversearr{
    public static void prefix(int num[]){
        int curr = 0;
        int max = Integer.MAX_VALUE;
        int priefix[] = new int[num.length];
        priefix[0] = num[0];
        for (int i = 1; i < priefix.length; i++) {
            priefix[i] = priefix[i-1] + num[i];
            
        }
        for (int i = 0; i < num.length; i++) {
            int start = i;
            for (int j = 0; j < num.length; j++) {
                int end = j;
                curr = start==0 ?priefix[end]: priefix[end] - priefix[start-1];
                if (max<curr) {
                    max=curr;
                    
                }
            }
            
        }
        System.out.print("max sum  " +  max);

    }
    public static void main(String[] args) {
        int num [] = {4,5,6,7,3,};
        prefix(num);
        
    }
}