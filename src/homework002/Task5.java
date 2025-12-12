package homework002;

import java.util.Scanner;

public class Task5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char again;
        int attempts;

        System.out.println("Guess My Number Game");

        do {
            attempts = 0;
            int random = (int)(1 + Math.random() * 6);

            int guess;
            do {
                System.out.print("Enter a guess between 1 and 6: ");
                guess = sc.nextInt();
                attempts++;

                if (guess > random)
                    System.out.println("Too high! The random number is " + random);
                else if (guess < random)
                    System.out.println("Too low! The random number is " + random);

            } while (guess != random);

            System.out.println("Correct! You got it in " + attempts + " guesses!");

            System.out.print("Do you want to play (Y or N)? ");
            again = sc.next().charAt(0);

        } while (again == 'Y' || again == 'y');
    }
}
