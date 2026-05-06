import java.time.LocalTime;

class Vehicle {
    void startEngine() {
         
    }

    
    void showTime() {
        LocalTime myObj = LocalTime.now();
        System.out.println("Current time: " + myObj);
    }
}

public class Javaan {
    public static void main(String[] args) {
        
        // Creating an anonymous class that extends Vehicle
        Vehicle myToyota = new Vehicle() {
            @Override
            void startEngine() {
                System.out.println("Toyota engine starts quietly.");
            }
        };
 
        myToyota.startEngine();
        myToyota.showTime();
    }
} 