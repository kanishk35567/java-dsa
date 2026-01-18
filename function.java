
//import java.util.Scanner;

//for paramter and arguments 
// import java.util.Scanner;

//public class function {
//     public static void calculator(int a , int b ){ //par..
//         int sum = a + b ;
//         System.out.println("sun is " + sum);


//     }
//     public static void main(String[] args) {
//         Scanner input = new Scanner(System.in);
//         int num1 = input.nextInt();
//         int num2 = input.nextInt();
//         calculator(num1,num2);      //arguments
//         //System.out.println("sun is " + sum);
//     }
// }
// for swap a to b and b  to a;
// public class function {

//     public static void swap(int a,  int b){
//         int c = a;
//         a = b;
//         b = c; 
//          System.out.println("a =" + a);
//          System.out.println("b =" + b);
        
//     }
//     public static void main(String[] args) {
//         int a = 20;
//         int b = 44;
//         swap (a, b);
//         //swap
//         // int c = a;
//         // a = b;
//         // b = c; 
//         //  System.out.println("a =" + a);
//         //  System.out.println("b =" + b);
//     }
// }
//for multiply//
// public class function{

//     public static int matha(int a, int b){
//         int multiple = a*b;
//        // System.out.println(multiple);
//         return multiple;

//     }
//     public static void main(String[] args) {
//         Scanner input = new Scanner (System.in);
//         int a = input.nextInt();
//         int b = input.nextInt();
//         int pro=matha(a,b);
//         System.out.println (pro);
//         pro = matha(20,20);
//         System.out.println (pro);

    
// }}
// factorial//
// public class function{
// public static int fact(int n)
// {
//     int f = 1;
//     for (int i=1 ; i<=n; i++)
//     {
//         f= f * i;

//     }
//     return f;

// }
// public static void main(String[] args) {
//     System.out.println(fact(4));
    
// }}
// for binomialcoffecient//
// public class function {

//     public static int fact(int n)
//     {
//         int f = 1;
//         for (int i=1 ; i<=n; i++)
//         {
//             f= f * i;
//         }
//         return f;
//     }

//     public static int bincoff(int n , int r ) 
//     { 
//         int factal_n = fact(n);
//         int factal_r = fact(r);
//         int factal_nmr = fact(n-r);
//         int bincoff = factal_n/ (factal_r * factal_nmr);
//         return bincoff;
//     }
    
//     public static void main(String[] args) {
//        // System.out.println("Factorial of 4: " + fact(4));
//         System.out.println("Binomial coefficient (3,3): " + bincoff(3,3));
//     }
// }

//function overloading //
// public class  function {
//     public static int sum(int a, int b){
//        //int palx = a+b;
//         //System.out.println(palx);
//         return a+b;
//     }
//     // public static int sum(int a, int b){
//     //   //  int palx = a+b;
//     //   //   System.out.println(palx);
//     //      return a+b;
//       public static int sum(int  c, int  d ,int e){
//       // float g = c+d+e;
//         // System.out.println(g);
//          return c+d+e;
//      }

//     public static void main(String[] args) {
//        System.out.println( sum(4,5));
//        System.out.println( sum(4,44,5));
        

//     }
// }
public class function{
    public static boolean isprime(int n)
    {
         boolean isprime = true;
         for (int i =2 ; i<+n-1; i++){
            if (n%i==0){
                isprime =false;
            }
           // return isprime;
         }
         return isprime;
    }
    public static void main(String[] args) {
        System.out.println(isprime(12));
    }
}