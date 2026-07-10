public class Car {
    private String name;
    private String engine;
    // Trong lớp Car chúng ta khai báo thuộc tính static numberOfCars:
    public static int numberOfCar;

    public Car(String name, String engine) {
        this.name = name;
        this.engine = engine;
        numberOfCar++;
    }
}

class Main {

    public static void main(String[] args) {
        Car car1 = new Car("Mazda3", "Skyactiv 3");
        System.out.println(Car.numberOfCar);
        Car car2 = new Car("Mazda6", "Skyactiv 6");
        System.out.println(Car.numberOfCar);
    }
}