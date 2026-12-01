
import java.util.Scanner;

public class practise4 {
     public static void main(String[] args) {
        //1. and 4.(with finally)
       /*Scanner sc = new Scanner(System.in);
          int x = 1;
        int[] arr = new int[5];
        for(int i=0;i < 5;i++){
            arr[i] = x;
            x++;
        }
        System.out.print("Enter the Index Number: ");
        int y = sc.nextInt();
        try{
            System.out.println(arr[y]);

        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println(e.getMessage());
        }finally{
            System.out.println("Program execution completed");
        }
        sc.close();*/

        //2. 
        /*try{
            //String s ="1234";
            String s = "abc";
           Integer i = Integer.parseInt(s);  
            System.out.println(i);
        }catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }
        catch(NumberFormatException e){
            System.out.println(e.getMessage());
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }*/

        //3.
        /*try{
            System.out.println(10/2);
            System.out.println(10/0);
            System.out.println("Hello");

        }catch(ArithmeticException e){
            System.out.println("Division by Zero is not Allowed");
        }finally{
            System.out.println("Program execution completed");
        }*/

        /*Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Age: ");
       try{
        int age = sc.nextInt();
          ageValidation(age);
       }
       catch(IllegalArgumentException e){
        System.out.println(e.getMessage());
       }finally{
        System.out.println("Program execution completed");
        sc.close();

       }
       

        
        
        }public static void ageValidation(int age) throws IllegalArgumentException {
            if(age >= 18){
                System.out.println("Eligible");
            }
            else if(age < 18 && age > 0){
                System.out.println(" Not Eligible");
            }
             else if(age <= 0){
                throw new IllegalArgumentException("Age cannot not be negative");
             }
            }*/

            //5..
         try{
        withdraw(0,10000);
        }catch(InsufficentBalanceException e){
            System.out.println(e.getMessage());
        }finally{
            System.out.println("Program execution completed");
        } 

    }public static void withdraw(double balance,double amt)throws InsufficentBalanceException{
        if(amt <= 0){
            throw new IllegalArgumentException("Invalid amt");
        }
        else if(amt >= balance){
            throw new InsufficentBalanceException("Insufficent Balance");
        }
        else if(amt < balance){
            balance -= amt;
        }
        System.out.println("balance = "+balance);
        
        
        
    }
}
    
class InsufficentBalanceException extends Exception{
        public InsufficentBalanceException(String message){
            super(message);
        }
    }
    

