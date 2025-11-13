package Lr1;

import java.util.Scanner;
import java.time.LocalDate;

public class Example12 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Input your age");
        int age = in.nextInt();

        int yearNow = LocalDate.now().getYear();
        int yearOfBirth = yearNow - age;

        System.out.println("Your year of birth is " + (yearOfBirth - 1) + " or " + yearOfBirth);
        in.close();
    }
}
