package com.example.bitside.converters;

public class IEEE754Converter {
    public static String convert(float number) {
        try {
            int intBits = Float.floatToIntBits(number);
            String binary = Integer.toBinaryString(intBits);

            // Pad to 32 bits
            binary = String.format("%32s", binary).replace(' ', '0');

            // Format with spacing for better readability
            String sign = binary.substring(0, 1);
            String exponent = binary.substring(1, 9);
            String mantissa = binary.substring(9);

            return String.format("%s | %s | %s", sign, exponent, mantissa);

        } catch (Exception e) {
            return "IEEE-754 conversion error";
        }
    }
}