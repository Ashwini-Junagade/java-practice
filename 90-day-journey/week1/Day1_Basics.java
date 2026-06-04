public class Day1_Basics {
    public static void main(String[] args) {
        
        // Your details
        String name = "Ashwini";
        int experience = 8;
        double currentSalary = 11.5;
        double targetSalary = 18.0;
        int currentDay = 1;
        
        // Print your details
        System.out.println("Developer: " + name);
        System.out.println("Experience: " + experience + " years");
        System.out.println("Current Salary: " + currentSalary + " LPA");
        System.out.println("Target Salary: " + targetSalary + " LPA");
        
        // Calculate salary gap
        double gap = targetSalary - currentSalary;
        System.out.println("Salary Gap: " + gap + " LPA");
        
        // Days remaining
        int daysRemaining = 90 - currentDay;
        System.out.println("Days Remaining: " + daysRemaining);
        
        // Print week 1 days
        System.out.println("\nWeek 1 Progress:");
        for(int i = 1; i <= 7; i++) {
            if(i == currentDay) {
                System.out.println("Day " + i + " — In Progress ⬅ You are here");
            } else if(i < currentDay) {
                System.out.println("Day " + i + " — Done");
            } else {
                System.out.println("Day " + i + " — Pending");
            }
        }
        
        System.out.println("\nKeep going Ashwini. Every day counts.");
    }
    
}