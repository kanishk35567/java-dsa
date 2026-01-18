

// // arr back traking 

// public class backtraking{

//     public static void change(int arr[], int i, int val){
//         if (i == arr.length){
//             printarr(arr);
//             return;
//         }
//         //base case

//         //recurssion
//         arr[i] = val;
//         change(arr,i+1,val+1);
//         //backtraking
//         arr[i] = arr[i] - 2;

//     }
//     public static void printarr(int arr[]){
//         for (int i = 0; i < arr.length; i++) {
//             System.out.print(arr[i] + " ");
//         }
//         System.out.println();
//     } 
//     public static void main (String[] args){
//         int arr[] =  new int[5];
//         change(arr,0,1);
//         printarr(arr);
//     }
// }

// find subsets bavktraking 
// public class backtraking{
//     public static void subset(String str, int i, String ans){
//         //BASE CASE
//         if (i == str.length()){
//             System.out.println(ans);
//             return;
//         }
//         //RECURSION
//         //yss choice
//         subset(str,i+1,ans+str.charAt(i));
//         //no choice
//         subset(str,i+1,ans);

//     }

//     public static void main(String[] args){
//         String str = "abc";
//         subset(str,0,"");
//     }
// }
//findpermutation
public class backtraking{
    public static void findpermutation(String str, String ans){
         //base case
        if (str.length() == 0) {
            System.out.println(ans);
            return;
        }
        //recursion
        for (int i = 0; i < str.length(); i++) {
            char curr = str.charAt(i);
            String newstr = str.substring(0,i) + str.substring(i+1);
            findpermutation(newstr,ans+curr);
        }

    }
    public static void main(String[] args){
        String str = "abc";
        findpermutation(str,"");
    }
}

