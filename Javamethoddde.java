import java.util.Scanner;

public class Javamethoddde {

    // 1. The main method is the entry point of the program
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter value 1:");
        int a = scan.nextInt();

        System.out.println("Enter value 2:");
        int b = scan.nextInt();

        // 2. You must pass the variables 'a' and 'b' into the method
        myMethod(a, b);
        
        scan.close(); // Good practice to close the scanner
    }

    // 3. This method stays static so it can be called by the static main method
    static void myMethod(int a, int b) {
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        
        // Note: This will perform integer division (e.g., 5/2 = 2)
        if (b != 0) {
            System.out.println("Division: " + (a / b));
        } else {
            System.out.println("Division: Cannot divide by zero");
        }
        
        System.out.println("Multiplication: " + (a * b));
    }
}

