import java.util.Scanner;

public class negative {
    public static void main (String [] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the value n:  ");
         int n = sc.nextInt();
         int i = 1;
         int reverse= 0;
        
       while(n<=i){

        reverse=n%10;
        n=n/10;
        
        
        

        
        i++;
       }
       System.out.println(" reverse of "+n+" is "+reverse);

       sc.close();
    }
}
