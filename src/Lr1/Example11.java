package lr1;

import java.util.Scanner;
import java.time.LocalDate;

public class Example11 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Input name");
        String name = in.nextLine();

        System.out.println("Input year of birth");
        int yearOfBirth = in.nextInt();

        int yearNow = LocalDate.now().getYear();
        int howOld = yearNow - yearOfBirth;

        System.out.println("Your name is " + name + ". You are " + (howOld - 1) + "-" + howOld + " years old");
        in.close();
    }
}
