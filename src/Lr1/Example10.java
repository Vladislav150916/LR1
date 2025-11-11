package lr1;

import java.util.Scanner;
import java.time.LocalDate;

public class Example10 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Input year of birth");
        int yearOfBirth = in.nextInt();

        int yearNow = LocalDate.now().getYear();
        int howOld = yearNow - yearOfBirth;

        System.out.println("You are " + (howOld - 1) + "-" + howOld + " years old");
        in.close();
    }
}
