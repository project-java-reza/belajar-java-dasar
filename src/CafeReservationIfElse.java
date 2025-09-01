import java.util.Scanner;

public class CafeReservationIfElse {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String name, gender, day, result;
        int age, appearance;
        double money;

        result = "";

        System.out.println("Welcome to Cafe Reservation 79");

        System.out.println("Please insert your name: ");
        name = input.next();

        System.out.println("How old are you ? ");
        age = input.nextInt();

        System.out.println("What is your gender (Male/Female) ? ");
        gender = input.next();

        System.out.println("How attractive are you (1-10) ? ");
        appearance = input.nextInt();

        System.out.println("How much money do you have ? ");
        money = input.nextDouble();

        System.out.println("What day do you want to make a Reservation ? ");
        day = input.next();

        /*
        *1. Condition for Monday
            Young Night:
            - Age from 20 to 30
            - All gender
            - Money start From $500
        * */

        if (day.equalsIgnoreCase("Monday")) {
            if (age >= 20 && age <= 30 && money >= 500) {
                result = "Reservation Successfully. You can order on Monday. Young Night";
            } else {
                result = "Sorry, you can't order On Monday. Because it is for Young Night";
            }

        /*
        * 2. Condition for Tuesday
            Oldest Night:
            - Age from 31 to 50
            - All gender
            - Money start from $250
        * */
        } else if (day.equalsIgnoreCase("Tuesday")) {
            if (age >= 31 && age <= 50 && money >= 250) {
                result = "Reservation Successfully. You can order on Tuesday. Oldest Night";
            } else {
                result = "Sorry, you can't order On Tuesday. Because it is for Oldest Night";
            }

        /*
        *3. Condition for Wednesday
            Ladies Night:
            - Age from 20 to 35
            - Female only
            - Must Attractive
            - Money start from $300
        * */
        } else if (day.equalsIgnoreCase("Wednesday")) {
            if (gender.equalsIgnoreCase("Female") && age >= 20 && age <= 35 && appearance >= 8 && money >= 300) {
                result = "Reservation Successfully. You can order on Wednesday. Ladies Night";
            } else {
                result = "Sorry, you can't order On Wednesday. Because it is for Ladies Night";
            }

        /*
        *4. Condition for Thursday
            Party night for single:
            - Age from 21 to 30
            - All gender
            - Female must attractive and money start from $300
            - Male must have money start $1000
        * */
        } else if (day.equalsIgnoreCase("Thursday")) {
            if (gender.equalsIgnoreCase("Female") && age >= 21 && age <= 30 && appearance >= 8 && money >= 300) {
                result = "Reservation Successfully. You can order on Thursday. Party Night for Single";
            } else if (gender.equalsIgnoreCase("Male") && age >= 21 && age <= 30 && money >= 1000) {
                result = "Reservation Successfully. You can order on Thursday. Party Night for Single";
            } else {
                result = "Sorry, you can't order On Thursday. Because it is for Party Night for Single";
            }

        /*
        * 5. Condition for Friday
            Women Night
            - All gender
            - Female age 31 to 45
            - Male age 21 to 25
            - Male must Attractive
            - Female must have money at least $1000
        * */
        } else if (day.equalsIgnoreCase("Friday")) {
            if (gender.equalsIgnoreCase("Female") && age >= 31 && age <= 45 && appearance >= 8 && money >= 1000) {
                result = "Reservation Successfully. You can order on Friday. Women Night";
            } else if (gender.equalsIgnoreCase("Male") && age >= 21 && age <= 25 && appearance >= 8) {
                result = "Reservation Successfully. You can order on Friday. Women Night";
            } else {
                result = "Sorry, you can't order On Friday. Because it is for Women Night";
            }

        /*
        *6. Condition for saturday and sunday (Weekend)
            Weekend Freedom:
            - Age 18 to 60
            - Money start from $100
        * */
        } else if (day.equalsIgnoreCase("Saturday") || day.equalsIgnoreCase("Sunday")) {
            if (age >= 18 && age <= 60 && money >= 100) {
                result = "Reservation Successfully. You can order on Weekend. Weekend Freedom";
            } else {
                result = "Sorry, you can't order On Weekend. Because it is for Weekend Freedom";
            }
        }

        System.out.println();
        System.out.println("Hi " + name + ", Thank you for using Application");
        System.out.println("Following results for your Reservation : ");
        System.out.println(result);
    }
}
