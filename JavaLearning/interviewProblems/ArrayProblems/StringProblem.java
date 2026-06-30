package interviewProblems.ArrayProblems;

import java.util.Arrays;
import java.util.Scanner;

public class StringProblem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a no of strings you want to enter:");
        int n = sc.nextInt();
        String[] arr = new String[n];
        for(int i = 0; i < n; i++) {
            System.out.print("Enter string " + (i + 1) + ":");
            arr[i] = sc.next();
        }
        int[] strLength = new int[n];
        for(int i =0 ; i < n ; i++){
            strLength[i] = arr[i].length();
        }
       
        int max_Odd = 0;
        for(int value:strLength){
            
            if(value% 2 != 0){
                if(max_Odd<value){
                    max_Odd= value;
                }
            }
        }
        System.out.println("The Entered array : "+Arrays.toString(arr));
       
        // System.out.println(max_Odd);
        for(int i=0;i<n;i++){
            if(max_Odd == arr[i].length()){
                System.out.println(arr[i]);
            }
        }
        
        
    }
}
