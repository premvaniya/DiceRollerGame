import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Dice roller game
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        int numOfDice;
        int total = 0;

        System.out.print("Enter the # of Dice to roll: ");
        numOfDice = sc.nextInt();

        if (numOfDice > 0) {
            for (int i = 0; i < numOfDice; i++) {
                int roll = r.nextInt(6) + 1; // 1 to 6
                printDie(roll);
                System.out.println("You rolled: " + roll);
                total += roll;
            }
            System.out.println("Total: " + total);
        } else {
            System.out.println("# of dice must be greater than 0");
        }
        sc.close();
    }

    // Display ASCII of Dice
    static void printDie(int roll) {
        String[] diceFaces = {
                """
             -------
            |       |
            |   ●   |
            |       |
             -------
            """,
                """
             -------
            | ●     |
            |       |
            |     ● |
             -------
            """,
                """
             -------
            | ●     |
            |   ●   |
            |     ● |
             -------
            """,
                """
             -------
            | ●   ● |
            |       |
            | ●   ● |
             -------
            """,
                """
             -------
            | ●   ● |
            |   ●   |
            | ●   ● |
             -------
            """,
                """
             -------
            | ●   ● |
            | ●   ● |
            | ●   ● |
             -------
            """
        };
        System.out.println(diceFaces[roll - 1]);
    }
}
