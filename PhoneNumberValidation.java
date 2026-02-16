import java.util.Scanner;
import java.util.regex.Pattern;

public class PhoneNumberValidation {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        // ask user for his/her Phillippine phone number.
        System.out.print("Please enter a Philippine phone number: ");
        String inputNum = sc.nextLine();
        
        // required regex format for Phillippines phone number.
        String format = "^(\\+63|0)\\d{10}$";
        Pattern pattern = Pattern.compile(format);
        boolean valid = Pattern.matches(format, inputNum);
        
        sc.close();
        
        // checks if the phone number inputed are valid within Phillippines.
        if (!valid) {
            
            System.out.println(inputNum + " is invalid phone number in Phillippines, please enter a valid phone number!");
            return;
            
        } else {
            
            System.out.println(inputNum + " is a valid phone number!");
        }
        
    }
}
