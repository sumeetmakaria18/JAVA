public class oopspractise {
    public static void main(String[] args) {
        Student s1 = new Student("Student",19,31,"Bsc IT");

        s1.displayDetails();
        
    }
}

       class Student{
        String name;
        int age;
        int rollNo;
        String course;
      
         void displayDetails(){
            System.out.println("Name = "+name);
            System.out.println("Age = "+age);
            System.out.println("RollNo = "+rollNo);
            System.out.println("Cource = "+course);
        }

        Student(String n,int a,int rn,String c){
            name = n;
            age = a;
            rollNo = rn;
            course = c;

        }

}
