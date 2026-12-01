public class oops {
    public static void main(String[] args) {
    Student s1 = new Student();
    Student s2 = new Student("Sumeet");
    Student s3 = new Student("Harshita",19);
    Student s4 = new Student("Jeetu", 19,33);
    Student s5 = new Student("Rishi",17,34,"CHM");

    System.out.println(s1.rollno);
    System.out.println(s2.rollno);
    System.out.println(s3.rollno);
    System.out.println(s4.rollno);
    System.out.println(s5.rollno);
        /*s1.name = "Sumeet";
        s1.age = 18;
        s1.rollno = 31;
        s1.college = "CHM";

        s2.name = "Harshita";
        s2.age = 18;
        s2.rollno = 31;
        s2.college = "CHM";


        s1.markAttendance();
        s2.markAttendance();
        */
        s1.print();
        s2.print();
        
    }
}

class Student{
    String name;
    int age;
    int rollno;
    String college;

    void markAttendance(){
        System.out.println("Attendance marked by "+name);
    }

    void print(){
        System.out.println(name+" , "+age+" , "+rollno+" , "+college);
    }
    //Default Constructor
    Student(){
        
    }                           //THIS IS CALLED CONSTRUCTOR OVERLOADING

    //Parameterized Constructor
    //Student(String n,int a,int rn,String c){
      //  name = n;
        //age = a;
        //rollno = rn;
        //college = c;
    //}

    //Constructor Chaining
    //Student(){}

    Student(String name){
       // this.name = name;
        
        this(name,0,0,"unknown");   
    }

    Student(String name, int age){
        //this.name = name;
        //this.age = age;

        this(name,age,0,"unknown");
    }

    Student(String name, int age, int rollno){
        //this.name = name;
        //this.age = age;
        //this.rollNo = rollNo;

        this(name,age,rollno,"unknown");
    }

    Student(String name, int age, int rollno, String college){
        this.name = name;
        this.age = age;
        this.rollno = rollno;
        this.college = college;

    }
    





}
