package interviewProblems.ArrayProblems;

public class CountEvenOrOdd {
    public static void main(String[] args) {
        int[] arr = {10,1,12,35,67,98,45,22,33};
        int even =0;
        int odd = 0;
        for (int value : arr){
            if(value% 2 == 0){
                even++;
            }else{
                odd++;
            }
        }
        System.out.println("The no of Even no is :" + even);
        System.out.println("The no of Odd no is :" + odd);

    }
}
