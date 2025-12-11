package BasicProgram;

public class DecisionMaking {
    public static void main(String[] args) {

        int number = -5;
        int day = 3;

        // 1. if Statement: Check if number is positive
        if (number > 0) {
            System.out.println("The number is positive (if statement)");
        }

        // 2. if-else Statement: Check positive or negative
        if (number >= 0) {
            System.out.println("The number is positive (if-else statement)");
        } else {
            System.out.println("The number is negative (if-else statement)");
        }

        // 3. Nested if Statement: Positive, negative, or zero
        if (number > 0) {
            System.out.println("The number is positive (nested if)");
        } else if (number < 0) {
            System.out.println("The number is negative (nested if)");
        } else {
            System.out.println("The number is zero (nested if)");
        }

        // 4. switch Statement: Day of the week
        switch(day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Invalid day number");
        }
    }
}
