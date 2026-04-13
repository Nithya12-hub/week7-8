public class NaturalSum {
    public static void main(String[] args) {
        int n = 10; // Example input
        if (n <= 0) {
            System.out.println("Not a natural number.");
        } else {
            int recResult = sumRecursive(n);
            int formResult = sumFormula(n);
            System.out.println("Recursive Sum: " + recResult);
            System.out.println("Formula Sum: " + formResult);
            System.out.println("Results Match: " + (recResult == formResult));
        }
    }

    public static int sumRecursive(int n) {
        if (n <= 1) return n;
        return n + sumRecursive(n - 1);
    }

    public static int sumFormula(int n) {
        return (n * (n + 1)) / 2;
    }
}
