package interviewProblems.ArrayProblems;

public class FindMinimum {
    public static void main(String[] args){
        int[] arr = {10,67,98,12,56};
        int min = arr[0];

        for(int i = 0;i<arr.length;i++){
            if (arr[i] < min){
                min = arr[i];
            }
        }

        System.out.println("The Maximum value is " + min );
    }
}
