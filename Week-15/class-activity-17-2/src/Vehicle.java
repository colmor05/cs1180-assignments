public class Vehicle {
    private String modelName;
    private double currentSpeed;
    private double maxSpeed;

    public Vehicle(String modelName, double maxSpeed) {
        modelName = "Undefined";
        
        if (maxSpeed > 0) {
            maxSpeed = getMaxSpeed();
        } else {
            maxSpeed = 100.0;
        }

        currentSpeed = 0.0;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String newModelName) {

    }

    public double getMaxSpeed() {
        return maxSpeed;
    }

    public double getCurrentSpeed() {
        return currentSpeed;
    }

    public void setCurrentSpeed(double speed) {

    }

    public String getStatus() {
        return "Model: " + modelName + " | Speed: " + currentSpeed + "/" + maxSpeed + "mph.";
    }
}
