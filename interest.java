
// import java.util.Scanner;

// public class interest {
//     public static void main(String[] args) {
//         Scanner input = new Scanner(System.in);
//         System.out.println("welcome to a interest");
//          double p = input.nextDouble();
//          double t = input.nextDouble();
//          double r = input.nextDouble();
//          double interest = (p*t*r)/100;
//          System.out.println("KANISHLS interest" + interest);
        
//     }


// }
//compoundinterest

import java.util.Scanner;

public class interest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("welcome to a interest");
         double p = input.nextDouble();
         double t = input.nextDouble();
         double r = input.nextDouble();
         double interest = p*(1+r/100)*t;
         System.out.println("KANISHLS interest" + interest);
        
    }


}