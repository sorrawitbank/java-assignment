public abstract class MusicDevice {
    public String brand;

    public String info() {
        return "Music device " + brand + " brand";
    }

    abstract String connect();
}
