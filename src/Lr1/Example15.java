package lr1;

import java.util.Scanner;

public class Example15 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Input number A");
        int a = in.nextInt();

        System.out.println("Input number B");
        int b = in.nextInt();

        int sum = a + b;
        int dif = a - b;

        System.out.println("A + B = " + sum + "\n" + "A - B = " + dif );
        in.close();
    }
}
