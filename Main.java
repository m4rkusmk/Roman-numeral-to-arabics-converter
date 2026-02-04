import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("* ROMAN NUMERAL TO ARABICS CONVERTER *");
        System.out.println("I, V, X, L, D, C, M");
        System.out.println("Enter a valid roman numeral to convert");
        System.out.print(">> ");
        String input = scanner.nextLine();

        String validateMessage = "";
        validateMessage = validateInput((input));
        System.out.println(validateMessage);

        if (validateMessage.equals("Converting " + input + " ...")) {
            int toPrint = calculate(input);
            if (toPrint == 0) {
                System.out.println("Cannot convert " + input);
            } else {
                System.out.println("Result: " + toPrint);
            }
        }
        scanner.close();
    }

    public static boolean checkConsecutive(String input) {

        char[] inputArr = input.toCharArray();
        int multipleCharacters = 1;
        for (int i = 1; i < inputArr.length; i++) {
            if (inputArr[i] != inputArr[i -1]) {
                multipleCharacters = 1;
            } else {
                multipleCharacters++;
            }
        }
        if (multipleCharacters > 3) {
            return true;
        }
        return false;
    }

    public static boolean checkValidAndUpper(String input) {

        List<String> valid = Arrays.asList("I", "V", "X", "L", "D", "C", "M");

        for (int i = 0; i < input.length(); i++) {
            if (Character.isDigit(input.charAt(i))) {
                return true;
            } else if (Character.isLowerCase(input.charAt(i))) {
                return true;
            } else if (Character.isUpperCase(input.charAt(i))) {
                if (valid.contains(input.charAt(i))) {
                    return false;
                }
            }
        }
        return false;
    }

    public static boolean checkInvalidSequence(String input) {

        List<String> invalidSequences = Arrays.asList("IL", "IC", "ID", "IM", "VV", "VX", "VL", "VC", "VD", "VM", "LL", "LC", "LD", "LM", "XD", "XM", "DD", "DM", "IIV", "IIX",  "VIV", "XXL", "XXC", "CCD", "CCM");

        for (int i = 0; i < invalidSequences.size(); i++) {
            if (input.contains(invalidSequences.get(i))) {
                return true;
            }
        }
        return false;
    }

    public static String validateInput(String input) {

        String message = "";

        if (input == "") {
            message = "ERROR: empty input";
        } else if (checkInvalidSequence(input)) {
            message = "ERROR: not a valid roman numeral";
        } else if (checkValidAndUpper(input)) {
            message = "ERROR: please use only upper case characters ( I, V, X, L, C, D, M )";
        } else if (input.length() > 3 && checkConsecutive(input)) {
            message = "ERROR: too many equal consecutive characters";
        } else {
            message = "Converting " + input + " ...";
        }
        return message;
    }

    public static int calculate(String input) {

        int result = 0;
        ArrayList<Integer> arabics = new ArrayList<Integer>();

        char[] inputValues = input.toCharArray();
        for (char c : inputValues) {
            switch (c) {
                case 'I': arabics.add(1); break;
                case 'V': arabics.add(5); break;
                case 'X': arabics.add(10); break;
                case 'L': arabics.add(50); break;
                case 'C': arabics.add(100); break;
                case 'D': arabics.add(500); break;
                case 'M': arabics.add(1000); break;
                default: arabics.add(0);
            }
        }

        if (input.length() == 1) {
            result = arabics.get(0);
        } else if (input.length() == 2) {
            result = calcTwo(arabics.get(0),
                    arabics.get(1));
        } else if (input.length() == 3) {
            result = calcThree(arabics.get(0),
                    arabics.get(1),
                    arabics.get(2));
        } else if (input.length() == 4) {
            result = calcFour(arabics.get(0),
                    arabics.get(1),
                    arabics.get(2),
                    arabics.get(3));
        } else if (input.length() == 5) {
            result = calcFive(arabics.get(0),
                    arabics.get(1),
                    arabics.get(2),
                    arabics.get(3),
                    arabics.get(4));
        } else if (input.length() == 6) {
            result = calcSix(arabics.get(0),
                    arabics.get(1),
                    arabics.get(2),
                    arabics.get(3),
                    arabics.get(4),
                    arabics.get(5));
        } else if (input.length() == 7) {
            result = calcSeven(arabics.get(0),
                    arabics.get(1),
                    arabics.get(2),
                    arabics.get(3),
                    arabics.get(4),
                    arabics.get(5),
                    arabics.get(6));
        } else if (input.length() == 8) {
            result = calcEight(arabics.get(0),
                    arabics.get(1),
                    arabics.get(2),
                    arabics.get(3),
                    arabics.get(4),
                    arabics.get(5),
                    arabics.get(6),
                    arabics.get(7));
        } else if (input.length() == 9) {
            result = calcNine(arabics.get(0),
                    arabics.get(1),
                    arabics.get(2),
                    arabics.get(3),
                    arabics.get(4),
                    arabics.get(5),
                    arabics.get(6),
                    arabics.get(7),
                    arabics.get(8));
        } else if (input.length() == 10) {
            result = calcTen(arabics.get(0),
                    arabics.get(1),
                    arabics.get(2),
                    arabics.get(3),
                    arabics.get(4),
                    arabics.get(5),
                    arabics.get(6),
                    arabics.get(7),
                    arabics.get(8),
                    arabics.get(9));
        } else if (input.length() == 11) {
            result = calcEleven(arabics.get(0),
                    arabics.get(1),
                    arabics.get(2),
                    arabics.get(3),
                    arabics.get(4),
                    arabics.get(5),
                    arabics.get(6),
                    arabics.get(7),
                    arabics.get(8),
                    arabics.get(9),
                    arabics.get(10));
        } else if (input.length() == 12) {
            result = calcTwelve(arabics.get(0),
                    arabics.get(1),
                    arabics.get(2),
                    arabics.get(3),
                    arabics.get(4),
                    arabics.get(5),
                    arabics.get(6),
                    arabics.get(7),
                    arabics.get(8),
                    arabics.get(9),
                    arabics.get(10),
                    arabics.get(11));
        } else if (input.length() == 13) {
            result = calcThirteen(arabics.get(0),
                    arabics.get(1),
                    arabics.get(2),
                    arabics.get(3),
                    arabics.get(4),
                    arabics.get(5),
                    arabics.get(6),
                    arabics.get(7),
                    arabics.get(8),
                    arabics.get(9),
                    arabics.get(10),
                    arabics.get(11),
                    arabics.get(12));
        } else if (input.length() == 14) {
            result = calcFourteen(arabics.get(0),
                    arabics.get(1),
                    arabics.get(2),
                    arabics.get(3),
                    arabics.get(4),
                    arabics.get(5),
                    arabics.get(6),
                    arabics.get(7),
                    arabics.get(8),
                    arabics.get(9),
                    arabics.get(10),
                    arabics.get(11),
                    arabics.get(12),
                    arabics.get(13));
        } else if (input.length() == 15) {
            result = calcFifteen(arabics.get(0),
                    arabics.get(1),
                    arabics.get(2),
                    arabics.get(3),
                    arabics.get(4),
                    arabics.get(5),
                    arabics.get(6),
                    arabics.get(7),
                    arabics.get(8),
                    arabics.get(9),
                    arabics.get(10),
                    arabics.get(11),
                    arabics.get(12),
                    arabics.get(13),
                    arabics.get(14));
        } else {
            result = 0;
        }

        return result;
    }

    public static int calcTwo(int val1, int val2) {
        int result = 0;

        if (val1 < val2) {
            result = val2 - val1;
        } else {
            result = val1 + val2;
        }
        return result;
    }

    public static int calcThree(int val1, int val2, int val3) {
        int result = 0;
        int resultBefore = calcTwo(val1, val2);

        if (val3 <= val2) {
            result = resultBefore + val3;
        } else {
            result = resultBefore - val2 - val2 + val3;
        }
        return result;
    }

    public static int calcFour(int val1, int val2, int val3, int val4) {
        int result = 0;
        int resultBefore = calcThree(val1, val2, val3);

        if (val4 <= val3) {
            result = resultBefore + val4;
        } else {
            result = resultBefore - val3 - val3 + val4;
        }
        return result;
    }

    public static int calcFive(int val1, int val2, int val3, int val4, int val5) {
        int result = 0;
        int resultBefore = calcFour(val1, val2, val3, val4);

        if (val5 <= val4) {
            result = resultBefore + val5;
        } else {
            result = resultBefore - val4 - val4 + val5;
        }
        return result;
    }

    public static int calcSix(int val1, int val2, int val3, int val4, int val5, int val6) {
        int result = 0;
        int resultBefore = calcFive(val1, val2, val3, val4, val5);

        if (val6 <= val5) {
            result = resultBefore + val6;
        } else {
            result = resultBefore - val5 - val5 + val6;
        }
        return result;
    }

    public static int calcSeven(int val1, int val2, int val3, int val4, int val5, int val6, int val7) {
        int result = 0;
        int resultBefore = calcSix(val1, val2, val3, val4, val5, val6);

        if (val7 <= val6) {
            result = resultBefore + val7;
        } else {
            result = resultBefore - val6 - val6 + val7;
        }
        return result;
    }

    public static int calcEight(int val1, int val2, int val3, int val4, int val5, int val6, int val7, int val8) {
        int result = 0;
        int resultBefore = calcSeven(val1, val2, val3, val4, val5, val6, val7);

        if (val8 <= val7) {
            result = resultBefore + val8;
        } else {
            result = resultBefore - val7 - val7 + val8;
        }
        return result;
    }

    public static int calcNine(int val1, int val2, int val3, int val4, int val5, int val6, int val7, int val8, int val9) {
        int result = 0;
        int resultBefore = calcEight(val1, val2, val3, val4, val5, val6, val7, val8);

        if (val9 <= val8) {
            result = resultBefore + val9;
        } else {
            result = resultBefore - val8 - val8 + val9;
        }
        return result;
    }

    public static int calcTen(int val1, int val2, int val3, int val4, int val5, int val6, int val7, int val8, int val9, int val10) {
        int result = 0;
        int resultBefore = calcNine(val1, val2, val3, val4, val5, val6, val7, val8, val9);

        if (val10 <= val9) {
            result = resultBefore + val10;
        } else {
            result = resultBefore - val9 - val9 + val10;
        }
        return result;
    }

    public static int calcEleven(int val1, int val2, int val3, int val4, int val5, int val6, int val7, int val8, int val9, int val10, int val11) {
        int result = 0;
        int resultBefore = calcTen(val1, val2, val3, val4, val5, val6, val7, val8, val9, val10);

        if (val11 <= val10) {
            result = resultBefore + val11;
        } else {
            result = resultBefore - val10 - val10 + val11;
        }
        return result;
    }

    public static int calcTwelve(int val1, int val2, int val3, int val4, int val5, int val6, int val7, int val8, int val9, int val10, int val11, int val12) {
        int result = 0;
        int resultBefore = calcEleven(val1, val2, val3, val4, val5, val6, val7, val8, val9, val10, val11);

        if (val12 <= val11) {
            result = resultBefore + val12;
        } else {
            result = resultBefore - val11 - val11 + val12;
        }
        return result;
    }

    public static int calcThirteen(int val1, int val2, int val3, int val4, int val5, int val6, int val7, int val8, int val9, int val10, int val11, int val12, int val13) {
        int result = 0;
        int resultBefore = calcTwelve(val1, val2, val3, val4, val5, val6, val7, val8, val9, val10, val11, val12);

        if (val13 <= val12) {
            result = resultBefore + val13;
        } else {
            result = resultBefore - val12 - val12 + val13;
        }
        return result;
    }

    public static int calcFourteen(int val1, int val2, int val3, int val4, int val5, int val6, int val7, int val8, int val9, int val10, int val11, int val12, int val13, int val14) {
        int result = 0;
        int resultBefore = calcThirteen(val1, val2, val3, val4, val5, val6, val7, val8, val9, val10, val11, val12, val13);

        if (val14 <= val13) {
            result = resultBefore + val14;
        } else {
            result = resultBefore - val13 - val13 + val14;
        }
        return result;
    }

    public static int calcFifteen(int val1, int val2, int val3, int val4, int val5, int val6, int val7, int val8, int val9, int val10, int val11, int val12, int val13, int val14, int val15) {
        int result = 0;
        int resultBefore = calcFourteen(val1, val2, val3, val4, val5, val6, val7, val8, val9, val10, val11, val12, val13, val14);

        if (val15 <= val14) {
            result = resultBefore + val15;
        } else {
            result = resultBefore - val14 - val14 + val15;
        }
        return result;
    }
}