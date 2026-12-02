public class SpeakerApp {
    public static void main(String[] args) {
        SmartSpeaker s = new SmartSpeaker("Kitchen Speaker", 50, "Hey Google");

        s.setVolume(80);
        s.setWakeWord("Computer");
        s.setVolume(120);
        s.voiceCommand("Study Jazz");

        System.out.println(s.getDeviceName());
        System.out.println(s.getVolume());
        System.out.println(s.getWakeWord());
    }
}
