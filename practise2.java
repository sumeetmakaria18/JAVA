import java.util.Scanner;
public class practise2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the value of a: ");
        int a = sc.nextInt();

        //System.out.print("enter the value of b: ");
        //int b = sc.nextInt();
        //int sum = sum(a,b);
        //System.out.println("sum of a and b is: "+sum);
        int absolute = absolute(a);
        System.out.println(absolute);
        sc.close();
    }

    //q1.Addition Method
    static int sum(int a, int b){
        return (a + b);
    }    
    
    //Maximum of Two Numbers
    static int max(int a, int b){
        if(a > b){
        return a;
        }else{
            return b;
        }
        }

        //minimum of Two Numbers
    static int min(int a, int b){
        if(a < b){
            return a;
        }else{
            return b;
        }
      }

      //even or odd 
    static boolean isEven(int a){
        if(a%2 == 0){
            return true;
        }else{
            return false;
        }
       }

       //sqaure of the number 
    static int square(int a){
        return (a*a);
       }

       //cube of the number
       static int cube(int a){
        return ( a*a*a);

       }
       //absolute number
       static int absolute(int a){
        if(a < 0){
            return -(a);
        }else{
            return a;
        }
       }
    }
    

