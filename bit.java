public class bit {
    public static void oddoreven(int n )
    { int bitmark =1;
        if ((n & bitmark) == 0) {
            System.out.println("even ha");
            
        }
        else{
            System.out.println("odd");

        }
     
    }

    public static int getbit(int n , int i)
        {
            int bitmarks = 1<<i;
            if ((n & bitmarks)==0) {
                return 0;

                
            }
            else{
                return 1;
            }
        }

    public static int setbit(int n ,int i ) {
        int bitmark = 1<<i;
        return n | bitmark;
        
    }
    
    public static int clearbit(int n , int i) 
    {
        int bitmark = ~(1<<i);
        return n & bitmark;
        
    }
    public static int updatebit(int n , int i,int newbit) 
    {
        if (newbit ==1) {
            return setbit(n, i);

        }
        else{
            return clearbit(n, i);

        }
        
    }
    //last i do bit ko 0 kar deta ha yaa 
    public static int clearibit(int n , int i) 
    {
        int bitmark = ~(0)<<i;
        return n & bitmark;
        
    }
    // range ke liya ex agra j=2 and i = 7 in ke bicha ka sab kuch 0 ho jayega
    public static int clearibitrange(int n , int i , int j) 
    {
        int a = ~(0)<<j+1;
        int b = (1<<i)-1;
        int bitmark = a|b;
        
        return n & bitmark;
        
    }
    // q=check no. is 2 ki power h ya naii//
    public static boolean  powwer(int n) {
        return n > 0 && (n & (n-1))==0;
        
    }
// for count a setbit//
public static int setbits(int n )
{
int count = 0;
while (n>0) {
    if ((n&1) !=0) {
        count++;
        
    }
    n = n>>1;
    
    
    
}
return count;

}
//fast power count kar ne kama aa[ta h

public static int fastexpo(int a , int n){
    int ans =1;
    while (n>0) {
        if ((n&1)!=0) 
            
       { 
        ans = ans * a;
    }
    a= a*a;
    n = n>>1;
        
    }
return ans;
}

    
    public static void main (String[]args){
        //oddoreven(9);
        System.out.println(setbits(5));

    }
}
