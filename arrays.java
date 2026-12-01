    

/*public class arrays {
    public static void main(String[] args) {
        int[] rollno = new int[3];
        int x = 101;
        int y = rollno.length;
        for(int i=0;i<y;i++){
            rollno[i] = x;
            x++;
        }
        for(int i=0;i<y;i++){
            System.out.println(rollno[i]);
        }
        System.out.println(rollno[5]);
    }*/

        import java.util.Scanner;

/*public class arrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] marks = new int[5];
        System.out.print("enter the value of x:  ");
        int x = sc.nextInt();
        
        for(int i = 0; i<5;i++){
            marks[i] = x;
            x++;
        }for(int i=0;i<5;i++){
        System.out.println(marks[i]);
        }
        sc.close();
    }
}*/


public class arrays {

    public static void main(String[] args) {
        int[][] marks = new int[3][3];
        Scanner sc = new Scanner(System.in);
       
        /*marks[0][0] = 50;
        marks[0][1] = 30;
        marks[0][2] = 60;
        marks[1][0] = 40;
        marks[1][1] = 40;
        marks[1][2] = 70;
        marks[2][0] = 70;
        marks[2][1] = 50;
        marks[2][2] = 80;*/
        
        
        for(int row = 0; row < marks.length ;row++){
        for(int col = 0; col <marks[row].length;col++){
                System.out.println(marks[row][col]);
           
        }
            System.out.println();
        }
        sc.close();
    } 
}