import java.util.*;
class rev{
    public static String ReverseString(String s){
        StringBuilder sb = new StringBuilder(s);
        sb.reverse();
        return sb.toString();
    }
}
public class Exp11 {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the string:");
        String s = sc.nextLine();
        rev r = new rev();
        System.out.println("Reversed String: " + r.ReverseString(s));
    }
}