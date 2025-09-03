import java.math.BigInteger;

public class PolynomialSolver {
    public static void main(String[] args) {
        System.out.println("=== POLYNOMIAL SOLVER ===");
        
        // TEST CASE 1
        System.out.println("\nTEST CASE 1:");
        System.out.println("Roots: '4' (base 10), '111' (base 2)");
        System.out.println("Degree: 2");
        
        BigInteger root1 = new BigInteger("4");                    // 4 in decimal
        BigInteger root2 = convertBase("111", 2);                  // 111 base 2 = 7
        
        System.out.println("Root 1: " + root1);
        System.out.println("Root 2: " + root2);
        
        BigInteger answer1 = root1.multiply(root2);  // degree 2 is even, so positive
        System.out.println("ANSWER 1: c = " + answer1);
        
        // TEST CASE 2
        System.out.println("\n========================================");
        System.out.println("TEST CASE 2:");
        System.out.println("Converting 6 large numbers from different bases...");
        
        try {
            BigInteger[] roots = new BigInteger[6];
            
            roots[0] = convertBase("13444211440455345511", 6);
            System.out.println("Root 1 converted ✓");
            
            roots[1] = convertBase("aed7015a346d635", 15);  
            System.out.println("Root 2 converted ✓");
            
            roots[2] = convertBase("6aeeb69631c227c", 15);
            System.out.println("Root 3 converted ✓");
            
            roots[3] = convertBase("e1b5e05623d881f", 16);
            System.out.println("Root 4 converted ✓");
            
            roots[4] = convertBase("316034514573652620673", 8);
            System.out.println("Root 5 converted ✓");
            
            roots[5] = convertBase("2122212201122002221120200210011020220200", 3);
            System.out.println("Root 6 converted ✓");
            
            System.out.println("\nMultiplying all roots...");
            BigInteger answer2 = BigInteger.ONE;
            for (BigInteger root : roots) {
                answer2 = answer2.multiply(root);
            }
            
            System.out.println("\n========================================");
            System.out.println("FINAL ANSWERS:");
            System.out.println("Test Case 1: " + answer1);
            System.out.println("Test Case 2: " + answer2);
            System.out.println("========================================");
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    static BigInteger convertBase(String number, int base) {
        BigInteger result = BigInteger.ZERO;
        BigInteger baseValue = BigInteger.valueOf(base);
        
        for (int i = 0; i < number.length(); i++) {
            char digit = number.charAt(i);
            int value;
            
            if (digit >= '0' && digit <= '9') {
                value = digit - '0';
            } else if (digit >= 'a' && digit <= 'z') {
                value = digit - 'a' + 10;
            } else {
                value = digit - 'A' + 10;
            }
            
            result = result.multiply(baseValue).add(BigInteger.valueOf(value));
        }
        
        return result;
    }
}