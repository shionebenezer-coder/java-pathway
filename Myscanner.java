import java.util.Scanner;

public class Myscanner {

    public static void main(String[] args) {
        Scanner Scan = new Scanner(System.in);
        System.out.print("Enter Your Name : ");
        String Name = Scan.nextLine();

        System.out.print("Enter Your Age : ");
        int age = Scan.nextInt();
       
        System.out.println(Name);
        System.out.println(age);


    }
}
