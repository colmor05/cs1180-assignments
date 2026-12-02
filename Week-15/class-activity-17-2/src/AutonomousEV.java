public class AutonomousEV extends ElectricVehicle {
    private boolean autopilotActive;
    private String destination;

    public AutonomousEV(String modelName, double maxSpeed, double maxRangeMiles) {
        super(modelName, maxSpeed, maxRangeMiles);

        autopilotActive = false;
        destination = "None";
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String newDestination) {

    }

    public boolean isAutopilotActive() {
        return autopilotActive;
    }

    public void setAutopilotActive(boolean active) {
        if (active == true && getBatteryPercent() >= 20 && !destination.equals("None")) {
            autopilotActive = true;
        } else if (active = false) {
            autopilotActive = false;
        } else {
            System.out.println("Error: Something went wrong with autopilot");
        }
    }

    public void drive(double miles) {
        if (miles > 0 && miles <= getEstimatedRange()) {
            int drain = (int) Math.round((miles / getMaxRangeMiles()) * 100);
            setBatteryPercent(getBatteryPercent() - drain);
        }

        if (autopilotActive = true) {
            setAutopilotActive(false);
            System.out.println("Set autopilot to false");
        }
    }

    @Override 
    public String getStatus() {
        if (autopilotActive == true) {
            System.out.println("Autopilot: ON");
        } else {
            System.out.println("Autopilot: OFF");
        }

        return super.toString();
    }
}
