package practice;

class Car {
    private int currentSpeed = 0;

    public void accelerate() {
        this.currentSpeed += 10;
        System.out.println("Car accelerates by default: +10 km/h");
    }

    public void accelerate(int speed) {
        this.currentSpeed += speed;
        System.out.println("Car accelerates by " + speed + " km/h");
    }

    public void accelerate(int speed, int seconds) {
        int increase = speed * seconds;
        this.currentSpeed += increase;
        System.out.println("Car accelerates " + speed + " km/h (speed x time)");
    }

    public void printStatus() {
        System.out.println("Current speed: " + this.currentSpeed + " km/h");
    }
}

public class Main {
    public static void main(String[] args) {
        Car myCar = new Car();

        myCar.accelerate();
        myCar.printStatus();
        System.out.println(); // Dòng trống phân tách giữa các bước

        myCar.accelerate(20);
        myCar.printStatus();
        System.out.println();
        
        myCar.accelerate(20, 1);
        myCar.printStatus();
    }
}