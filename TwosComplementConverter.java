package com.example.bitside.converters;

public class TwosComplementConverter {
    public static String convert(double number) {
        try {
            // Check if it's an integer
            if (number != (int) number) {
                return "Integer required";
            }

            int intValue = (int) number;

            // Handle 8-bit two's complement range
            if (intValue < -128 || intValue > 127) {
                return "Out of 8-bit range";
            }

            // Convert to 8-bit two's complement
            byte byteValue = (byte) intValue;
            String binary = String.format("%8s", Integer.toBinaryString(byteValue & 0xFF))
                    .replace(' ', '0');

            return binary;

        } catch (Exception e) {
            return "Conversion error";
        }
    }
}