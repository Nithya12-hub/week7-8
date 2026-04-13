import java.util.Scanner;

public class StudentVoteChecker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Define an array of 10 integer elements
        int[] studentAges = new int[10];
        
        System.out.println("--- Student Voting Eligibility Checker ---");

        // Loop through the array to take user input
        for (int i = 0; i < studentAges.length; i++) {
            System.out.print("Enter age for student " + (i + 1) + ": ");
            studentAges[i] = sc.nextInt();
            
            // Create an instance to call the method
            StudentVoteChecker checker = new StudentVoteChecker();
            boolean eligible = checker.canStudentVote(studentAges[i]);
            
            // Display the result
            if (eligible) {
                System.out.println("Result: Student " + (i + 1) + " can vote.");
            } else {
                System.out.println("Result: Student " + (i + 1) + " cannot vote.");
            }
            System.out.println("----------------------------------------");
        }
        
        sc.close();
    }

    /**
     * Method to check if a student is eligible to vote based on age.
     * @param age The age of the student
     * @return true if 18 or older, false if younger or negative
     */
    public boolean canStudentVote(int age) {
        // Firstly validate age for a negative number
        if (age < 0) {
            return false;
        }
        
        // Check for age 18 or above
        if (age >= 18) {
            return true;
        } else {
            return false;
        }
    }
}