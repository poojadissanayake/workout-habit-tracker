import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Tracker tracker = new Tracker();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("==== Tracker ====");
            System.out.println("1 - Add workout");
            System.out.println("2 - Add habit");
            System.out.println("3 - View all workouts");
            System.out.println("4 - View all habits");
            System.out.println("5 - Exit");
            System.out.println("Choose an option: ");

            //        input validation
            if (!sc.hasNextInt()) {
                System.out.println("Please enter a number between 1 - 5");
                sc.nextLine();
                continue;
            }

            int input = sc.nextInt();
//            clear new line after number input
            sc.nextLine();

            switch (input) {
                case 1:
                    tracker.addWorkout(sc);
                    break;
                case 2:
                    tracker.addHabit(sc);
                    break;
                case 3:
                    tracker.showAllWorkouts();
                    break;
                case 4:
                    tracker.showAllHabits();
                    break;
                case 5:
                    System.out.println("Exiting..");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid input, Try again!");
            }
        }
        sc.close();
    }
}
