public class ComplexBitKeyGenerator {

    // Precomputed lookup table for (1 + i)^n where n = 0 to 10
    // Index 0 = Real part (a), Index 1 = Imaginary part (b)
    private static final int[][] BASE_TABLE = {
        {  1,   0 }, // n = 0:  1 + 0i   (|z|^2 = 1)
        {  1,   1 }, // n = 1:  1 + 1i   (|z|^2 = 2)
        {  0,   2 }, // n = 2:  0 + 2i   (|z|^2 = 4)
        { -2,   2 }, // n = 3: -2 + 2i   (|z|^2 = 8)
        { -4,   0 }, // n = 4: -4 + 0i   (|z|^2 = 16)
        { -4,  -4 }, // n = 5: -4 - 4i   (|z|^2 = 32)
        {  0,  -8 }, // n = 6:  0 - 8i   (|z|^2 = 64)
        {  8,  -8 }, // n = 7:  8 - 8i   (|z|^2 = 128)
        { 16,   0 }, // n = 8: 16 + 0i   (|z|^2 = 256)
        { 16,  16 }, // n = 9: 16 + 16i  (|z|^2 = 512)
        {  0,  32 }  // n = 10: 0 + 32i  (|z|^2 = 1024)
    };

    /**
     * Generates an AA:BB hexadecimal key from an 11-bit binary string (b0 to b10).
     */
    public static String generateKey(String bitString) {
        if (bitString == null || !bitString.matches("[01]{11}")) {
            throw new IllegalArgumentException("Input must be exactly 11 bits (e.g., \"10100000101\").");
        }

        int totalReal = 0;
        int totalImag = 0;

        for (int n = 0; n < 11; n++) {
            char bit = bitString.charAt(n);
            int a = BASE_TABLE[n][0];
            int b = BASE_TABLE[n][1];

            if (bit == '1') {
                // Rule 1 (bit = 1): Use (1 + i)^n -> (a + bi)
                totalReal += a;
                totalImag += b;
            } else {
                // Rule 1 (bit = 0): Imaginary Swap i * (1 + i)^n -> (-b + ai)
                totalReal += -b;
                totalImag += a;
            }
        }

        // Format A and B as 8-bit two's complement uppercase hex (AA:BB)
        String hexA = String.format("%02X", totalReal & 0xFF);
        String hexB = String.format("%02X", totalImag & 0xFF);

        return hexA + ":" + hexB;
    }

    public static void main(String[] args) {
        // Test 1: Our verified benchmark string
        String test1 = "10100000101";
        System.out.println("Input: " + test1 + " -> Key: " + generateKey(test1)); // Outputs 12:31

        // Test 2: All zeros (pure +90 degree rotated ladder)
        String test2 = "00000000000";
        System.out.println("Input: " + test2 + " -> Key: " + generateKey(test2));

        // Test 3: All ones (pure (1+i)^n ladder)
        String test3 = "11111111111";
        System.out.println("Input: " + test3 + " -> Key: " + generateKey(test3));
    }
}
