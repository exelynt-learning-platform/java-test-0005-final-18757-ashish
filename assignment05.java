/**
 * Program to print a sequential number pattern using nested loops.
 * 
 * Pattern:
 * 1
 * 2 3
 * 4 5 6
 * 7 8 9 10
 * 11 12 13 14 15
 */
public class assignment05 {
    public static void main(String[] args) {
        int rows = 5;
        int count = 1;

        for (int i = 1; i <= rows; i++) {
            // Inner loop to print numbers in each row
            for (int j = 1; j <= i; j++) {
                System.out.print(count);
                
                // Add space between numbers in the same row
                if (j < i) {
                    System.out.print(" ");
                }
                
                count++; // Increment the sequential number
            }
            // Move to the next line after completing a row
            System.out.println();
        }
    }
}
