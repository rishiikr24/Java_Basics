import java.util.Scanner;

public class SwapNumberUserDefine {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); 
        System.out.print("Enter first number: ");
        float first = scanner.nextFloat(); 
        System.out.print("Enter second number: ");
        float second = scanner.nextFloat();
        System.out.println("Before swapping: first = " + first + ", second = " + second);
        first = first + second;
        second = first - second;
        first = first - second;
        System.out.println("After swapping: first = " + first + ", second = " + second);
        scanner.close();
    }
}

