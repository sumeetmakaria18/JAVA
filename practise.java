import java.util.Scanner;

public class practise {
    public static void main( String []args )
    {
        //1. Ek number even hai ya odd?
        int a = 23;
        if(a%2 == 0)
        System.out.println("even");
        else
            System.out.println("odd"); 

        // 2.Number positive, negative ya zero hai?
        int b = 0;
        if(b > 0)
           System.out.println("positive");
        else if(b < 0)
            System.out.println("negative");
        else
            System.out.println("zero");

        //3.Do numbers me bada number find karo.
        int c = 10;
        int d = 15;

        if(c > d)
          System.out.println("c is the largest number");
        else
            System.out.println("d is the largest number");


        //4. Teen numbers me largest find karo.
        int  firstno = 45;
        int  secondno = 56;
        int  thirdno = 43;

        if(firstno > secondno && firstno > thirdno)
             System.out.println("firstno is the largest number: " + firstno);
        else if (secondno > firstno && secondno > thirdno)
             System.out.println("secondno is the largest number: " + secondno);
        else
             System.out.println("thirdno is the largest number: " + thirdno);

        // 5.Marks ke basis par grade print karo
        
        double marks1 = 56;
        double marks2 = 64;
        double marks3 = 75;
        double total = marks1 + marks2 + marks3;

        char grade;

        if(total >= 250)
            grade = 'A';
        else if(total >= 200)
            grade = 'B';
        else
            grade = 'C';

        System.out.println("grade is: "+ grade);
        System.out.println("total marks is: "+ total);

        //6.Number 1 se 10 tak print karo.
        int i = 1;
        while(i<=10){
            System.out.println(i);
            i++;
        }

        //7.Number 10 se 1 tak print karo.
        int j = 10;
        while(j>=1){
            System.out.println(j);
            j--;
        }

        //8.1 se 100 tak sab even numbers print karo.
        for(int k=1;k<=100;k++)
            if(k%2 ==  0)
            System.out.println(k);

            //9.1 se 100 tak sab odd numbers print karo.


    // q1 print array
            /*int [] rollnums = new int[5];
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        for(int m = 0; m < rollnums.length;m++){
            System.out.print("enter the element  "+ m +" :  " );
            rollnums[m] = sc.nextInt();
            
        }
        for(int n = 0; n < rollnums.length;n++){
            System.out.println(rollnums[n]);
        }*/
            

        //q2 sum of elements of array
         /*  int [] rollnums = new int[5];
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        for(int m = 0; m < rollnums.length;m++){
            System.out.print("enter the element  "+ m +" :  " );
            rollnums[m] = sc.nextInt();
            
        }
        for(int n = 0; n < rollnums.length;n++){
            System.out.println(rollnums[n]);
        }

        for(int s = 0; s < rollnums.length;s++){
            sum = sum+rollnums[s];       
        }
        System.out.println("sum of the total elements is: "+sum);*/



        //q3 maximum number of element in the array
        /*int [] rollnums = new int[5];
        Scanner sc = new Scanner(System.in);
        
        for(int m = 0; m < rollnums.length;m++){
            System.out.print("enter the element  "+ m +" :  " );
            rollnums[m] = sc.nextInt();
        }
         int maximum = rollnums[0];
        for(int m = 0; m < rollnums.length;m++){
            if (rollnums[m] < maximum) {
            maximum = rollnums[m];
            }
        }
        System.out.println("maximum number of elements is: "+ maximum);
        */



        //q4 minimum number of element in array
       /*  int [] rollnums = new int[5];
        Scanner sc = new Scanner(System.in);
        
        for(int m = 0; m < rollnums.length;m++){
            System.out.print("enter the element  "+ m +" :  " );
            rollnums[m] = sc.nextInt();
        }
         int minimum = rollnums[0];
        for(int m = 0; m < rollnums.length;m++){
            if (rollnums[m] < minimum) {
            minimum = rollnums[m];
            }
        }
        System.out.println("minimum number of elements is: "+ minimum);
        */


        //q5 find the average of array
        /*double [] rollnums = new double[5];
        Scanner sc = new Scanner(System.in);
            double sum = 0;
        for(int m = 0; m < rollnums.length;m++){
            System.out.print("enter the element  "+ m +" :  " );
            rollnums[m] = sc.nextDouble();
            sum = sum+rollnums[m];
        }
        double average = sum/rollnums.length;
        System.out.println("average number of elements is: "+ average);
    */

        //q6  count odd and even in the array
        int [] rollnums = new int[5];
        Scanner sc = new Scanner(System.in);
        int even = 0;
        int odd = 0;

        for(int m = 0; m < rollnums.length;m++){
            System.out.print("enter the element  "+ m +" :  " );
            rollnums[m] = sc.nextInt();
            if(rollnums[m]%2 == 0){
                even = even+1;
            }else{
            odd = odd+1;
            }
        }
            System.out.println("number of  odd elements is: "+ odd);
            System.out.println("number of even elements is: "+  even);
        


        sc.close();
}

  

 

    }

