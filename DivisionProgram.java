import java.util.Scanner;


public class DivisionProgram {
  public static void main(String args[]) {
   
   Scanner sc = new Scanner(System.in);
   
   int numerator, denominator, result;
   
   System.out.print("Enter a Numerator: ");
   numerator = sc.nextInt();
   
   System.out.print("Enter a Denominator: ");
   denominator = sc.nextInt();
   
  
  try {
      
   result = numerator/denominator;
   System.out.println("Result: " + numerator + " / " + denominator + " = " + result);
   
  }
  catch (ArithmeticException e) {
      
      System.out.println("Error: Arithmetic Exemptin was thrown and caught!");
  }
  
  System.out.println("End of Program...");
  
  sc.close();
  
  }
}