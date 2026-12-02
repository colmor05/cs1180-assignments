public class ElectricVehicle extends Vehicle {
    private int batteryPercent;
    private double maxRangeMiles;

    public ElectricVehicle(String modelName, double maxSpeed, double maxRangeMiles) {
        super(modelName, maxSpeed);

        if (maxRangeMiles > 0) {
            getMaxRangeMiles();
        } else {
            maxRangeMiles = 200.0;
        }

        batteryPercent = 100;
    }

    public int getBatteryPercent() {
        return batteryPercent;
    }

    public void setBatteryPercent(int percent) {

        if (percent > 100 || percent < 0) {
            System.out.println("Error: Out of Bounds.");
        } else {
            batteryPercent = percent;
        }
    }

    public double getMaxRangeMiles() {
        return maxRangeMiles;
    }

    public double getEstimatedRange() {
        return (batteryPercent / 100.0) * maxRangeMiles;
    }

    @Override
    public String getStatus() {
        return super.getStatus();
    }
}
