import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RhymeChecker {
    public static void main (String[] args) {

        Scanner input = new Scanner(System.in);
        boolean running = true;

        while (running) {

        System.out.print("\nEnter your first word: ");
        String fWord = input.nextLine();

        System.out.print("Enter your second word: ");
        String sWord = input.nextLine();

        String subString = fWord.substring(fWord.length() - 2);

        Pattern pattern = Pattern.compile("[a-zA-Z]{1,2}" + subString);
        Matcher matcher = pattern.matcher(sWord);

        if ( ! matcher.find()) {
            System.out.println(sWord + " does not rhymes from the first word " + fWord);
        } else {
            System.out.println(sWord + " does rhymes from the first word " + fWord);
        }

        if (running) {
            System.out.print("\nPress enter to continue...");
            input.nextLine();
    }
        input.close();
    }
}
