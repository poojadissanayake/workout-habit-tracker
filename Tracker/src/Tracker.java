import java.util.Scanner;

public class Tracker {
    private Workout[] workouts;
    private Habit[] habits;
    private int workoutCount;
    int habitCount;

    public Tracker() {
        workouts = new Workout[10];
        habits = new Habit[10];
        workoutCount = 0;
        habitCount = 0;
    }

    public void addWorkout(Scanner sc) {
        System.out.println("Add workout details: ");

        System.out.println("Date: ");
        String date = sc.nextLine();

        System.out.println("Type: ");
        String type = sc.nextLine();

        System.out.println("Duration");
        int duration = sc.nextInt();
        sc.nextLine();

        System.out.println("Notes: ");
        String note = sc.nextLine();

        Workout workout = new Workout(date, type, duration, note);
        workouts[workoutCount] = workout;
        workoutCount++;

        System.out.println("Workout added successfully!\n");

    }

    public void addHabit(Scanner sc) {
        System.out.println("Add Habit details: ");

        System.out.println("Date: ");
        String date = sc.nextLine();

        System.out.println("Habit name: ");
        String name = sc.nextLine();

        System.out.println("Completed? y/n ");
        String isCompleted = sc.nextLine();
        boolean isDone;

        if (isCompleted.toLowerCase().equals("y")) {
            isDone = true;
        }
        else {
            isDone = false;
        }

        Habit habit = new Habit(date, name, isDone);
        habits[habitCount] = habit;
        habitCount++;

        System.out.println("Habit added successfully!\n");
    }

    public void showAllWorkouts() {
        if (workoutCount == 0) {
            System.out.println("No workouts yet..");
            return;
        }
        for (int i = 0; i <workoutCount; i++) {
            workouts[i].displayWorkout();
            System.out.println();
        }
    }

    public void showAllHabits() {
        if (habitCount == 0) {
            System.out.println("No habits yet..");
            return;
        }
        for (int i = 0; i <habitCount; i++) {
            habits[i].displayHabit();
            System.out.println();
        }
    }
}
