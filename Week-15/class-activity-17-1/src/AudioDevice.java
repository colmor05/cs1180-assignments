public class AudioDevice extends Device {
    private int volume;

    public AudioDevice(String deviceName, int volume) {
        super(deviceName);
        setVolume(volume);
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int level) {
        if (level < 0 || level > 100) {
            System.out.println("Error: Volume must be between 0 and 100");
        } else {
            volume = level;
        }
    }

    public void playMusic(String song) {
        System.out.println(getDeviceName() + " is playing " + song + " at " + volume + "%.");
    }
}
