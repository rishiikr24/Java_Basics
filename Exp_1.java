import java.util.Scanner;
public class Exp_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int k = m + n;
        int f = n - m;
        int d = m * n;
        int e = n % m;
        int u = n / m;
        System.out.println("Addition = " + k);
        System.out.println("Subtract = " + f);
        System.out.println("Multiply = " + d);
        System.out.println("Remainder = " + e);
        System.out.println("Quotient = " + u);
        sc.close();
    }
}
