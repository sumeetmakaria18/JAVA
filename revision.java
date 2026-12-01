    public class revision{
    public static void main(String[] args) {

        //q1. REVERSE NUMBER
    //     int num = 1221;
    //     int og = num;
    //     int reverse = 0;
    //   while(num > 0){
    //         int digit = num%10;
    //         reverse = reverse * 10 + digit;
    //         num = num/10;
    //     }
    //System.out.println(reverse);
        


         //q2. IS A PALINDROME OR NOT
    //     int num = 1221;
    //     int og = num;
    //     int reverse = 0;
    // while(num > 0){
    //         int digit = num%10;
    //         reverse = reverse * 10 + digit;
    //         num = num/10;
    //     }
    //     if(og == reverse){
    //         System.out.println(" is a palindrome");
    //     }else {
    //         System.out.println("is not a palindrome");
    //     }

        //Q3. COUNT NUMBER
        // int num = 5321;
        // int reverse = 0;
        // int count = 0;
        // while (num > 0){
        //     int digit = num%10;
        //      reverse = reverse * 10 + digit;
        //      num = num/10;
        //     count++;
        // }
        // System.out.println(count);

    //Q4. SUM OF DIGIT
    // int num = 55555;
    // int add = 0;
    // while(num > 0){
    //     int digit = num%10;
    //     add += digit;
    //     num = num/10;
    // }
    // System.out.println(add);

    //Q5. MAX ELEMENT
    // int[] arr = new int[5];
    // arr[0] = 10;
    // arr[1] = 20;
    // arr[2] = 25;
    // arr[3] = 9;
    // arr[4] = 28;
    // int max = arr[0];
    // for(int i = 1; i < arr.length;i++){
    //     if(max < arr[i]){
    //         max = arr[i];
    //     }

    // }
    // System.out.println(max);



    //Q6. MINIMUM ELEMENT
    // int[] arr = new int[5];
    // arr[0] = 10;
    // arr[1] = 20;
    // arr[2] = 25;
    // arr[3] = 9;
    // arr[4] = 28;
    // int min = arr[0];
    // for(int i = 1; i < arr.length;i++){
    //     if(min > arr[i]){
    //         min = arr[i];
    //     }

    // }
    // System.out.println(min);

    //Q7. SEARCH ELEMENT
    // int[] arr = new int[5];
    // arr[0] = 10;
    // arr[1] = 20;
    // arr[2] = 25;
    // arr[3] = 9;
    // arr[4] = 28;
    // int target = 30;
    // boolean present = false;
    // for(int i = 0;i < arr.length;i++){
    //    if(target == arr[i]){
    //     present = true;
    //     break;
    //    }   
    // }
    // if(present){
    //     System.out.println("element is present");
    // }else{
    //     System.out.println("element is not present");
    // }
    
    //Q8 EVEN OR ODD
    // int[] arr = new int[5];
    // arr[0] = 10;
    // arr[1] = 20;
    // arr[2] = 25;
    // arr[3] = 9;
    // arr[4] = 28;
    // int even = 0;
    // int odd = 0;
    // for(int i = 0;i < arr.length;i++){
    //     if(arr[i]%2 == 0){
    //         even++;
    //     }else{
    //         odd++;
    //     }
    // }
    // System.out.println("even: "+even);
    // System.out.println("odd: "+odd);

    //Q9. REVERSE ARRAY
        int[] arr = new int[5];
        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 25;
        arr[3] = 9;
        arr[4] = 28;
        int i = 0;
        int j = arr.length-1;
        
                while( i < j){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j--;
            }
            for(int k = 0; k < arr.length; k++) {
                System.out.println(arr[k]);
                }
        }
        
        }
    
