package Lr1;

import java.util.Scanner;

public class Example8 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Input day of the week: ");
        String dayOfWeek = in.nextLine();

        System.out.println("Input month: ");
        String month = in.nextLine();

        System.out.println("Input date: ");
        int day = in.nextInt();

        System.out.println("Today is " + dayOfWeek + ", " + day + " of " + month);
        in.close();
    }
}
