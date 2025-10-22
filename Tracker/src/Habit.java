public class Habit {
    private String date;
    private String habitName;
    private boolean isDone;

    public Habit(String date, String habitName, boolean isDone) {
        this.date = date;
        this.habitName = habitName;
        this.isDone = isDone;
    }

    public void displayHabit() {
        System.out.println("======");
        if (isDone) {
            printHabit();
            System.out.println("Completed!");
        }
        else {
            printHabit();
            System.out.println("Not completed!");
        }
    }

    public void printHabit() {
        System.out.println("Date: " + date);
        System.out.println("Name: " + habitName);
    }
}
