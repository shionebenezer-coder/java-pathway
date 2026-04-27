import java.util.Scanner; 

public class Javaswitch {
    

    public static void main(String[] args) {
         Scanner Scan = new Scanner(System.in);
        System.out.print("Enter the Day : ");
        String day = Scan.nextLine();

        switch(day){
                case "Sunday":
                     System.out.println("Church");
                     break;

                case "Monday" :
                    System.out.println("Gym");
                    break;

                case "Tuesday" :
                    System.out.println("Sauna");
                    break;
                
                case "Wednesday" :
                    System.out.println("Movies");
                    break;

                case "Thursday" :
                    System.out.println("Shopping");
                    break;
                
                case "Friday" :
                    System.out.println("Drive");
                    break;

                case "Saturday" :
                    System.out.println("Games");
                    break;




                    }

    }
}
