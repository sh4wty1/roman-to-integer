public class RomanToInteger {

    public int romanToInt(String s) {
        int integerNum = 0;

        for (int i = 0; i < s.length(); i++) {

            char current = s.charAt(i);
            char next = (i + 1 < s.length()) ? s.charAt(i + 1) : ' ';

            if (current == 'I') {
                if (next == 'V') {
                    integerNum += 4;
                    i++;
                } else if (next == 'X') {
                    integerNum += 9;
                    i++;
                } else {
                    integerNum += 1;
                }
            } else if (current == 'V') {
                integerNum += 5;
            } else if (current == 'X') {
                if (next == 'L') {
                    integerNum += 40;
                    i++;
                } else if (next == 'C') {
                    integerNum += 90;
                    i++;
                } else {
                    integerNum += 10;
                }
            } else if (current == 'L') {
                integerNum += 50;
            } else if (current == 'C') {
                if (next == 'D') {
                    integerNum += 400;
                    i++;
                } else if (next == 'M') {
                    integerNum += 900;
                    i++;
                } else {
                    integerNum += 100;
                }
            } else if (current == 'D') {
                integerNum += 500;
            } else if (current == 'M') {
                integerNum += 1000;
            }
        }

        return integerNum;
    }

    public static void main(String[] args) {
        RomanToInteger sol = new RomanToInteger();
        String input = args.length > 0 ? args[0] : "MCMXCIV";
        System.out.println(sol.romanToInt(input));
    }
}
