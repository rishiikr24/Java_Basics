import java.util.Scanner;
import java.util.Random; // Added import for Random class

// Base class
abstract class Shipment {
    private String id;
    private double weight;

    public Shipment(String id, double weight) {
        this.id = id;
        this.weight = weight;
    }

    public abstract double calculateCost();

    public void displayInfo() {
        System.out.println("ID: " + id + ", Weight: " + weight + " kg");
    }

    // Nested static class for TrackingInfo
    public static class TrackingInfo {
        private String status;

        public TrackingInfo(String status) {
            this.status = status;
        }

        public void updateStatus() {
            System.out.println("Tracking update: " + status);
        }
    }

    // Getter
    public String getId() { return id; }
    public double getWeight() { return weight; }
}

// Subclass AirFreight
class AirFreight extends Shipment {
    public AirFreight(String id, double weight) {
        super(id, weight);
    }

    @Override
    public double calculateCost() {
        return getWeight() * 10.0; // $10 per kg for air freight
    }
}

// Subclass GroundFreight
class GroundFreight extends Shipment {
    public GroundFreight(String id, double weight) {
        super(id, weight);
    }

    @Override
    public double calculateCost() {
        return getWeight() * 5.0; // $5 per kg for ground freight
    }
}

// Main class
public class LogisticsSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random(); // Moved Random instance creation here, outside the loop
        String continueChoice;

        do {
            System.out.println("Enter shipment type (Air/Ground): ");
            String type = scanner.nextLine();

            System.out.println("Enter ID: ");
            String id = scanner.nextLine();

            System.out.println("Enter weight: ");
            double weight = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            Shipment shipment;
            if (type.equalsIgnoreCase("Air")) {
                shipment = new AirFreight(id, weight);
            } else {
                shipment = new GroundFreight(id, weight);
            }

            shipment.displayInfo();
            System.out.println("Cost: $" + shipment.calculateCost());

            // Modified tracking section
            System.out.println("Do you want to track your shipment? (yes/no): ");
            String trackChoice = scanner.nextLine();

            if (trackChoice.equalsIgnoreCase("yes")) {
                System.out.println("Enter your shipment ID to verify: ");
                String verifyId = scanner.nextLine();
                if (verifyId.equals(shipment.getId())) {
                    // Randomly generate tracking status
                    int choice = rand.nextInt(4) + 1; // Generates 1, 2, 3, or 4 randomly

                    String status;
                    switch (choice) {
                        case 1:
                            status = "In Transit";
                            break;
                        case 2:
                            status = "Delivered";
                            break;
                        case 3:
                            status = "Delayed";
                            break;
                        case 4:
                            status = "Out for Delivery";
                            break;
                        default:
                            status = "Unknown Status";
                            break;
                    }

                    Shipment.TrackingInfo track = new Shipment.TrackingInfo(status);
                    track.updateStatus();
                } else {
                    System.out.println("Invalid");
                }
            }

            System.out.println("Do you want to process another shipment? (yes/no): ");
            continueChoice = scanner.nextLine();
        } while (continueChoice.equalsIgnoreCase("yes"));

        System.out.println("Thank you for using our service...");
        scanner.close();
    }
}