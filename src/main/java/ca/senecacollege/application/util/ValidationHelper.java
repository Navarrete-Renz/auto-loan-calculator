/**********************************************
 Workshop #03
 Course:<APD545> - Term S
 Last Name:<Navarrete>
 First Name:<Renz>
 ID:<121702237>
 Section:<NCC>
 This assignment represents my own work in accordance with Seneca Academic Policy.
 Signature: RN
 Date:<2026-06-25>
 **********************************************/
package ca.senecacollege.application.util;

public class ValidationHelper {

    /**
     * Validates a string based on the provided parameters
     * @param str The string to validate
     * @param minLength The minimum length of the string
     * @param maxLength The maximum length of the string
     * @param regex The regular expression to match
     * @param fieldName The name of the field being validated
     * @return null if the string is valid, otherwise the first error message encountered
     */
    public static String validateString(String str, int minLength, int maxLength, String regex, String fieldName) {
        String emptyError = ValidationHelper.validateNotEmpty(str, fieldName);
        if (emptyError != null) return emptyError;

        if (minLength > 0 && maxLength > 0) {
            String lengthError = ValidationHelper.validateLengthRange(str, minLength, maxLength, fieldName);
            if (lengthError != null) return lengthError;
        }

        if (regex != null) {
            String regexError = ValidationHelper.validatePattern(str, regex, fieldName);
            if (regexError != null) return regexError;
        }
        return null;
    }

    /**
     * Validates that a string is not empty
     * @param value The value to validate
     * @param fieldName The name of the field being validated
     * @return null if the string is not empty, otherwise the error message
     */
    public static String validateNotEmpty(Object value, String fieldName) {
        if (value == null) { return fieldName + " cannot be empty"; }
        if (value.toString().isEmpty()) { return fieldName + " cannot be empty"; }
        return null;
    }

    /**
     * Validates that a string is between a minimum and maximum length
     * @param str The string to validate
     * @param minLength The minimum length of the string
     * @param maxLength The maximum length of the string
     * @param fieldName The name of the field being validated
     * @return null if the string is within the length range, otherwise the error message
     */
    public static String validateLengthRange(String str, int minLength, int maxLength, String fieldName) {
        if (str.length() < minLength || str.length() > maxLength) {
            return fieldName + " must be between " + minLength + " and " + maxLength + " characters";
        }
        return null;
    }

    /**
     * Validates that a string matches a regular expression
     * @param str The string to validate
     * @param regex The regular expression to match
     * @param fieldName The name of the field being validated
     * @return null if the string matches the regular expression, otherwise the error message
     */
    public static String validatePattern(String str, String regex, String fieldName) {
        if (!str.matches(regex)) {
            return fieldName + " is not in the correct format";
        }
        return null;
    }

    /**
     * Validates a number based on the provided parameters
     * @param value The number to validate
     * @param min The minimum value of the number
     * @param max The maximum value of the number
     * @param fieldName The name of the field being validated
     * @return null if the number is valid, otherwise the first error message encountered
     */
    public static String validateNumber(Number value, Number min, Number max, boolean minExclusive, String fieldName) {
        String emptyError = ValidationHelper.validateNotEmpty(value, fieldName);
        if (emptyError != null) return emptyError;

        if (min.doubleValue() > 0 && max.doubleValue() > 0) {}
        String rangeError = ValidationHelper.validateNumberRange(value, min, max, minExclusive, fieldName);
        if (rangeError != null) return rangeError;

        return null;
    }

    /**
     * Validates that a number is between a minimum and maximum value
     * @param value The number to validate
     * @param min The minimum value of the number
     * @param max The maximum value of the number
     * @param minExclusive Whether the minimum value is inclusive
     * @param fieldName The name of the field being validated
     * @return null if the number is valid, otherwise the error message
     */
    public static String validateNumberRange(Number value, Number min, Number max, boolean minExclusive, String fieldName) {
        if (minExclusive && value.doubleValue() <= min.doubleValue()) {
            return fieldName + " must be greater than " + min.doubleValue();
        }
        if (value.doubleValue() < min.doubleValue() || value.doubleValue() > max.doubleValue()) {
            return fieldName + " must be between " + min.doubleValue() + " and " + max.doubleValue() ;
        }
        return null;
    }
}
