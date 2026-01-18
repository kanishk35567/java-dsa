
import java.util.Scanner;

public class greatestno{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("find a greatest number of give number");
        System.out.println("enter a num1");
        int num1 = input.nextInt();
        System.out.println("enter a num2");
        int num2 = input.nextInt();
        System.out.println("enter a num3");
        int num3 = input.nextInt();
        if (num1 >= num2 && num1 >= num3){
            System.out.println(num1 + "it is greatest number" );
        }
        else if (num2 >= num1 && num2 >= num3){
            System.out.println(num2 +"greatest is num2");

        }
        else {
            System.out.println(num3);
        }

    }
}