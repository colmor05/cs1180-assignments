public class Rover {
    public static void main(String[] args) throws Exception {
        DeliveryRover rover = new DeliveryRover("ROVER-07", 12.0, 25.0);

        // rover.loadPackage(10.0);

        System.out.println(rover.getTelemetry());
    }
}
