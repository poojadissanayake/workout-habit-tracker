public class Workout {
    private String date;
    private String type;
    private int duration;
    private String note;

    public Workout(String date, String type, int duration, String note) {
        this.date = date;
        this.type = type;
        this.duration = duration;
        this.note = note;
    }

    public void displayWorkout() {
        System.out.println("============");
        System.out.println("Date: " + date);
        System.out.println("Type: " + type);
        System.out.println("Duration: " + duration);
        System.out.println("Note: " + note);
    }
}
