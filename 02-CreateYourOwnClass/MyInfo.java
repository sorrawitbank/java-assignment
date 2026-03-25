public class MyInfo {
    public static void main(String[] args) {
        Car02 car1 = new Car02();
        car1.setBrand("MooMu");
        car1.setSpeed(100);
        car1.setSpeed(-10);
        System.out.println(car1.getBrand());
        System.out.println(car1.getSpeed());
        System.out.println(car1.displayInfo());
    }
}
