public class Javaoop {

     /* a class is a template for objects, and an object is an instance of a class.
      variables declared inside a class are called "attributes".*/
     int x = 50 ;
     int y = 10; 
     int z = x + y ;
     int u = x / y ;
     int v = x * y ;
        /* End of attributes/fields  */

    public static void main(String[] args) {
        
        Javaoop sum = new Javaoop();
        Javaoop quotient = new Javaoop();
        Javaoop product = new Javaoop();
        

        System.out.println(sum.z);
        System.out.println(quotient.u);
        System.out.println(product.v);

        System.out.println(" ");
        Javaoopsstring a = new Javaoopsstring();
        System.out.println(a.a);
    }

}