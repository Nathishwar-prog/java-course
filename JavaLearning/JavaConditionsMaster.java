/**
 * Java Conditions Master File
 * Run this file and uncomment one example at a time to practice.
 */
public class JavaConditionsMaster {

    public static void main(String[] args) {

        // ============================
        // 1. Boolean Expressions
        // ============================
        boolean result = 5 > 3;
        System.out.println("1. Boolean: " + result);

        // ============================
        // 2. Comparison Operators
        // ============================
        int a = 10, b = 20;
        System.out.println("a == b : " + (a == b));
        System.out.println("a != b : " + (a != b));
        System.out.println("a > b  : " + (a > b));
        System.out.println("a < b  : " + (a < b));
        System.out.println("a >= b : " + (a >= b));
        System.out.println("a <= b : " + (a <= b));

        // ============================
        // 3. if
        // ============================
        int marks = 75;
        if (marks >= 40) {
            System.out.println("3. Pass");
        }

        // ============================
        // 4. if-else
        // ============================
        int age = 17;
        if (age >= 18) {
            System.out.println("4. Eligible to Vote");
        } else {
            System.out.println("4. Not Eligible");
        }

        // ============================
        // 5. else-if ladder
        // ============================
        int score = 88;
        if (score >= 90) {
            System.out.println("5. Grade A");
        } else if (score >= 80) {
            System.out.println("5. Grade B");
        } else if (score >= 70) {
            System.out.println("5. Grade C");
        } else {
            System.out.println("5. Fail");
        }

        // ============================
        // 6. Nested if
        // ============================
        boolean hasLicense = true;
        age = 22;
        if (age >= 18) {
            if (hasLicense) {
                System.out.println("6. Can Drive");
            } else {
                System.out.println("6. Get a License");
            }
        }

        // ============================
        // 7. Logical Operators
        // ============================
        boolean isStudent = true;
        boolean hasID = true;

        if (isStudent && hasID)
            System.out.println("7. AND Example");

        if (isStudent || false)
            System.out.println("7. OR Example");

        if (!false)
            System.out.println("7. NOT Example");

        // ============================
        // 8. Short Circuit
        // ============================
        int x = 0;
        if (x != 0 && 10 / x > 1) {
            System.out.println("Won't execute");
        }
        System.out.println("8. Short-circuit prevented divide by zero.");

        // ============================
        // 9. switch Statement
        // ============================
        int day = 3;
        switch (day) {
            case 1:
                System.out.println("9. Monday");
                break;
            case 2:
                System.out.println("9. Tuesday");
                break;
            case 3:
                System.out.println("9. Wednesday");
                break;
            default:
                System.out.println("9. Invalid");
        }

        // ============================
        // 10. Modern switch
        // ============================
        String dayName = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            default -> "Invalid";
        };
        System.out.println("10. " + dayName);

        // ============================
        // 11. Ternary Operator
        // ============================
        String status = (age >= 18) ? "Adult" : "Minor";
        System.out.println("11. " + status);

        // ============================
        // 12. String Comparison
        // ============================
        String name = "John";
        if ("John".equals(name)) {
            System.out.println("12. String matched");
        }

        // ============================
        // 13. Real-world Examples
        // ============================

        // ATM
        int balance = 5000;
        int withdraw = 3000;
        if (balance >= withdraw) {
            balance -= withdraw;
            System.out.println("ATM Success. Remaining = " + balance);
        } else {
            System.out.println("ATM Failed");
        }

        // Login
        String username = "admin";
        String password = "1234";

        if ("admin".equals(username) && "1234".equals(password)) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Invalid Login");
        }

        // Leap Year
        int year = 2024;
        if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
            System.out.println(year + " is Leap Year");
        } else {
            System.out.println(year + " is Not Leap Year");
        }

        // Even/Odd
        int number = 15;
        if (number % 2 == 0)
            System.out.println(number + " is Even");
        else
            System.out.println(number + " is Odd");

        // Largest of Three
        int n1 = 15, n2 = 8, n3 = 25;
        if (n1 >= n2 && n1 >= n3)
            System.out.println("Largest = " + n1);
        else if (n2 >= n1 && n2 >= n3)
            System.out.println("Largest = " + n2);
        else
            System.out.println("Largest = " + n3);

        System.out.println("\n=== Practice Complete ===");
    }
}
