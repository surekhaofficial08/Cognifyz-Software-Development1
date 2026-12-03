
import java.util.Scanner;

public class NumberPatterns {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("    NUMBER PATTERN GENERATOR");
        System.out.println("================================");

        System.out.println("1. Increasing Number Triangle");
        System.out.println("2. Repeated Number Triangle");
        System.out.println("3. Number Pyramid");

        System.out.print("Choose your pattern: ");
        int choice = sc.nextInt();

        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();

        if (rows <= 0) {
            System.out.println("Please enter a positive number.");
        } else {

            switch (choice) {

                case 1:
                    System.out.println("\nIncreasing Number Triangle:");

                    for (int i = 1; i <= rows; i++) {
                        for (int j = 1; j <= i; j++) {
                            System.out.print(j + " ");
                        }
                        System.out.println();
                    }
                    break;

                case 2:
                    System.out.println("\nRepeated Number Triangle:");

                    for (int i = 1; i <= rows; i++) {
                        for (int j = 1; j <= i; j++) {
                            System.out.print(i + " ");
                        }
                        System.out.println();
                    }
                    break;

                case 3:
                    System.out.println("\nNumber Pyramid:");

                    for (int i = 1; i <= rows; i++) {

                        for (int space = 1; space <= rows - i; space++) {
                            System.out.print(" ");
                        }

                        for (int j = 1; j <= i; j++) {
                            System.out.print(j + " ");
                        }

                        System.out.println();
                    }
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}
