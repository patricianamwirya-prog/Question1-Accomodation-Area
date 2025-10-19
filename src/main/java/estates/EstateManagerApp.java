package estates;

import java.util.Scanner;

public class EstateManagerApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        AccommodationArea gym = new GymArea();
        AccommodationArea swimming = new SwimmingArea();
        AccommodationArea activeArea = gym;

        System.out.println("=== Estates Manager System ===");

        char choice;
        do {
            System.out.println("\nMenu:");
            System.out.println("S - Select active area (G = Gym, P = Swimming)");
            System.out.println("W - Add occupants");
            System.out.println("X - Remove occupants");
            System.out.println("Y - Switch ON light (1–3)");
            System.out.println("Z - Switch OFF light (1–3)");
            System.out.println("R - Report status");
            System.out.println("Q - Quit");
            System.out.print("Enter option: ");
            choice = input.next().toUpperCase().charAt(0);

            switch (choice) {
                case 'S':
                    System.out.print("Enter G for Gym or P for Swimming: ");
                    char area = input.next().toUpperCase().charAt(0);
                    if (area == 'G') activeArea = gym;
                    else if (area == 'P') activeArea = swimming;
                    else System.out.println("Invalid area! Try again.");
                    break;

                case 'W':
                    System.out.print("Enter number of occupants to ADD: ");
                    int add = validateInt(input);
                    activeArea.addOccupants(add);
                    break;

                case 'X':
                    System.out.print("Enter number of occupants to REMOVE: ");
                    int remove = validateInt(input);
                    activeArea.removeOccupants(remove);
                    break;

                case 'Y':
                    System.out.print("Enter light number (1–3) to switch ON: ");
                    int lightOn = validateLight(input);
                    activeArea.switchLightOn(lightOn);
                    break;

                case 'Z':
                    System.out.print("Enter light number (1–3) to switch OFF: ");
                    int lightOff = validateLight(input);
                    activeArea.switchLightOff(lightOff);
                    break;

                case 'R':
                    activeArea.reportStatus();
                    break;

                case 'Q':
                    System.out.println("Exiting program. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option! Try again.");
            }
        } while (choice != 'Q');
    }

    // --- Input Validation ---
    private static int validateInt(Scanner input) {
        while (!input.hasNextInt()) {
            System.out.print("Invalid input! Enter an integer: ");
            input.next();
        }
        return input.nextInt();
    }

    private static int validateLight(Scanner input) {
        int num = validateInt(input);
        while (num < 1 || num > 3) {
            System.out.print("Invalid light number! Enter (1–3): ");
            num = validateInt(input);
        }
        return num;
    }
}

