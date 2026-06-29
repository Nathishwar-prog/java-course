import java.util.Arrays;

public class ArrayRotation {
    static void leftRotate(int[] arr ,int k){
        int n = arr.length;

        for (int i=0 ; i<k;i++){
            int first = arr[0];
            for(int j = 0;j< n-1;j++){
                arr[j] = arr[j+1];
            }
            arr[n-1] = first;
        }
    }
    static void rightRotate(int[] arr,int k){
        int i,j;
        int n = arr.length;
        for (i=0;i<k;i++){
            int last = arr[n-1];
            for(j=n-1;j>0;j--){
                arr[j] = arr[j-1];

            };
            arr[0] = last;
        }
    }
    public static void main(String[] args){
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("Before Left Shift"+ Arrays.toString(arr));

        leftRotate(arr, 2);
        System.out.println("After Left Shift"+ Arrays.toString(arr));

        rightRotate(arr, 2);
        System.out.println("After Right Shift"+ Arrays.toString(arr));
    }
}
