//import java.util.Scanner;
public class encapsulation {
    public static void main(String[] args) {
        //Scanner sc = new Scanner(System.in);
        //udent s1 = new Student();
        BankAccount ba = new BankAccount();
        //s1.setAge(18);
        //s1.setName("Sumeet");
        //System.out.println(s1.getName());
        //System.out.println(s1.getAge());
        ba.setName("Sumeet");

        ba.deposit(1000); 
        ba.withdraw(500);    
        System.out.println("Account holder name: "+ba.getName());
       System.out.println("Account balance is: "+ba.gettingBalance());

       
       

    }
    
}
 class Student{
    private String name;
    private int age;

    Student(){}
 
    //Student(String name,int age){
    //this.name = name;
    //this.age = age;
 //}
 public void setName(String name){
    this.name = name;
    
 }
 public void  setAge(int age){
    this.age = age;
 }
 public String getName(){
    return name;
 }
 public int getAge(){
     return age;
 }

}

class BankAccount{
    private String name;
    private double balance;

    BankAccount(){}

    BankAccount( String name, double balance){
        this.name = name;
        this.balance = balance;

    }
    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;

    }

    public void deposit(double amount){
        if(amount > 0){
        balance += amount;
        }
        }
    
    public void withdraw(double amount){
        if(amount <= balance){
        balance -= amount;
        }
    }
    public double gettingBalance(){
        return balance;
    }




}
