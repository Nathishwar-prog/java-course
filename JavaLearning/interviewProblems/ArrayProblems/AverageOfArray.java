package interviewProblems.ArrayProblems;

public class AverageOfArray {
    public static void main(String[] args) {
        int[] arr= {1,2,3,4,5};
        int sum = 0;
        int n = arr.length;

        for(int i = 0;i<n;i++){
            sum += arr[i];
        }

        System.out.println("The Average of the array is " + (sum/n));
        
    }
}
