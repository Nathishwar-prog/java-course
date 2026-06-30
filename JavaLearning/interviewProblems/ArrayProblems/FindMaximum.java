package interviewProblems.ArrayProblems;

public class FindMaximum {
    public static void main(String[] args){
        int[] arr = {10,67,98,12,56};
        int max = arr[0];

        for(int i = 0;i<arr.length;i++){
            if (arr[i] > max){
                max = arr[i];
            }
        }

        System.out.println("The Maximum value is " + max );
}
}
