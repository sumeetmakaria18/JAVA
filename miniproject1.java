public class miniproject1 {
    public static void main(String[] args) {
        //Person p1 = new Person("Sumeet",18,"1234568900");
        //System.out.println(p1.getPhoneNumber());
        
    }
    
}
 abstract class Person{
    private String name;
    private int age;
    private String phoneNumber;

    Person(){}
    public void setAge(int age){
        if(age >= 0){
            this.age = age;
        }else{
            throw new IllegalArgumentException();
        }
    }
    public void setPhoneNumber(String phoneNumber){
        if(phoneNumber.length() == 10){
            this.phoneNumber = phoneNumber;
        }else{
            throw new IllegalArgumentException();
        }
    }

    Person(String name,int age,String phoneNumber){
        this.name = name;
        setAge(age);
        setPhoneNumber(phoneNumber);;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public String getPhoneNumber(){
        return phoneNumber;
    }

    public void displayDetails(){
        System.out.println("Name : "+name);
        System.out.println("Age : "+age);
        System.out.println("PhoneNumber : "+phoneNumber);
    }

    public void showRole(){
        System.out.println("Role : Person");
    }
}
class Passenger extends Person{
    private int passengerId;
    private double walletBalance;

    Passenger(){}

    Passenger(String name,int age,String phoneNumber,int passengerId,double walletBalance){
        super(name, age, phoneNumber);
        this.passengerId =passengerId;
        this.walletBalance = walletBalance;
    }
    
    public void addMoney(double amt){
        if(amt > 0){
            walletBalance += amt;
        }else{
            throw new IllegalArgumentException();
        }
    }
    public void bookTicket(){
            System.out.println("Your Ticket has been booked"); 
        }
    public void bookTicket(boolean tatkal){
            System.out.println("Your Tatkal Ticket has been booked");
        }
    public void cancelTicket(){
            System.out.println("Your Ticket has been Cancelled");
        }

    public int getPassengerId(){
        return passengerId;
    }
    public double getWalletBalance(){
        return walletBalance;
    }
    public void displayDetails(){
        displayDetails();
        System.out.println("Passenger Id : "+passengerId);
        System.out.println("Wallet Balance : "+walletBalance);
    }
    public void showRole(){
        System.out.println("Role : Passenger");
    }
}
class TicketChecker extends Person{
    private int employeeId;
    private double salary;

TicketChecker(){}

TicketChecker(String name,int age,String phoneNumber,int employeeId,double salary){
    super(name, age, phoneNumber);
    this.employeeId = employeeId;
    this.salary = salary;
}
public void checkTicket(){
        System.out.println("Ticket Checked Successfully.");
    }
public void increaseSalary(double amt){
    if(amt > 0){
        salary += amt;
    }else{
        throw new IllegalArgumentException();
    }
}
public int getEmployeeId(){
    return employeeId;
}
public double getSalary(){
    return employeeId;
}
public void displayDetails(){
    displayDetails();
    System.out.println("Employee Id : "+employeeId);
    System.out.println("Employee Salary : "+salary);
}
}

interface Ticket{
    void calculateFare();

    void ticketStatus();
}
class GeneralTicket implements Ticket{





   public void calculateFare(){

   }

    public void ticketStatus(){

    }

}