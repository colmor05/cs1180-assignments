public class SmartSpeaker extends AudioDevice {
    private String wakeWord;

    public SmartSpeaker(String deviceName, int volume, String wakeWord) {
        super(deviceName, volume);
    }

    public String getWakeWord() {
        return wakeWord;
    }

    public void setWakeWord(String newWakeWord) {
        wakeWord = newWakeWord;
    }

    public void voiceCommand(String song) {
        System.out.println(wakeWord + " detected");
        playMusic(song);
    }
}
