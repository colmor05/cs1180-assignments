public class Robot {
    private String robotId;
    private int batteryLevel;

    public Robot(String robotId) {
        robotId = "Undefined";
        batteryLevel = 100;
    }

    public String getRobotId() {
        return robotId;
    }

    public void setRobotId(String robotId) {
        this.robotId = robotId;
    }

    public int getBatteryLevel() {
        return batteryLevel;
    }

    public void setBatteryLevel(int batteryLevel) {
        this.batteryLevel = batteryLevel;
    }

    public String getTelemetry() {
        return "Robot " + robotId + " | Battery: " + batteryLevel + "%";
    }
}
