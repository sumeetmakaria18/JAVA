//import java.util.ArrayList;
import java.util.LinkedList;

import java.util.Scanner;
//Arraylist
public class arraylist {
    public static void main(String[] args) {
        /*ArrayList<String> list  = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        char choice;
        do{
        System.out.println("Enter 1 for Add Student");
        System.out.println("Enter 2 for Remove Student");
        System.out.println("Enter 3 for Update Student");
        System.out.println("Enter 4 for Search Student");
        System.out.println("Enter 5 for Display All");
        System.out.println("Enter 6 for Exit");

            System.out.print("Enter the method : ");
            int method = sc.nextInt();

            switch (method)
            {
                case 1:
                    System.out.print("Add Student :");
                    list.add(sc.next());
                    break;

                case 2:
                    System.out.print("remove Student :");
                    list.remove(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Update Student :");
                    list.set(sc.nextInt(),sc.next());
                    break;

                case 4:
                    System.out.print("Search Student :");
                    System.out.println(list.contains(sc.next()));
                    break;

                case 5:
                    System.out.print("Display all :");
                    System.out.println(list);
                    break;

                case 6:
                    System.out.println("Exited From list");
                    break;
                
                default :
                    System.out.println("Invalid Method");
                    break;
            }
                System.out.println();
            System.out.print("do you want to continue:  (Y/N) :-  ");
            choice = sc.next().charAt(0);


        }while(choice == 'y' || choice == 'Y');
        
       sc.close();*/

       //LinkedList
       // Practise Q1. ,Q2. ,Q3.
       //LinkedList<Integer> list1 = new LinkedList<>();
      

       /*list1.add(10);
       list1.add(20);
       list1.add(30);
       list1.add(40);
       list1.add(50);
       System.out.println(list1);
       System.out.println(list1.getFirst());
       System.out.println(list1.getLast());
       System.out.println(list1.size());
       //list1.addFirst(5);
       //list1.addLast(60);
        //System.out.println(list1);
        //System.out.println(list1.size());
        list1.removeFirst();
        list1.removeLast();
        System.out.println(list1);*/

        //practise Q4.

        /*Scanner sc = new Scanner(System.in);
        for(int i = 0;i < 5;i++){
            System.out.print("Enter Element : ");
            list1.add(sc.nextInt());
        }
        System.out.println(list1);

        System.out.print("Enter Number to Search : ");
        int x = sc.nextInt();
        if(list1.contains(x) == true){
            System.out.println("Number found");
        }else{
            System.out.println("Number not found");
        }*/

        //Practise Q5.
        //LinkedList<String> list2 = new LinkedList<>();
        /*Scanner sc = new Scanner(System.in);
        for(int i = 0;i < 5;i++){
            System.out.print("Enter Element : ");
            list2.add(sc.next());
        }*/
       /*list2.add("Java");
       list2.add("Python");
       list2.add("C++");
       list2.add("SQL");
       list2.add("HTML");
        System.out.println(list2);

        list2.set(0, "Spring boot");
        list2.set(3, "MySQl");
        System.out.println(list2);*/

        // Q6.
        /*LinkedList<Integer> list1 = new LinkedList<>();
       list1.add(10);
       list1.add(20);
       list1.add(30);
       list1.add(40);
       list1.add(50);

       for(int i=list1.size()-1; i >= 0;i--){
        System.out.println(list1.get(i));

       }*/

        //Q7.
        Scanner sc = new Scanner(System.in);
        LinkedList<String> list2 = new LinkedList<>();
        int choice;

        do{
           System.out.println("Enter 1 for Add Student");
           System.out.println("Enter 2 for Add Student at First");
           System.out.println("Enter 3 for Add Student at last");
           System.out.println("Enter 4 for Remove First Student");
           System.out.println("Enter 5 for Remove Last Student");
           System.out.println("Enter 6 for Search Student");
           System.out.println("Enter 7 for Display Student");
           System.out.println("Enter 8 for Exit");
          
           System.out.print("Enter Choice : ");
           int operation = sc.nextInt();

           switch (operation) {
            case 1:
                System.out.print("Add Student : ");
                list2.add(sc.next());
                break;

            case 2:
                System.out.print("Add Student at First : ");
                list2.addFirst(sc.next());
                break;

            case 3:
                System.out.print("Add Student at Last : ");
                list2.addLast(sc.next());
                break;

            case 4:
                list2.removeFirst();
                break;

            case 5:
                list2.removeLast();
                break;

            case 6:
                System.out.print("Search Student : ");
                String x = sc.next();
                if(list2.contains(x)){
                    System.out.println("Student Found");
                }else{
                    System.out.println("Student not Found");
                }
                break;

            case 7:
                System.out.println(list2);
                break;

            case 8:
                break;

            default:
                System.out.println("Invalid Choice");
                break;
           }
           
           System.out.print("Do You Want to Contine : Y/N ");
           choice = sc.next().charAt(0);

        }while(choice == 'y' || choice == 'Y');

        sc.close();;
        }
    
        

    }
    




