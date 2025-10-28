import java.util.Scanner;

import static java.lang.System.in;

public class DevTest {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        /// 1st test for library

        String name = getNonZeroLenString(in, "Enter your name: ");
        System.out.println("Hello " + name + "!");


// 2nd test for library

        name = Safeinput.getNonZeroLenString(in, "Enter your name: ");
        System.out.println("Hello " + name + "!");


        int numVal = getInt(in, "Enter a number: ");
        System.out.println("Your number is: " + numVal);

        numVal = getInt(in, "Enter a number: ");
        System.out.println("Your number is: " + numVal);

        Double salary = Safeinput.getDouble(in, "Enter your salary: ");
        System.out.println("Your salary is: " + salary);

        salary = Safeinput.getDouble(in, "Enter your salary: ");
        System.out.println("Your salary is: " + salary);

        int favNum = getRangedInt(in, "Enter your favorite number between 1 and 10: ", 1, 10);
        System.out.println("Your favorite number is: " + favNum);

        favNum = Safeinput.getRangedInt(in, "Enter your favorite number between 1 and 10: ", 1, 10);
        System.out.println("Your favorite number is: " + favNum);

        double price = getRangedDouble(in, "Enter a price: ", .01, 10.01);
        System.out.println("Your price is: " + price);

        price = Safeinput.getRangedDouble(in, "Enter a price: ", .01, 10.01);
        System.out.println("Your price is: " + price);

        boolean confirm = Safeinput.getYNConfirm(in, "Do you want to continue?");
        System.out.println("Your response was: " + confirm);

        String email = Safeinput.getRegExString(in, "Enter your email address: ", "^[\\w.]+@[\\w].+$");
        System.out.println("Your email address is: " + email);
    }
    /**
     * Gets a non-zero length string from the user
     *
     * @param pipe   - Scanner to use for input
     * @param prompt - Prompt to display ot the user to indicate what to input
     * @return - a non-empty string
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retString = "";
        do {
            System.out.print(prompt);
            retString = pipe.nextLine();
            if (retString.isEmpty()) {
                System.out.println("Error: String must be at least one character long.");
            }
        } while (retString.isEmpty());

        return retString;

    }

    /**
     * @param pipe   - Scanner to use for input
     * @param prompt - prompt to display to the user to indicate what to input
     * @return - any integer
     */
    public static int getInt(Scanner pipe, String prompt) {
        int retInt = 0;
        boolean done = false;
        String trash = "";
        do {
            System.out.print(prompt);
            if (pipe.hasNextInt()) {
                retInt = pipe.nextInt();
                pipe.nextLine(); // clear the newline character from the buffer
                done = true;
            } else {
                trash = pipe.nextLine();
                System.out.println("Illegal number: " + trash + ". Try again.");
            }
        } while (!done);
        return retInt;
    }

    public static int getDouble(Scanner pipe, String prompt) {
        int retVal = 0;
        boolean done = false;
        String trash = "";
        do {
            System.out.print(prompt);
            if (pipe.hasNextDouble()) {
                retVal = pipe.nextInt();
                pipe.nextLine(); // clear the newline character from the buffer
                done = true;
            } else {
                trash = pipe.nextLine();
                System.out.println("Illegal number: " + trash + ". Try again.");
            }
        } while (!done);
        return retVal;
    }

    /**
     * @param pipe
     * @param prompt
     * @param low
     * @param high
     * @return
     */

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high){
        int retVal = 0;
        boolean done = false;
        String trash = "";
        do {
            System.out.print(prompt);
            if (pipe.hasNextInt()) {
                retVal = pipe.nextInt();
                pipe.nextLine(); // clear the newline character from the buffer
                if(retVal >= low && retVal <= high){
                    done = true;
                } else {
                    System.out.println("Error: number must be between "+low+" and "+high+". Try again.");
                }
            } else {
                trash = pipe.nextLine();
                System.out.println("Illegal number: " + trash + ". Try again.");
            }
        } while (!done);
        return retVal;
    }
    /**
     * get a double within a range
     * @param pipe - Scanner to use for input
     * @param prompt-  prompt to display to the user to indicate what to input
     * @param low - lowest acceptable number
     * @param high - highest acceptable number
     * @return
     */

    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high){
        double retVal = 0;
        boolean done = false;
        String trash = "";
        do {
            System.out.print(prompt);
            if (pipe.hasNextDouble()) {
                retVal = pipe.nextDouble();
                pipe.nextLine(); // clear the newline character from the buffer
                if(retVal >= low && retVal <= high){
                    done = true;
                } else {
                    System.out.println("Error: number must be between "+low+" and "+high+". Try again.");
                }
            } else {
                trash = pipe.nextLine();
                System.out.println("Illegal number: " + trash + ". Try again.");
            }
        } while (!done);
        return retVal;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {

        String response = "";
        boolean retVal = false;
        boolean done = false;
        do{
            System.out.print(prompt + " [Y/N]: ");
            response = pipe.nextLine().toUpperCase();
            if(response.equals("Y")){
                retVal = true;
                done = true;
            } else if (response.equals("N")){
                retVal = false;
                done = true;
            } else {
                System.out.println("Invalid response. Please enter Y or N.");
            }
        } while (!done);

        return retVal;

        /**
         * get a yes/no confirmation from the user
         * @param pipe - Scanner to use for input
         * @param prompt - prompt to display to the user to indicate what to input
         * @return - true for yes, false for no
         */

    }

    /**
     * get a string that matches a regular expression
     * @param pipe - Scanner to use for input
     * @param prompt-  prompt to display to the user to indicate what to input and the RegEx
     * @param regEx - regular expression the input must match
     * @return - string that matches the regular expression
     */
    public static String getRegExString(Scanner pipe, String prompt, String regEx){
        String retString = "";
        boolean done = false;
        do {
            System.out.print(prompt + "[" + regEx +"]: ");
            retString = pipe.nextLine();
            if (retString.matches(regEx)) {
                done = true;
            } else {
                System.out.println("Error: String does not match the required format: " + regEx + "Please try again.");
            }
        } while (!done);

        return retString;
    }
}
