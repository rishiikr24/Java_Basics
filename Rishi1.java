public class Rishi1 {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Provide one or more numbers as command line arguments");
            return;
        }

        double sum = 0.0;
        int validCount = 0;

        for (String arg : args) {
            try {
                sum += Double.parseDouble(arg);
                validCount++;
            } catch (NumberFormatException e) {
                System.err.println("Invalid number: " + arg + ". Skipping.");
            }
        }

        if (validCount == 0) {
            System.out.println("No valid numbers provided.");
            return;
        }

        double average = sum / validCount;
        System.out.println("Total valid numbers entered: " + validCount);
        System.out.println("Sum of numbers: " + sum);
        System.out.println("Average of numbers: " + average);
    }
}
