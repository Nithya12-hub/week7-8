public class SpringSeason {
    public static void main(String[] args) {
        // Parsing values from command line arguments
        if (args.length < 2) {
            System.out.println("Please provide month and day as command line arguments.");
            return;
        }

        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);

        // Method call
        if (isSpringSeason(month, day)) {
            System.out.println("Its a Spring Season");
        } else {
            System.out.println("Not a Spring Season");
        }
    }

    // Method to check the date range
    public static boolean isSpringSeason(int month, int day) {
        // March 20 to March 31
        if (month == 3 && day >= 20 && day <= 31) return true;
        // April and May (all days)
        if (month == 4 || month == 5) return true;
        // June 1 to June 20
        if (month == 6 && day >= 1 && day <= 20) return true;
        
        return false;
    }
}