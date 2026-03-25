public class Car02 {
    private String brand;
    private int speed;

    public String getBrand() {
        return this.brand;
    }

    public int getSpeed() {
        return this.speed;
    }

    public void setBrand(String newBrand) {
        this.brand = newBrand;
    }

    public void setSpeed(int newSpeed) {
        if (newSpeed < 0) {
            System.out.println("Speed is not valid");
            return;
        }
        this.speed = newSpeed;
    }

    public String displayInfo() {
        return String.format("Car brand: %s, Speed: %d km/h", this.brand, this.speed);
    }
}