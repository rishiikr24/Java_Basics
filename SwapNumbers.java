public class SwapNumbers {
    public static void main(String[] args) {
        float first=12.0f , second = 24.5f;
        System.out.println("Before swapping: first = " + first + ", second = " + second);
        first = first + second;
        second = first - second;
        first = first - second;
        System.out.println("After swapping: first = " + first + ", second = " +second);
    }
}
