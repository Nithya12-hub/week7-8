import java.util.HashSet;
import java.util.Set;

public class OTPGenerator {

    public static void main(String[] args) {
        String[] otpStorage = new String[10];

        // 1. Generate 10 OTPs and store them in the array
        for (int i = 0; i < 10; i++) {
            otpStorage[i] = generateOTP();
            System.out.println("Generated OTP " + (i + 1) + ": " + otpStorage[i]);
        }

        // 2. Validate uniqueness
        boolean isUnique = validateUniqueness(otpStorage);

        System.out.println("---");
        System.out.println("All generated OTPs are unique: " + isUnique);
    }

    /**
     * Generates a 6-digit OTP using Math.random()
     */
    public static String generateOTP() {
        // Math.random() returns a double between 0.0 and 1.0
        // Multiplying by 900,000 and adding 100,000 ensures a range of 100,000 to 999,999
        int otp = (int) (Math.random() * 900000) + 100000;
        return String.valueOf(otp);
    }

    /**
     * Validates if all elements in the array are unique
     */
    public static boolean validateUniqueness(String[] otps) {
        Set<String> uniqueSet = new HashSet<>();
        
        for (String otp : otps) {
            // .add() returns false if the element already exists in the set
            if (!uniqueSet.add(otp)) {
                return false; 
            }
        }
        return true;
    }
}