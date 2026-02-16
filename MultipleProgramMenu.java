import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * This program provides a menu-driven interface for multiple validation utilities:
 * 1. Email validation
 * 2. Philippine phone number validation
 * 3. Log file parsing
 * Users can select which utility to run through a console menu.
 */
public class MultipleProgramMenu {
    
    public static void main(String[] args) {
        // Initialize scanner for user input
        Scanner sc = new Scanner(System.in);
        int choice;
        boolean running = true;  // Controls the main program loop
        
        // Main program loop - continues until user chooses to exit
        while (running) {
            // Display the menu options
            displayMenu();
            System.out.print("Enter your choice [1-4]: ");
            
            try {
                // Get user's menu choice
                choice = Integer.parseInt(sc.nextLine());
                
                // Execute functionality based on user's choice
                switch (choice) {
                    case 1:
                        runEmailChecker(sc);
                        break;
                    case 2:
                        runPhoneNumberValidation(sc);
                        break;
                    case 3:
                        runLogParser();
                        break;
                    case 4:
                        // Exit the program
                        System.out.println("Exiting program. Goodbye!");
                        running = false;
                        break;
                    default:
                        // Handle invalid menu choices
                        System.out.println("Invalid choice. Please enter a number between 1 and 4.");
                }
            } catch (NumberFormatException e) {
                // Handle non-numeric input
                System.out.println("Invalid input. Please enter a number.");
            }
            
            // Pause before showing menu again (unless exiting)
            if (running) {
                System.out.println("\nPress Enter to continue...");
                sc.nextLine();
            }
        }
        
        // Close scanner before program ends
        sc.close();
    }
    
    /**
     * Displays the main menu options to the user
     */
    private static void displayMenu() {
        System.out.println("\n=== Validation Program Menu ===");
        System.out.println("1. Email Address Validation");
        System.out.println("2. Philippine Phone Number Validation");
        System.out.println("3. Log File Parser");
        System.out.println("4. Exit");
    }
    
    /**
     * Validates an email address using regex pattern matching
     * @param sc Scanner object for user input
     */
    private static void runEmailChecker(Scanner sc) {
        System.out.println("\n=== Email Address Validation ===");
        System.out.print("Please enter a valid email address: ");
        String input = sc.nextLine();
        
        // Regex pattern for email validation
        String regex = "^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);
        
        // Check if input matches email pattern
        if (matcher.matches()) {
            System.out.println("The given email address is valid!");
        } else {
            System.out.println("The given email address is invalid!");
        }
    }
    
    /**
     * Validates a Philippine phone number using regex pattern matching
     * @param sc Scanner object for user input
     */
    private static void runPhoneNumberValidation(Scanner sc) {
        System.out.println("\n=== Philippine Phone Number Validation ===");
        System.out.print("Please enter a Philippine phone number: ");
        String inputNum = sc.nextLine();
        
        // Regex pattern for Philippine phone numbers
        String format = "^(\\+63|0)\\d{10}$";
        boolean valid = Pattern.matches(format, inputNum);
        
        // Validate the phone number format
        if (!valid) {
            System.out.println(inputNum + " is invalid phone number in Philippines, please enter a valid phone number!");
        } else {
            System.out.println(inputNum + " is a valid phone number!");
        }
    }
    
    /**
     * Parses a log file to extract and display:
     * - Timestamps
     * - IP addresses
     * - Error messages
     * The file path is hardcoded for this implementation.
     */
    private static void runLogParser() {
        System.out.println("\n=== Log File Parser ===");
        String filePath = "C:\\Users\\Admin\\Documents\\log.txt";  // Hardcoded file path
        
        // Pre-compiled regex patterns for efficiency
        Pattern timestampPattern = Pattern.compile("\\d{4}-\\d{2}-\\d{2}(?:T|\\s)\\d{2}:\\d{2}:\\d{2}");
        Pattern ipPattern = Pattern.compile("\\b(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\b");
        Pattern errorPattern = Pattern.compile("(?i).*\\b(error|failure)\\b.*");
        
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            int lineNum = 0;
            
            // Read the log file line by line
            while ((line = br.readLine()) != null) {
                lineNum++;
                boolean hasError = false;
                
                // 1. Check for timestamps in the line
                Matcher timeMatcher = timestampPattern.matcher(line);
                if (timeMatcher.find()) {
                    System.out.printf("[Line %d] Timestamp: %s%n", lineNum, timeMatcher.group());
                }
                
                // 2. Check for IP addresses in the line
                Matcher ipMatcher = ipPattern.matcher(line);
                while (ipMatcher.find()) {
                    System.out.printf("[Line %d] IP: %s%n", lineNum, ipMatcher.group());
                }
                
                // 3. Check for error messages in the line (case-insensitive)
                if (errorPattern.matcher(line).matches()) {
                    System.out.printf("[Line %d] ERROR: %s%n", lineNum, line.trim());
                    hasError = true;
                }
                
                // 4. Display normal lines (for debugging purposes)
                if (!hasError && !timeMatcher.find() && !ipMatcher.find()) {
                    System.out.printf("[Line %d] (Normal): %s%n", lineNum, line);
                }
            }
            
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
}