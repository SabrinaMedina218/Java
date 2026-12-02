/**
 * Motor
 */
public class Motor {
    String brand;
    double speed;
    boolean isRunning;
    

    public void run() {
        isRunning = true;
        System.out.println(brand + " motor started");
    }
     public void stop(){
        isRunning = false;
        System.out.println(brand + " motor stopped");
     }
     public void setSpeed(double newSpeed){
        if (isRunning == false){ 
        System.out.println(brand + " currently stopped. Start the motor before setting speed");
        }  else {
            speed = newSpeed;
            System.out.println(brand + " speed set to " + speed + "RPM");
           }
        }


        public void displayInfo(){
            System.out.println("--- " + brand + " Motor status ---");
            if (isRunning) {
                System.out.println("Status: running");
            }  else {
                System.out.println("Status: stopped");
            }
            System.out.println("Speed:  " + speed + " RPM");
            System.out.println("---------------------------");
            }

        }

