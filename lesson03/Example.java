public class Example {
    public static void main(String[] args) {
        String firstName = "Prosper";   // declare + assign
        int age = 34;
        
        System.out.println(firstName);
        System.out.println("Age: " + age);
        
        age = 35;                       // first change
        System.out.println("Next year: " + age);
        
        // --- NEW LINES FOR PART B ---
        System.out.println("I am now " + age); 
        age = 40;                       // second change
        System.out.println("In a few years, I will be " + age);
    }
}