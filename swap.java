import java.util.Scanner ;

public class swap {
    public static void main (String[] args){
        
        Scanner input = new Scanner(System.in);
        System.out.println("enter value of B:");
        String b = input.nextLine();
        System.out.println("enter value of A:");
        String a = input.nextLine();
        String c = a;
        a = b;
        b = c;
        System.out.println("work done ");
        System.out.println("value of a is " + a);
        System.out.println("value of b is " + b);
    }
}