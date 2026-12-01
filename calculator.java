//import java.util.Scanner;

/*public class calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("enter your first number:  ");
        int num1 = sc.nextInt();

        System.out.print("enter your second number:  ");
        int num2 = sc.nextInt();

        System.out.print("enter your third number:  ");
        int num3 = sc.nextInt();

        
        System.out.print("enter your operation:  ");
        char operation = sc.next().charAt(0);

        if(operation == '+'){
            System.out.print("output is:  "+(num1+num2+num3));
        }

        else if(operation == '-'){
            System.out.println("output is:  "+(num1 - num2 - num3));
        }

        else if(operation == '*'){
            System.out.println("output is:  "+(num1 * num2 * num3));
        }

        else if(operation == '/'){
            if((num2 != 0) && (num3 != 0)){
            System.out.println("output is:  "+(num1 / num2 / num3));
            }else{
                System.out.println("Cannot divide by zero.");
            }
        }

        else{
            System.out.println("enter valid operation");
        }
        sc.close();
    }

    
}*/
        import java.util.Scanner;
        
        public class calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char choice;
        do{
        System.out.print("enter your first number:  ");
        int num1 = sc.nextInt();

        System.out.print("enter your second number:  ");
        int num2 = sc.nextInt();
       
        System.out.print("enter your operation:  ");
        char operation = sc.next().charAt(0);

        switch (operation) {
            case '+':
                System.out.println("result:  "+(num1 + num2));
                break;

            case '-':
                System.out.println("result:  "+(num1 - num2));
                break;

            case '*':
                System.out.println("result:  "+(num1 * num2));
                break;
            
            case '/':
                if((num2 != 0)){
                System.out.println("result:  "+(num1 / num2));
                }else{
                 System.out.println("Cannot divide by zero.");  
                }break;

            default:
                System.out.println("enter valid operation");
                break;
            }
            System.out.println();
            System.out.print("do you want to continue:  (Y/N) :-  ");
            choice = sc.next().charAt(0);
            
            
        }while(choice == 'y' || choice == 'Y');
        
        
            sc.close();


    
        }
    }
    