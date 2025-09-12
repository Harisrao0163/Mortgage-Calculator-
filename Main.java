import java.util.Locale;
import java.util.Scanner;


import java.text.NumberFormat;

public class Main {
    private static final int MONTHS_IN_A_YEAR = 12;
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the Principal Amount:");
        double principal = scanner.nextDouble();

        System.out.println("Enter the Annual Interest Rate (as decimal, e.g., 0.04 for 4%):");
        float annualInterestRate = scanner.nextFloat();

        System.out.println("Enter the Term in years:");
        int termInYears = scanner.nextInt();

         scanner.close();

        // Convert annual rate to monthly decimal
        float monthlyInterestRate = annualInterestRate / MONTHS_IN_A_YEAR;
        int numberOfPayments = termInYears * MONTHS_IN_A_YEAR;

        // Correct mortgage formula: P * [r(1+r)^n] / [(1+r)^n - 1]
        double monthlyPayment = principal *
            (monthlyInterestRate * Math.pow(1 + monthlyInterestRate, numberOfPayments)) /
            (Math.pow(1 + monthlyInterestRate, numberOfPayments) - 1);

        System.out.println("Monthly Payment:" + NumberFormat.getCurrencyInstance(Locale.US).format(monthlyPayment));

        System.out.println("Total payback Amount:" + NumberFormat.getCurrencyInstance(Locale.US).format(monthlyPayment * numberOfPayments));
        
       
    }
}