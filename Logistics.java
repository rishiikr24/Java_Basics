import java.util.Scanner;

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
        if (getWeight() <= 1000) {
            return 0.0;
        } else {
            return (getWeight() - 1000) * 10.0; // $10 per kg extra for air over 1000kg
        }
    }
}

// Subclass GroundFreight
class GroundFreight extends Shipment {
    public GroundFreight(String id, double weight) {
        super(id, weight);
    }

    @Override
    public double calculateCost() {
        if (getWeight() <= 1000) {
            return 0.0;
        } else {
            return (getWeight() - 1000) * 5.0; // $5 per kg extra for ground over 1000kg
        }
    }
}

// Main class
public class Logistics {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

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
                // Present options for tracking status
                System.out.println("Choose tracking status:");
                System.out.println("1. In Transit");
                System.out.println("2. Delivered");
                System.out.println("3. Delayed");
                System.out.println("4. Out for Delivery");
                System.out.print("Enter your choice (1-4): ");
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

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
        } else {
            System.out.println("Invalid");
        }

        scanner.close();
    }
}