public class Javaerror {
   static void checkAge(int age) { 
    if (age < 18) {
      throw new ArithmeticException("ID request denied - You MUST be at least 18 years old."); 
    } else {
      System.out.println("Identification Card granted !"); 
    }
 } 
 
 public static void main(String[] args) { 
   checkAge(17); 
 } 
}
