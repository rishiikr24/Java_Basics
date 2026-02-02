import java.util.Scanner;

public class Exp13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine().trim();
        if (input.isEmpty()) {
            System.out.println("Number of words: 0");
        } else {
            String[] words = input.split("\\s+");
            System.out.println("Number of words: " + words.length);
        }

        sc.close();
    }
}
