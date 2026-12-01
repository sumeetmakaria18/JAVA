

public class inheritance {
    public static void main(String[] args) {
        
        student s1 = new student("Sumeet",18,"Bsc IT",31);
        s1.addmarks(91);
        s1.calculateGrade();
        s1.displayDetails();

        
        
        
    }
    
}
class person{
    private String name;
    private int age;

person(String name,int age){
    this.name = name;
    this.age = age;
}
person(){}

public String getName(){
    return name;   
}
public int getAge(){
    return age;

}
}

class student extends person{
    private String course;
    private int rollNo;
    private double marks;
    private String grade;


    
student(){}

student(String name,int age,String course,int rollNo){
    super(name,age);
    this.course = course;
    this.rollNo = rollNo;
 }
public void addmarks(double marks){
    if(marks >= 0 && marks <=100){
   this.marks = marks ;
    }
}

public String calculateGrade(){
    if(marks >= 90){
        grade = "A";
    }else if (marks >= 75) {
        grade = "B";       
    }else if (marks >= 60) {
        grade = "C";  
    }else if (marks >= 40) {
        grade = "D";      
    }else{
        grade = "Fail";
    }
    return grade;
}
public String getGrade(){
    return grade;
}
public int getRollNO(){
    return rollNo;
}
public String getCourse(){
    return course;
}public double getmarks(){
    return marks;
}
 public void displayDetails(){
    System.out.println("Name : "+super.getName());
    System.out.println("Age : "+super.getAge());
    System.out.println("Course : "+getCourse());
    System.out.println("RollNO : "+getRollNO());
    System.out.println("Marks : "+getmarks());
    System.out.println("Grade : "+getGrade());
    

 }


}
