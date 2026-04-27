import java.util.Scanner;

public class JRP {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter radius: ");
        double radius = scan.nextDouble();

        double area = Math.PI * radius * radius;
        double perimeter = 2 * Math.PI * radius;

        System.out.println("Area = " + area);
        System.out.println("Perimeter = " + perimeter);
        
        scan.close();
    }
}

