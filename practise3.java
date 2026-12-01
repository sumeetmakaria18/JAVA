public class practise3 {
    public static void main(String[] args) {
       /*  SavingAccount s1 = new SavingAccount("Sumeet",18,4692,5);
        s1.deposit(50000);
        s1.withdraw(500);
        s1.calculateInterest();
        s1.displayDetails();*/
        SpecializedDoctor s1 = new SpecializedDoctor("Sumeet",30,"Male",6969,"Cardiology",150000,"Interventional Cardiologist",200);
        s1.increaseSalary(50000);
        s1.treatPatient("Jeetu");
        s1.displayDetails();
        System.out.println(s1.calculateDailyIncome(30));
    }
    
}
class Person{
    private String name;
    private int age;
    private String gender;


    Person(){}

    Person(String name,int age,String gender){
        this.name = name;
        this.age = age;
        this.gender = gender;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }   
    public String getGender(){
        return gender;
    }   
}/* *
class Account extends Person{
     private int accountNumber;
     private double balance;

     Account(){}
     Account(String name,int age,int accountNumber){
        super(name,age);
        this.accountNumber = accountNumber;
     }

     public void deposit(int amount){
        if(amount > 0){
            balance += amount;
        }else{
            System.out.println("Invalid Amount");
        }
     }
     public void withdraw(int amount){
        if(amount <= balance && amount >= 0){
            balance -= amount;
        }else{
            System.out.println("Invalid Amount");
        }
     }
     public int getAccountNumber(){
        return accountNumber;
     }
     public double getBalance(){
        return balance;
     }

}
class SavingAccount extends Account{
    private double interestRate;
    private double totalInterest;


    SavingAccount(){}

    SavingAccount(String name,int age,int accountNumber,double interestRate){
        super(name, age, accountNumber);
        this.interestRate = interestRate;
    }
    public void calculateInterest(){
       totalInterest = ((getBalance()* interestRate)/100) ;
    }
    public double getInterest(){
        return totalInterest;
    }
    public void displayDetails(){
        System.out.println("Name : "+super.getName());
    System.out.println("Age : "+super.getAge());
    System.out.println("AccounNumber : "+super.getAccountNumber());
    System.out.println("InterestRate : "+interestRate+"%");
    System.out.println("totalIneterest : "+getInterest());
    System.out.println("balance : "+getBalance());
    }
}*/
class Doctor extends Person{
    private int doctorId;
    private String department;
    private double salary;

    Doctor(){}

    Doctor(String name,int age,String gender,int doctorId,String department,double salary){
        super(name, age, gender);
        this.doctorId = doctorId;
        this.department = department;
        this.salary = salary;
    }

    public void increaseSalary(double amt){
        if(amt > 0){
            salary += amt;
        }else{
            System.out.println("Invalid Amount");
        }
    }
    public void decreaseSalary(double amt){
        if(amt <= salary && amt > 0){
            salary -= amt;
        }else{
            System.out.println("Invalid Amount");
        }
    }
    public void treatPatient(String patientname){
        System.out.println("treating "+patientname);
    }
    public void treatPatient(){
        System.out.println("treating general patient");
    }
    public int getDoctorId(){
        return doctorId;
    }   
    public String getDepartment(){
        return department;
    }   
    public double getSalary(){
        return salary;
    }   


}
class SpecializedDoctor extends Doctor{
    private String specialization;
    private double consultationFees;

    SpecializedDoctor(){}

    SpecializedDoctor(String name,int age,String gender,int doctorId,String department,double salary,String specialization,double consaltaionFees){
        super(name, age, gender, doctorId, department, salary);
        this.specialization = specialization;
        this.consultationFees = consaltaionFees;
    }


    public double calculateDailyIncome(int patient){
        return (consultationFees * patient);
    }
    public String getspecialization(){
        return specialization;
    }
    public void displayDetails(){
        System.out.println("Name : "+super.getName());
        System.out.println("Age : "+super.getAge());
        System.out.println("Gender : "+super.getGender());
        System.out.println("DoctorId : "+super.getDoctorId());
        System.out.println("Department : "+super.getDepartment());
        System.out.println("Salary : "+super.getSalary());
        System.out.println("Salary : "+getspecialization());
        System.out.println("Consulationfees : "+consultationFees);
        
    }
}

