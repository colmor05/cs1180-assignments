public class WheeledRobot extends Robot {
    private double currentSpeed;
    private double maxSpeed;

    public WheeledRobot(String robotId, double maxSpeed) {
        super(robotId);
        
        if (maxSpeed == 0) {
            maxSpeed = 15.0;
        }

        currentSpeed = 0.0;
    }

    public double getMaxSpeed() {
        return maxSpeed;
    }

    public double getCurrentSpeed() {
        return currentSpeed;
    }

    public void setCurrentSpeed(double currentSpeed) {
        this.currentSpeed = currentSpeed;
    }

    @Override
    public String getTelemetry() {
        return super.getTelemetry() + " | Speed: " + currentSpeed + "/" + maxSpeed + "km/h";
    }
}
