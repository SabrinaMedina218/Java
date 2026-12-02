public class Main {
    public static void main(String[] args) {
       Motor motor1 = new Motor();
       Motor motor2 = new Motor ();

       motor1.brand = "Hello263";
       motor1.speed= 0.0;

       motor2.brand = "Bye839";
       motor2.speed = 0.0;

       System.out.println("=== Testing Motor 1 ===");
       motor1.displayInfo();

       motor1.setSpeed(2500.5);
       motor1.run();
       motor1.setSpeed(2500.5);
       motor1.displayInfo();
       motor1.stop();
       motor1.displayInfo();

       System.out.println("=== Testing Motor 2 ===");
       motor2.displayInfo();
       motor2.setSpeed(2500.5);
       motor2.run();
       motor2.setSpeed(2500.5);
       motor2.displayInfo();
       motor2.stop();
       motor2.displayInfo();

    }
}

