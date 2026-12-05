public class DeliveryRover extends WheeledRobot {
    private CargoBay cargoBay;
    private String destination;

    public DeliveryRover(String robotId, double maxSpeed, double maxCargoKg) {
        super(robotId, maxSpeed);

        this.cargoBay = new CargoBay(maxCargoKg);

        destination = "Base Station";
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public CargoBay getCargoBay() {
        return cargoBay;
    }

    @Override
    public void setCurrentSpeed(double speed) {
        if (speed > 0 && !cargoBay.isLocked()) {
            System.out.println("Error: Lock cargo bay before moving");
        } else {
            super.setCurrentSpeed(speed);
        }
    }

    public void deliverTo(String targetLocation, int batteryCost) {
        if (cargoBay.isLocked() == true && getBatteryLevel() >= batteryCost) {
            destination = targetLocation;
            setBatteryLevel(batteryCost);
            super.setCurrentSpeed(0.0);
            System.out.println("Cargo delivered");
        }
    }

    @Override
    public String getTelemetry() {
        return super.getTelemetry() + " | Dest: " + destination + " | Cargo: " + 
            cargoBay.getCurrentWeightKg() + "/" + cargoBay.getMaxWeightKg() + "kg (" + 
            (cargoBay.isLocked() ? "LOCKED" : "UNLOCKED") + ")";
    }
}
