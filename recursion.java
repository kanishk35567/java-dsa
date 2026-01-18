public class recursion{
    public static void printdec(int n )
{if (n == 1) {
    System.out.println(n);
    return;
}
System.out.println(n+ " "  );
printdec(n-1);
} 
public static void printinc(int n )
{if (n == 1) {
    System.out.println(n);
    return;
}
printinc(n-1);
System.out.println(n+ " "  );
//printinc(n-1);
}

//for fibonacci no.. calculate 
public static int fib(int n ){
    if (n==0 || n==1) {
        return 1;
        
    }
    int fnm1 = fib(n-1);
    int fnm2 = fib(n-2);
    int fn = fnm1 + fnm2;
    return fn;


}
//find a first arr 
public static int abc(int arr[] ,int key ,int n){
    if (n == arr.length) {
        return -1;
        
    }
    if (arr[n]==key) {
        return n;

        
    }
    return abc(arr,key,n+1);
}
//n ki power ke liya 
public static int power(int x, int n ){
    if(n==0){
        return 1;
    }
    return x * power(x, n-1);
}
   public static void main(String[] args) {
        //int n = 10;
        //printdec(n);
       // printinc(n);
      // int arr []={4,5,67,6,4,5,6};
       //System.out.println(abc(arr, 4, 0));
       System.out.println(String.valueOf(power(3, 3)));    
    }
}