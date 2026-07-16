import java.util.Scanner;
 public class project {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the value of a: ");
        int a = sc.nextInt();
        System.out.print("enter the value of b: ");
        int b = sc.nextInt();

        

        System.out.println("choose 1 for add()");
        System.out.println("choose 2 for subtract()");
        System.out.println("choose 3 for multiply()");
        System.out.println("choose 4 for divide()");
        System.out.println("choose 5 for factorial()");
        System.out.println("choose 6 for maximum()");
        System.out.println("choose 7 for minimum()");
        System.out.println("choose 8 for average()");
        System.out.println("choose 9 for isEven()");
        System.out.println();
        System.out.print("choose the option: ");
        int option = sc.nextInt();

        
        
        

        

        switch (option) {
            case 1:
                 int add = add(a,b);
                System.out.println(add);
                break;

            case 2:
                 int sub = subtract(a,b);
                System.out.println(sub);
                break;

            case 3:
                 int multiply = multiply(a,b);
                System.out.println(multiply);
                break;

            case 4:
                 int divide = divide(a,b);
                System.out.println(divide);
                break;

            case 5:
                 int fact = factorial(a);
                System.out.println(fact);
                break;

            case 6:
                 int max = maximum(a,b);
                System.out.println(max);
                break;

            case 7:
                 int min = minimum(a,b);
                System.out.println(min);
                break;

            case 8:
                 int avg = average(a,b);
                System.out.println(avg);
                break;

            case 9:
                boolean isEven = isEven(a);
                System.out.println(isEven);
                break;
        
            default:
                System.out.println("invalid option");
                break;

                
        }
        sc.close();



        
    }

    static int add(int a, int b){
        return (a+b);
    }

    static int subtract(int a, int b){
        return (a-b);
    }

    static int multiply(int a, int b){
        return (a*b);
    }

    static int divide(int a, int b){
        return (a/b);
    }
    static int factorial(int a){
        int fact = 1;
        for(int i = 1; i < a;i++){
            fact = fact*i+fact;
            }
             return fact;   
        }
    
    static int maximum(int a, int b){
        if( a > b){
            return a;
        }else{
            return b;
        }
    }

    static int minimum(int a, int b){
        if(a < b){
            return a;
        }else{
            return b;
        }
    }

    static int average(int a, int b){
        return (a+b/2);
    }

    static boolean isEven(int a){
        if(a%2 == 0 ){
            return true;
        }else{
            return false;
        }
    }

    /*static boolean isEven(int b){
        if(b%2 == 0){
            return true;
        }else{
            return false;
        }*/
    }
    
