public class Smartphone extends MusicDevice implements Playable {
    public String connect() {
        return "Connect via Bluetooth...";
    }

    public String play() {
        return "Playing music from Spotify";
    }
}
