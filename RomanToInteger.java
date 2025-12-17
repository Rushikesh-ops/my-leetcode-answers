package LeetCode;

public class RomanToInteger {
    public static int romanToInt(String s) {

        int finalValue = 0;

        switch (s.charAt(0)) {
            case 'I':
                if (s.length() == 1) {
                    return 1;
                }
                if (s.charAt(1) != 'V' && s.charAt(1) != 'X') {
                    finalValue += 1;
                }
                break;
            case 'V':
                finalValue += 5;
                break;
            case 'X':
                if (s.length() == 1) {
                    return 10;
                }
                if (s.charAt(1) != 'L' && s.charAt(1) != 'C') {
                    finalValue += 10;

                }
                break;
            case 'L':
                finalValue += 50;
                break;
            case 'C':
                if (s.length() == 1) {
                    return 100;
                }
                if (s.charAt(1) != 'D' && s.charAt(1) != 'M') {
                    finalValue += 100;
                }
                break;
            case 'D':
                finalValue += 500;
                break;
            case 'M':
                finalValue += 1000;
                break;
        }

        int length = s.length();

        for (int i = 1; i < length; i++) {

            switch (s.charAt(i)) {
                case 'I':

                    if (i + 1 == length) {
                        finalValue++;
                        break;
                    }
                    if (s.charAt(i + 1) != 'V' && s.charAt(i + 1) != 'X') {
                        finalValue++;
                    }

                    break;
                case 'V':

                    if (s.charAt(i - 1) == 'I') {
                        finalValue += 4;
                    } else {
                        finalValue += 5;
                    }

                    break;
                case 'X':

                    if (i + 1 == length) {
                        if (s.charAt(i - 1) == 'I') {
                            finalValue += 9;
                        } else {
                            finalValue += 10;
                        }
                        break;
                    }
                    if (s.charAt(i + 1) != 'L' && s.charAt(i + 1) != 'C') {
                        if (s.charAt(i - 1) == 'I') {
                            finalValue += 9;
                        } else {
                            finalValue += 10;
                        }
                    }

                    break;
                case 'L':

                    if (s.charAt(i - 1) == 'X') {
                        finalValue += 40;
                    } else {
                        finalValue += 50;
                    }

                    break;
                case 'C':

                    if (i + 1 == length) {
                        if (s.charAt(i - 1) == 'X') {
                            finalValue += 90;
                        } else {
                            finalValue += 100;
                        }
                        break;
                    }

                    if (s.charAt(i + 1) != 'D' && s.charAt(i + 1) != 'M') {
                        if (s.charAt(i - 1) == 'X') {
                            finalValue += 90;
                        } else {
                            finalValue += 100;
                        }
                    }

                    break;
                case 'D':

                    if (s.charAt(i - 1) == 'C') {
                        finalValue += 400;
                    } else {
                        finalValue += 500;
                    }

                    break;
                case 'M':

                    if (s.charAt(i - 1) == 'C') {
                        finalValue += 900;
                    } else {
                        finalValue += 1000;
                    }

                    break;
            }
        }

        return finalValue;
    }

    public static void main(String[] args) {

        System.out.println(romanToInt("IV"));
    }
}
