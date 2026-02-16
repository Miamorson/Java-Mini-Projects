import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexLogParser {
    public static void main(String[] args) {
        String filePath = "C:\\Users\\Admin\\Documents\\log.txt";
        
        // Pre-compiled regex patterns (more efficient)
        Pattern timestampPattern = Pattern.compile("\\d{4}-\\d{2}-\\d{2}(?:T|\\s)\\d{2}:\\d{2}:\\d{2}");
        Pattern ipPattern = Pattern.compile("\\b(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\b");
        Pattern errorPattern = Pattern.compile("(?i).*\\b(error|failure)\\b.*");
        
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            int lineNum = 0;
            
            while ((line = br.readLine()) != null) {
                lineNum++;
                boolean hasError = false;
                
                // 1. Match TIMESTAMPS (ISO format or space-separated)
                Matcher timeMatcher = timestampPattern.matcher(line);
                if (timeMatcher.find()) {
                    System.out.printf("[Line %d] Timestamp: %s%n", lineNum, timeMatcher.group());
                }
                
                // 2. Match VALID IP ADDRESSES (0-255.0-255.0-255.0-255)
                Matcher ipMatcher = ipPattern.matcher(line);
                while (ipMatcher.find()) {
                    System.out.printf("[Line %d] IP: %s%n", lineNum, ipMatcher.group());
                }
                
                // 3. Match ERROR/Failure (case-insensitive)
                if (errorPattern.matcher(line).matches()) {
                    System.out.printf("[Line %d] ERROR: %s%n", lineNum, line.trim());
                    hasError = true;
                }
                
                // Optional: Print clean lines for debugging
                if (!hasError && !timeMatcher.find() && !ipMatcher.find()) {
                    System.out.printf("[Line %d] (Normal): %s%n", lineNum, line);
                }
            }
            
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
}