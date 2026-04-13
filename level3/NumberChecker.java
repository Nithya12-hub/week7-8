import java.util.Scanner;

public class NumberChecker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to check: ");
        int number = sc.nextInt();

        // 1. Find count of digits
        int count = countDigits(number);
        System.out.println("Total digits: " + count);

        // 2. Store digits in array
        int[] digits = getDigitsArray(number, count);
        
        // 3. Check for Duck Number
        if (isDuckNumber(digits)) {
            System.out.println(number + " is a Duck Number.");
        } else {
            System.out.println(number + " is NOT a Duck Number.");
        }

        // 4. Check for Armstrong Number
        if (isArmstrong(number, digits)) {
            System.out.println(number + " is an Armstrong Number.");
        } else {
            System.out.println(number + " is NOT an Armstrong Number.");
        }

        // 5. Find Largest and Second Largest
        findLargestAndSecond(digits);

        // 6. Find Smallest and Second Smallest
        findSmallestAndSecond(digits);
        
        sc.close();
    }

    // Method to Find the count of digits in the number
    public static int countDigits(int num) {
        if (num == 0) return 1;
        int n = Math.abs(num);
        int count = 0;
        while (n > 0) {
            n /= 10;
            count++;
        }
        return count;
    }

    // Method to Store the digits of the number in a digits array
    public static int[] getDigitsArray(int num, int count) {
        int[] digits = new int[count];
        int n = Math.abs(num);
        for (int i = count - 1; i >= 0; i--) {
            digits[i] = n % 10;
            n /= 10;
        }
        return digits;
    }

    // A duck number is a number that has a zero digit present in it (but not as a leading zero)
    // Note: Since we are taking input as an int, leading zeros are naturally ignored.
    public static boolean isDuckNumber(int[] digits) {
        for (int d : digits) {
            if (d == 0) return true;
        }
        return false;
    }

    // Armstrong number: sum of digits raised to the power of the number of digits
    public static boolean isArmstrong(int originalNum, int[] digits) {
        int power = digits.length;
        long sum = 0;
        for (int d : digits) {
            sum += Math.pow(d, power);
        }
        return sum == originalNum;
    }

    // Method to find the largest and second largest elements
    public static void findLargestAndSecond(int[] digits) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int d : digits) {
            if (d > largest) {
                secondLargest = largest;
                largest = d;
            } else if (d > secondLargest && d != largest) {
                secondLargest = d;
            }
        }

        System.out.println("Largest digit: " + largest);
        if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("Second largest digit: No distinct value found.");
        } else {
            System.out.println("Second largest digit: " + secondLargest);
        }
    }

    // Method to find the smallest and second smallest elements
    public static void findSmallestAndSecond(int[] digits) {
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;

        for (int d : digits) {
            if (d < smallest) {
                secondSmallest = smallest;
                smallest = d;
            } else if (d < secondSmallest && d != smallest) {
                secondSmallest = d;
            }
        }

        System.out.println("Smallest digit: " + smallest);
        if (secondSmallest == Integer.MAX_VALUE) {
            System.out.println("Second smallest digit: No distinct value found.");
        } else {
            System.out.println("Second smallest digit: " + secondSmallest);
        }
    }
}
