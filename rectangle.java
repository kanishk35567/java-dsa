
import java.util.Scanner;

public class rectangle {
     public static void main(String[] args) {

         Scanner input = new Scanner (System.in) ;
         System.out.println("wlecome to perimeter calculator");
         System.out.println("enter a 4 sider of cms: ");
         double a = input.nextDouble();
         double b = input.nextDouble();
         double c= input.nextDouble();
         double d = input.nextDouble();
          double perimeter = a + b + c + d ;
          System.out.println("PERIMETER OF RECTANGLE IS " + perimeter);
     }
}