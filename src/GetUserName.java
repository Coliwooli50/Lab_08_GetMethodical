import java.util.Scanner;

public class GetUserName {
    public static void main (String[] args) {
        Scanner in = new Scanner(System.in);

        String firstName = Safeinput.getNonZeroLenString(in, "Enter your user name");
        String lastName = Safeinput.getNonZeroLenString(in, "Enter your last name");
        System.out.println("Your user name is: " + firstName + " " + lastName);


    }
}