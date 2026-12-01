public class demo {
    public static void main(String[] args) {
        Student s1 = new Student("Harshita",18,30);
        Student s2 = new Student("Sumeet", 18, 31);

        System.out.println(s1.name+ " , "+s1.age+" , "+s1.rollNo+" , "+Student.college);
        System.out.println(s2.name+ " , "+s2.age+" , "+s2.rollNo+" , "+Student.college);
    }
    
}
class Student{
    String name;
    int age;
    int rollNo;
    static String college;


Student(String name,int age,int rollNo){
    this.name = name;
    this.age = age;
    this.rollNo = rollNo;
}

static{
    college = "CHM";

}
}