package com.example.bitside.converters;

public class HexConverter {
    public static String convert(double number) {
        try {
            if (number == (long) number) {
                // Integer number
                long longValue = (long) number;
                return "0x" + Long.toHexString(longValue).toUpperCase();
            } else {
                // Floating point number
                float floatValue = (float) number;
                int intBits = Float.floatToIntBits(floatValue);
                return "0x" + Integer.toHexString(intBits).toUpperCase();
            }
        } catch (Exception e) {
            return "Hex conversion error";
        }
    }
}