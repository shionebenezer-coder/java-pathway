import java.util.Scanner;

public class Javacon {

    public static double salary;

    public static void main(String[] args) {
        
        Scanner scan = new Scanner(System.in);
        System.out.print("Hours: ");
        double hours = scan.nextDouble();
 
       

        double salary;
        if (hours > 40) {
            salary = (40 * 15) + ((hours - 40) * 20);
        } else {
            salary = hours * 15;
        }

        System.out.println("Salary = $" + salary);

        if (salary < 600){
            System.out.println("Increase Salary");
        }
        if (hours < 40){
            System.out.println("Under Time");
        }
        else if (hours > 40){
            System.out.println("Over Time");
        }        
        else{
            System.out.println("Regular Time");
        }
        
    }
}

