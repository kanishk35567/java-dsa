
import java.util.Scanner;

public class ifelse{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("welcome to driving licnese protal");
        System.out.println("enter your age: ");
        int age = input.nextInt();
         if (age>= 18){
            System.out.println("you are eligible for deiving licence");

         }
         else{
            System.out.println("you are not eligible for a driving licence");
         }
    }
}