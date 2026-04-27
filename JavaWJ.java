import java.util.Scanner;

public class JavaWJ {
    public static void main(String[] args) {
         
        Scanner scan = new Scanner(System.in);
        System.out.print("Hours: ");
        double hours = scan.nextDouble();
 
        double salary;
        while (hours > 40) {
           System.out.println("Overtime");
           break;
        } 
    }
    }
