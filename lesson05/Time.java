public class Time {
    public static void main(String[] args) {
        int totalMinutes = 135;
        int hours = totalMinutes / 60;
        int minutes = totalMinutes % 60;
        System.out.println(hours + " hours and " + minutes + " minutes");

        // Changing the Value
        
        totalMinutes = 200;
        hours = totalMinutes / 60;
        minutes = totalMinutes % 60;
        System.out.println(hours + " hours and " + minutes + " minutes");
    }
}