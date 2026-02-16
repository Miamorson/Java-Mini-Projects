import java.util.Scanner;

public class EnumClass {
    
    enum Year {
        
        FIRSTYEAR(1), SECONDYEAR(2), THIRDYEAR(3), FOURTHYEAR(4);
        private final int term;
        
        Year(int term) {
            this.term = term;
        }
        
        public int getTerm() {
            return this.term;
        }
        
    }


  public static void main(String args[]) {
      
      Scanner scanner = new Scanner(System.in);

      try {
          
      System.out.print("Please enter your current year [FIRSTYEAR, SECONDYEAR, THIRDYEAR, FOURTHYEAR]: ");
      String response = scanner.nextLine().toUpperCase();
          
      Year term = Year.valueOf(response);
      
      switch (term) {
          case FIRSTYEAR:
              System.out.println("You are first year and freshman.");
              break;
          case SECONDYEAR:
              System.out.println("Hindi kana fresh.");
              break;
          case THIRDYEAR: 
              System.out.println("Puro capstone na ahays.");
              break;
          case FOURTHYEAR: 
              System.out.println("OJT nalang haha.");
        }
      }
      
      catch (IllegalArgumentException i) {
          System.out.println("Please enter a valid year.");
      }
  }
}