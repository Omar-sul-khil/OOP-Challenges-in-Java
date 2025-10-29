public class Main {
    public static void main(String[] args) {
    Car car  = new Car();
    car.setMake("Toyota");
    car.setColor("Black");
    car.setDoors(4);
    car.setConvertible(true);
    car.setModel("Land Cruiser");
        car.describeCar();
        System.out.println("model of car = "+ car.getModel());
        System.out.println("make of car = "+ car.getMake());
        System.out.println("color of car = "+ car.getColor());
        System.out.println("is it convertible  = "+ car.isConvertible());
        System.out.println("--------------------------------");
        //Second car
        Car mercedes = new Car();
        mercedes.setModel("Mercedes-Benz");
        mercedes.setMake("German");
        mercedes.setColor("Dark Blue");
        mercedes.setDoors(4);
        mercedes.setConvertible(true);
        System.out.println("model of car = "+ mercedes.getModel());
        System.out.println("make of car = "+ mercedes.getMake());
        System.out.println("color of car = "+mercedes.getColor());
        System.out.println("is the convertible = "+ mercedes.isConvertible());

    }
}
