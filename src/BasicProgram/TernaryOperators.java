package BasicProgram;

public class TernaryOperators {
    public static void main(String[] args) {

        int a = 15, b = 9, c = 22;

        int min = (a < b) ? (a < c ? a : c) : (b < c ? b : c);
        System.out.println("Minimum of three numbers: " + min);

        int number = 7;
        String result = (number % 2 == 0) ? "Even" : "Odd";
        System.out.println(number + " is: " + result);

        int score = 85;
        String grade = (score >= 90) ? "A"
                : (score >= 80) ? "B"
                : (score >= 70) ? "C"
                : (score >= 60) ? "D"
                : "F";
        System.out.println("Grade: " + grade);

        int num = -12;
        String sign = (num >= 0) ? "Positive" : "Negative";
        System.out.println(num + " is: " + sign);

        int value = -25;
        int absolute = (value >= 0) ? value : -value;
        System.out.println("Absolute value: " + absolute);

        int year = 2024;
        String leapYear = (year % 400 == 0) ? "Leap Year"
                : (year % 100 == 0) ? "Not a Leap Year"
                : (year % 4 == 0)   ? "Leap Year"
                : "Not a Leap Year";

        System.out.println(year + " is a: " + leapYear);
    }
}
