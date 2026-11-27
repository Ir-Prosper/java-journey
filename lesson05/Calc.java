public class Calc {
    public static void main(String[] args) {
        int apples = 17;
        int people = 5;
        System.out.println("Each gets: " + apples / people);
        System.out.println("Left over: " + apples % people);
        double average = (15 + 10 + 20)/3.0;
        System.out.println("Average: " + average);
        System.out.println("Sum: " + 2 + 3);
        System.out.println("Sum: " + (2 + 3));

        // int result = 9 / 2.0;

        // RUNTIME ERROR TEST: division by zero
        // System.out.println(5 / 0);
 

    }
}