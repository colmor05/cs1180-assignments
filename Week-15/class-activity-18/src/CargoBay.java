public class CargoBay {
    private double maxWeightKg;
    private double currentWeightKg;
    private boolean isLocked;

    public CargoBay(double maxWeightKg) {
        if (maxWeightKg <= 0) {
            maxWeightKg = 20.0;
        }

        currentWeightKg = 0.0;
        isLocked = true;
    }

    public double getMaxWeightKg() {
        return maxWeightKg;
    }

    public double getCurrentWeightKg() {
        return currentWeightKg;
    }

    public boolean isLocked() {
        return isLocked;
    }

    public void setLocked(boolean locked) {
        isLocked = locked;
    }

    public void loadPackage(double weightKg) {
        if (isLocked == true) {
            System.out.println("Error: Cargo bay is locked");
        }
        
        if (weightKg <= 0 || currentWeightKg + weightKg > maxWeightKg) {
            currentWeightKg += weightKg;
        }
    }

    public void unloadAll() {
        if (isLocked == true) {
            System.out.println("Error: Cargo bay is locked");
        } else {
            currentWeightKg = 0.0;
        }
    }
}
