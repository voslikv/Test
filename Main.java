import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();


        int target = rnd.nextInt(100) + 1; // číslo 1–100
        int attempts = 0;


        System.out.println("Ahoj! Uhádneš číslo od 1 do 100?");
        System.out.println("Zadávej celé číslo a já ti řeknu, jestli je tvůj tip moc malý nebo moc velký.\n");


        while (true) {
            System.out.print("Tvůj tip: ");


// Ošetření nečíselného vstupu
            if (!sc.hasNextInt()) {
                String wrong = sc.next();
                System.out.println("\"" + wrong + "\" není celé číslo. Zkus to znovu.\n");
                continue;
            }


            int guess = sc.nextInt();
            attempts++;


            if (guess < 1 || guess > 100) {
                System.out.println("Tip musí být mezi 1 a 100.\n");
                continue;
            }


            if (guess < target) {
                System.out.println("Příliš malé.\n");
            } else if (guess > target) {
                System.out.println("Příliš velké.\n");
            } else {
                System.out.println("Správně! 🎉 Uhodl(a) jsi číslo " + target +
                        " po " + attempts + " pokusech.");
                break;
            }
        }


        sc.close();
        System.out.println("Díky za hru!");
    }
}