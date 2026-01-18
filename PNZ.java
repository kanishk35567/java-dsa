
import java.util.Scanner;

//positive nagitive zero
public class PNZ{
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("welcome to a number chacker \n");
        System.out.println("enter a number");
        int num = input.nextInt();
        if (num>0){
            System.out.println("it is positive ");

        }
        else if(num<0){
            System.out.println("it is negitive ");
        }
        else if (num==0){
            System.out.println("it is equla to zero");



        }
        else {
            System.out.println("giligili cho");
        }

    }
}
