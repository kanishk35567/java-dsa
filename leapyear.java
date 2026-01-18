
import java.util.Scanner;

public class leapyear{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("calculator of leapyear");
        System.out.println("enter a yera which u wont to check");
        int yera = input.nextInt();
        if (yera % 400 == 0 ){
            System.out.println("u are a leap yera " );
            
        }
        else if (yera % 100 ==0){
            System.out.println("not leap year");

        }
        else if (yera % 4==0){
            System.out.println("u r leap year");
        }
        else{
            System.out.println("not leap year");
            

        }
    }
}