/**
 * OOPSBannerApp is a simple Java application that demonstrates
 * basic Object-Oriented Programming concepts by printing "OOPS" 
 * as an ASCII art banner to the console.
 * 
 * This class serves as an entry point for the application and showcases
 * the use of the main method with string concatenation.
 * 
 * @author STEP Student
 * @version 2.0
 */
public class OOPSBannerApp {
    
    /**
     * Main method - entry point of the application.
     * Prints the OOPS banner using asterisks and spaces.
     * Each character is represented in a 7-line format with 9-character width.
     * 
     * @param args Command line arguments (not used in this application)
     */
    public static void main(String[] args) {
        // Line 1
        System.out.println(" ***   " + " ***   " + " ***** " + "  *****");
        // Line 2
        System.out.println("*   *  " + "*   *  " + "*     *" + " *    ");
        // Line 3
        System.out.println("*   *  " + "*   *  " + "*     *" + " *    ");
        // Line 4
        System.out.println("*   *  " + "*   *  " + "****** " + "  **** ");
        // Line 5
        System.out.println("*   *  " + "*   *  " + "*      " + "      *");
        // Line 6
        System.out.println("*   *  " + "*   *  " + "*      " + "      *");
        // Line 7
        System.out.println(" ***   " + " ***   " + "*      " + " ***** ");
    }
}
