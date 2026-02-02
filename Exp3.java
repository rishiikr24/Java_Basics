import java.util.Scanner;

public class Exp3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter month number (1-12): ");
        int month = sc.nextInt();
        System.out.print("Enter room rent per day: ");
        double rentPerDay = sc.nextDouble();
        System.out.print("Enter number of days: ");
        int days = sc.nextInt();
        double totalAmount=0;
        if ((month >= 4 && month <= 6) || (month == 11 || month == 12)) {
              totalAmount = (rentPerDay + (0.20 * rentPerDay)) * days;
            System.out.println("Total amount to be paid = " + totalAmount);
        }
        else{
              totalAmount = rentPerDay * days;
             System.out.println("Total amount to be paid = " + totalAmount);
        }
        sc.close();
    }
}