package com.example.bitside.converters;

public class BinaryConverter {
    public static String convert(double number) {
        try {
            // Check if it's an integer
            if (number != (int) number) {
                return "Use integer for binary";
            }

            int intValue = (int) number;

            if (intValue == 0) {
                return "0";
            }

            if (intValue > 0) {
                // Positive numbers - standard binary conversion
                return convertPositive(intValue);
            } else {
                // Negative numbers - two's complement with minimum bits
                return convertNegative(intValue);
            }

        } catch (Exception e) {
            return "Conversion error";
        }
    }

    private static String convertPositive(int number) {
        StringBuilder binary = new StringBuilder();
        int n = number;

        while (n > 0) {
            binary.insert(0, n % 2);
            n = n / 2;
        }

        return binary.toString();
    }

    private static String convertNegative(int number) {
        // For negative numbers, we need at least 2 bits (10 for -2, but that's ambiguous)
        // So we use minimum bits to avoid ambiguity: 4 bits for -1 to -8, etc.

        int positiveValue = Math.abs(number);

        // Calculate minimum bits needed
        int minBits = calculateMinimumBits(positiveValue);

        // Calculate two's complement
        int mask = (1 << minBits) - 1;
        int twosComplement = (~positiveValue + 1) & mask;

        // Convert to binary
        String binary = Integer.toBinaryString(twosComplement);

        // Pad with leading 1s to maintain negative representation
        if (binary.length() < minBits) {
            // Pad with leading 1s for negative numbers in two's complement
            int padding = minBits - binary.length();
            StringBuilder result = new StringBuilder();
            for (int i = 0; i < padding; i++) {
                result.append('1');
            }
            result.append(binary);
            return result.toString();
        }

        return binary;
    }

    private static int calculateMinimumBits(int positiveValue) {
        // For negative numbers, we need enough bits to represent:
        // - The positive value + 1 (for the sign)
        // - Minimum 2 bits, but that only works for -1 (11) and -2 (10)

        if (positiveValue == 1) return 2;  // -1: 11
        if (positiveValue <= 3) return 3;  // -2 to -4: 110, 101, 100
        if (positiveValue <= 7) return 4;  // -5 to -8: 1011, 1010, 1001, 1000
        if (positiveValue <= 15) return 5;
        if (positiveValue <= 31) return 6;
        if (positiveValue <= 63) return 7;
        if (positiveValue <= 127) return 8;
        if (positiveValue <= 255) return 9;
        if (positiveValue <= 511) return 10;
        return 32; // Default to 32 bits for larger numbers
    }
}