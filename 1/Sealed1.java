sealed class Vehicle permits car,bike{
public void start(){
    System.out.println("vehicle start");
}
 }
  final class car extends Vehicle{
    public void run(){
        System.out.println("car is running");
    }
 }
  non-sealed class bike extends Vehicle{
    public void run(){
        System.out.println(" bike is running");
    }
 }
 public class Sealed1{
    public static void main(String[] args) {
        Vehicle v = new Vehicle();
        v.start();

        car c = new car();
        c.run();

        bike b =new bike();
        b.run();
    }

}
