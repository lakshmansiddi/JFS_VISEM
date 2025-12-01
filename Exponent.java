import java.util.Scanner;

public class OddEvenTest {

    public static boolean isOdd(int number) {
        return number % 2 != 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int num = sc.nextInt();

        if (isOdd(num)) {
            System.out.println("ODD");
        } else {
            System.out.println("EVEN");
        }
    }
}
