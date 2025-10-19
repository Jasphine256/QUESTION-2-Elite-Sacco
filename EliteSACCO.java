import java.util.Scanner;

public class EliteSACCO {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            double interestRate = 0.05; // 5%
            int timePeriod;
            
            System.out.print("Enter the investment time period (in years): ");
            timePeriod = scanner.nextInt();
            
            // (i) Using a For Loop
            System.out.println("\n--- Calculating Investment using FOR LOOP ---");
            for (int member = 1; member <= 3; member++) { // Assuming 3 members for example
                System.out.print("Enter principal amount for member " + member + ": ");
                double principal = scanner.nextDouble();
                double futureValue = principal * Math.pow(1 + interestRate, timePeriod);
                System.out.printf("Member %d investment value after %d years: UGX %.2f%n", member, timePeriod, futureValue);
            }
            
            // (ii) Using a While Loop
            System.out.println("\n--- Calculating Investment using WHILE LOOP ---");
            int memberCount = 1;
            System.out.print("How many members would you like to process? ");
            int numMembers = scanner.nextInt();
            
            while (memberCount <= numMembers) {
                System.out.print("Enter principal amount for member " + memberCount + ": ");
                double principal = scanner.nextDouble();
                double futureValue = principal * Math.pow(1 + interestRate, timePeriod);
                System.out.printf("Member %d investment value after %d years: UGX %.2f%n", memberCount, timePeriod, futureValue);
                memberCount++;
            }
        }
    }
}