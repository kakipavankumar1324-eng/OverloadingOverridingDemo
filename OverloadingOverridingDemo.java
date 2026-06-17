class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}
class Vehicle {

    void startEngine() {
        System.out.println("Vehicle engine is starting...");
    }
}
class Car extends Vehicle {

    @Override
    void startEngine() {
        System.out.println("Car engine starts with a push button.");
    }
}
public class OverloadingOverridingDemo {
    public static void main(String[] args) {

        Calculator calc = new Calculator();

        System.out.println("Addition of two numbers: " + calc.add(10, 20));
        System.out.println("Addition of three numbers: " + calc.add(10, 20, 30));

        Vehicle vehicle = new Vehicle();
        vehicle.startEngine();

        Car car = new Car();
        car.startEngine();
    }
}