import java.util.Arrays;

public class StringMethodsReference {

//MOST IMPORTANT STRING METHODS IN JAVA
//System.out.println(str.length());
// System.out.println(str.charAt(0));
// System.out.println(str.substring(2));
// System.out.println(str.substring(2, 5));
// System.out.println(str.equals("Java"));
// System.out.println(str.equalsIgnoreCase("java"));
// System.out.println(str.contains("Java"));
// System.out.println(str.indexOf("a"));
// System.out.println(str.lastIndexOf("a"));
// System.out.println(str.startsWith("He"));
// System.out.println(str.endsWith("ld"));
// System.out.println(str.toUpperCase());
// System.out.println(str.toLowerCase());
// System.out.println(str.trim());
// System.out.println(str.replace('a', '*'));
// System.out.println(Arrays.toString(str.split(" ")));
// System.out.println(Arrays.toString(str.toCharArray()));
// System.out.println(String.valueOf(123));
// System.out.println(str.compareTo("Hello"));
// System.out.println(str.isEmpty());
   
    public static void main(String[] args) {

        String str = "  Hello Java World  ";

        System.out.println("Original String : \"" + str + "\"");

        // Basic Methods
        System.out.println("\n=== Basic Methods ===");
        System.out.println("length() = " + str.length());
        System.out.println("charAt(1) = " + str.charAt(1));
        System.out.println("substring(2) = " + str.substring(2));
        System.out.println("substring(2,7) = " + str.substring(2, 7));

        // Comparison
        System.out.println("\n=== Comparison ===");
        System.out.println("equals(\"Hello\") = " + str.equals("Hello"));
        System.out.println("equalsIgnoreCase(\"  hello java world  \") = " +
                str.equalsIgnoreCase("  hello java world  "));

        // Searching
        System.out.println("\n=== Searching ===");
        System.out.println("contains(\"Java\") = " + str.contains("Java"));
        System.out.println("indexOf('o') = " + str.indexOf('o'));
        System.out.println("lastIndexOf('o') = " + str.lastIndexOf('o'));
        System.out.println("startsWith(\"  He\") = " + str.startsWith("  He"));
        System.out.println("endsWith(\"ld  \") = " + str.endsWith("ld  "));

        // Case Conversion
        System.out.println("\n=== Case Conversion ===");
        System.out.println("toUpperCase() = " + str.toUpperCase());
        System.out.println("toLowerCase() = " + str.toLowerCase());

        // Whitespace
        System.out.println("\n=== Whitespace ===");
        System.out.println("trim() = \"" + str.trim() + "\"");
        System.out.println("isEmpty() = " + str.isEmpty());

        // Replace
        System.out.println("\n=== Replace ===");
        System.out.println("replace('a','*') = " + str.replace('a', '*'));
        System.out.println("replace(\"Java\",\"Python\") = " +
                str.replace("Java", "Python"));

        // Split
        System.out.println("\n=== Split ===");
        System.out.println("split(\" \") = " +
                Arrays.toString(str.trim().split(" ")));

        // Character Array
        System.out.println("\n=== Character Array ===");
        System.out.println("toCharArray() = " +
                Arrays.toString(str.trim().toCharArray()));

        // String Conversion
        System.out.println("\n=== String Conversion ===");
        System.out.println("String.valueOf(100) = " + String.valueOf(100));
        System.out.println("String.valueOf(true) = " + String.valueOf(true));

        // Compare
        System.out.println("\n=== Compare ===");
        System.out.println("compareTo(\"Hello\") = " +
                str.trim().compareTo("Hello"));
        System.out.println("compareToIgnoreCase(\"hello java world\") = " +
                str.trim().compareToIgnoreCase("hello java world"));

        // Repeat & Join (Java 11+)
        System.out.println("\n=== Extra Methods ===");
        System.out.println("\"Hi\".repeat(3) = " + "Hi".repeat(3));
        System.out.println("String.join(\"-\", \"A\", \"B\", \"C\") = " +
                String.join("-", "A", "B", "C"));
    }
}