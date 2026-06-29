public class TypeCasting {
    public static void main(String[] args){
        // Widening - Automatic conversion small to laqrge conversion .
        int a = 10;
        double b = a + 0.6;
        // int c = b; // error: incompatible types: possible lossy conversion from double to int
        System.out.println(b);

        //Narrowing - large to small
        // To resolve the error of changing the small to large above errors .
        int c = (int)b;
        System.out.println(c);


    }
}
