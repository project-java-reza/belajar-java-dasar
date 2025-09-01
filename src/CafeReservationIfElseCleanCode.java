import java.util.Scanner;

public class CafeReservationIfElseCleanCode {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String name, gender, day, result;
        int age, attractive;
        double money;

        System.out.println("Please insert your name ? ");
        name = input.next();

        System.out.println("How old are you ?");
        age = input.nextInt();

        System.out.println("What is your gender (Female/male) ? ");
        gender = input.next();

        System.out.println("How attractive are you (1-10) ? ");
        attractive = input.nextInt();

        System.out.println("How much money do you have ? ");
        money = input.nextDouble();

        System.out.println("What day do you want to make a Reservation ? ");
        day = input.next();

        result = evaluateReservation(gender, age, attractive, money, day);

        System.out.println();
        System.out.println("Hi " + name + ", Thank you for using Application");
        System.out.println("Following results for your Reservation" + result);
    }

    private static String evaluateReservation(String gender, int age, int attractive, double money, String day) {
        String result;

        if (day.equalsIgnoreCase("Monday")) {
            result = canReserveMonday(age, money);
        } else if (day.equalsIgnoreCase("Tuesday")) {
            result = canReserveTuesday(age, money);
        } else if (day.equalsIgnoreCase("Wednesday")) {
            result = canReserveWednesday(gender, age, attractive, money);
        } else if (day.equalsIgnoreCase("Thursday")) {
            result = canReserveThursday(gender, age, attractive, money);
        } else if (day.equalsIgnoreCase("Friday")) {
            result = canReserveFriday(gender, age, money, attractive);
        } else if (day.equalsIgnoreCase("Saturday") || day.equalsIgnoreCase("Sunday")) {
            result = canReserveWeekend(age, money);
        } else {
            result = "Invalid day input";
        }
        return result;
    }

    private static String canReserveMonday(int age, double money) {
        String result;
        if (age >= 20 && age <= 30 && money >= 500) {
            result = "Reservation Successfully, You can order On Monday. Young Night.";
        } else {
            result = "Sorry you can't order On Monday!!!. Because it is for Young Night";
        }
        return result;
    }

    private static String canReserveTuesday(int age, double money) {
        String result;
        if (age >= 31 && age <= 50 && money >= 250) {
            result = "Reservation Successfully, You can order On Tuesday. Oldest Night.";
        } else {
            result = "Sorry you can't order On Tuesday!!!. Because it is for Oldest Night";
        }
        return result;
    }


    private static String canReserveWednesday(String gender, int age, int attractive, double money) {
        String result;

        if (gender.equalsIgnoreCase("Female") && age >= 20 && age <= 35 && attractive >= 8 && money >= 300) {
            result = "Reservation Successfully, You can order On Wednesday. Ladies Night.";
        } else {
            result = "Sorry you can't order On Wednesday!!!. Because it is for Ladies Night";
        }
        return result;
    }

    private static String canReserveThursday(String gender, int age, int attractive, double money) {
        String result;
        if (gender.equalsIgnoreCase("Female") && age >= 21 && age <= 30 && attractive >= 8 && money >= 300) {
            result = "Reservation Successfully, You can order On Thursday. Party Night for Single.";
        } else if (gender.equalsIgnoreCase("Male") && age >= 21 && age <= 30 && money >= 1000) {
            result = "Reservation Successfully, You can order On Thursday. Party Night for Single.";
        } else {
            result = "Sorry you can't order On Thursday!!!. Because it is for Party Night for Single";
        }
        return result;
    }


    private static String canReserveFriday(String gender, int age, double money, int attractive) {
        String result;
        if (gender.equalsIgnoreCase("Female") && age >= 31 && age <= 45 && money >= 1000) {
            result = "Reservation Successfully, You can order On Friday. Women Night.";
        } else if (gender.equalsIgnoreCase("Male") && age >= 21 && age <= 25 && attractive >= 8) {
            result = "Reservation Successfully, You can order On Friday. Women Night.";
        } else {
            result = "Sorry you can't order On Friday!!!. Because it is for Women Night";
        }
        return result;
    }

    private static String canReserveWeekend(int age, double money) {
        String result;
        if (age >= 18 && age <= 60 && money >= 100) {
            result = "Reservation Successfully, You can order On Weekend. Weekend Freedom.";
        } else {
            result = "Sorry you can't order On Weekend!!!. Because it is for Weekend Freedom";
        }
        return result;
    }
}