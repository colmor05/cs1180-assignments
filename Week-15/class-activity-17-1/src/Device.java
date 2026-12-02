public class Device {
    private String deviceName;

    public Device(String deviceName) {
        setDeviceName(deviceName);
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String newDeviceName) {
        deviceName = newDeviceName; 
    }
}
