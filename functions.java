public class functions {
    public static void main(String[] args) {
        //functions in java
        //greet();
        //sayhello("sumeet");
        //System.out.println(getnumber());
        //System.out.println(multiply(4,5));
        //fun();
        //System.out.println("hi");
        
        int fact = factorial(5);
        System.out.println(fact);
    }

    // No input , No output
    static void greet(){
        System.out.println("Hello");
        return;
    }

    //input , No output
    static void sayhello(String name){
        System.out.println("Hello "+ name);
    }
    
    // No input , gives output
    static int getnumber(){
        return 10;
    }

    //input and output both
    static int multiply(int a, int b){
        return (a * b);
    }

    // FUNCTION OVERLOADING
    static int sum(int a, int b){
    return (a + b);
}

    static int sum(int a, int b, int c){ // different number of parameters
    return (a + b + c);
    }

    static int sum(double a, double b){ // different type of parameters
        return (int)(a + b);
    }

    static void sayhello(String name, int age){
        System.out.println("your name is "+ name +",your age is "+age);
    }

    static void sayhello(int age, String name){
        System.out.println("your name is "+ name +",your age is "+age);//different ordering of parameters
    }


    //chaining of function
    static void fun(){
        fun2();
        System.out.println("hello");
    }

    static void fun2(){
        fun3();
        System.out.println("how are you");
    }

    static void fun3(){

    }

    static void printnum(int n){
        if(n==0){
            return ;
        }
        printnum(n-1);
        System.out.println(n);
        
    }
    static int factorial(int a){
        int fact = 1;
        for(int i = 1; i < a;i++){
            fact = fact*i+fact;     
        }
        return fact;
    }
}



