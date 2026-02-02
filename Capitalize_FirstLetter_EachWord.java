public class Capitalize_FirstLetter_EachWord {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String str = scanner.nextLine();
        String[] words = str.split(" ");
        StringBuilder capitalizedStr = new StringBuilder();

        for (String word : words) {
            if (word.length() > 0) {
                String capitalizedWord = word.substring(0, 1).toUpperCase() + word.substring(1);
                capitalizedStr.append(capitalizedWord).append(" ");
            }
        }

        System.out.println(capitalizedStr.toString().trim());
        scanner.close();
    }
}
