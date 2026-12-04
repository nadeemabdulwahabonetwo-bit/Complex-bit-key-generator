public static void runCollisionAudit() {
    java.util.Set<String> uniqueKeys = new java.util.HashSet<>();
    int totalCombinations = 1 << 11; // 2^11 = 2048 combinations (covers first 1024 as well)

    for (int i = 0; i < totalCombinations; i++) {
        // Format integer i as an 11-bit binary string
        String bits = String.format("%11s", Integer.toBinaryString(i)).replace(' ', '0');
        uniqueKeys.add(generateKey(bits));
    }

    System.out.println("Tested combinations: " + totalCombinations);
    System.out.println("Unique keys generated: " + uniqueKeys.size());
    System.out.println("Collisions: " + (totalCombinations - uniqueKeys.size()));
}
