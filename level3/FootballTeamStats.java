import java.util.Random;

public class FootballTeamStats {

    public static void main(String[] args) {
        // Create an int array named heights of size 11
        int[] heights = new int[11];
        Random rand = new Random();

        // Populate the array with random heights between 150 and 250
        // Formula: rand.nextInt(max - min + 1) + min
        System.out.println("Player Heights (cm):");
        for (int i = 0; i < heights.length; i++) {
            heights[i] = rand.nextInt(250 - 150 + 1) + 150;
            System.out.print(heights[i] + " ");
        }
        System.out.println("\n-------------------------------");

        // Calculate and display results
        int totalSum = findSum(heights);
        double meanHeight = findMean(heights);
        int shortest = findShortest(heights);
        int tallest = findTallest(heights);

        System.out.println("Total Sum of Heights: " + totalSum + " cm");
        System.out.println("Mean Height: " + String.format("%.2f", meanHeight) + " cm");
        System.out.println("Shortest Player: " + shortest + " cm");
        System.out.println("Tallest Player: " + tallest + " cm");
    }

    // Method to find the sum of all elements
    public static int findSum(int[] arr) {
        int sum = 0;
        for (int h : arr) {
            sum += h;
        }
        return sum;
    }

    // Method to find the mean height
    public static double findMean(int[] arr) {
        if (arr.length == 0) return 0;
        return (double) findSum(arr) / arr.length;
    }

    // Method to find the shortest height
    public static int findShortest(int[] arr) {
        int min = arr[0];
        for (int h : arr) {
            if (h < min) {
                min = h;
            }
        }
        return min;
    }

    // Method to find the tallest height
    public static int findTallest(int[] arr) {
        int max = arr[0];
        for (int h : arr) {
            if (h > max) {
                max = h;
            }
        }
        return max;
    }
}