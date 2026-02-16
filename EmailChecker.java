import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class EmailChecker {
  public static void main(String args[]) {
  
    Scanner sc = new Scanner(System.in);
    
    // ask user to enter a valid email address.
    System.out.print("Please enter a valid email address: ");
    String input = sc.nextLine();
    
    // regex format for email.
    String regex = "^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+$";
    
    Pattern pattern = Pattern.compile(regex);
    Matcher matcher = pattern.matcher(input);
    
    // checks if given email is valid or invalid.
    if (matcher.matches()) {
        
        System.out.println("The given email address is valid!");
        
    } else {
        
        System.out.println("The given email address is invalid!");
        
    }

    sc.close();
  }
}