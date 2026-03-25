import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.InputMismatchException;
import java.util.Scanner;

public class EnhancedCalculator {
    private static final Scanner scanner = new Scanner(System.in);
    private static final DecimalFormat df = new DecimalFormat("#.########");
    
    public static void main(String[] args) {
        System.out.println("=== Enhanced Calculator ===");
        System.out.println("Supports: Basic Math, Scientific Functions, Temperature & Currency Conversion");
        
        boolean continueCalc = true;
        while (continueCalc) {
            try {
                displayMenu();
                int choice = getValidInt("Enter your choice: ");
                
                switch (choice) {
                    case 1 -> basicArithmetic();
                    case 2 -> scientificFunctions();
                    case 3 -> temperatureConversion();
                    case 4 -> currencyConversion();
                    case 5 -> {
                        System.out.println("Thank you for using Enhanced Calculator!");
                                   continueCalc=false; 
                    }         
                    default -> System.out.println("Invalid choice! Please try again.");
                }
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
            System.out.println("\n" + "=".repeat(40) + "\n");
        }
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("1. Basic Arithmetic (+, -, *, /)");
        System.out.println("2. Scientific Functions (sqrt, pow, log)");
        System.out.println("3. Temperature Conversion");
        System.out.println("4. Currency Conversion (USD base)");
        System.out.println("5. Exit");
    }
    
    private static void basicArithmetic() {
        System.out.print("Enter first number: ");
        BigDecimal num1 = getValidBigDecimal();
        
        System.out.print("Enter operator (+, -, *, /): ");
        String operator = scanner.next().trim();
        
        System.out.print("Enter second number: ");
        BigDecimal num2 = getValidBigDecimal();
        
        BigDecimal result = switch (operator) {
            case "+" -> num1.add(num2);
            case "-" -> num1.subtract(num2);
            case "*" -> num1.multiply(num2);
            case "/" -> {
                if (num2.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Division by zero is not allowed!");
                }
                yield num1.divide(num2, 10, RoundingMode.HALF_UP);
            }
            default -> throw new IllegalArgumentException("Invalid operator: " + operator);
        };
        
        System.out.println("Result: " + df.format(num1) + " " + operator + " " + df.format(num2) + 
                          " = " + df.format(result));
    }
    
    private static void scientificFunctions() {
        System.out.println("1. Square Root");
        System.out.println("2. Power (x^y)");
        System.out.println("3. Natural Log");
        int choice = getValidInt("Enter choice: ");
        
        BigDecimal num = getValidBigDecimal("Enter number: ");
        
        BigDecimal result = switch (choice) {
            case 1 -> BigDecimal.valueOf(Math.sqrt(num.doubleValue()));
            case 2 -> {
                BigDecimal exponent = getValidBigDecimal("Enter exponent: ");
                yield BigDecimal.valueOf(Math.pow(num.doubleValue(), exponent.doubleValue()));
            }
            case 3 -> BigDecimal.valueOf(Math.log(num.doubleValue()));
            default -> throw new IllegalArgumentException("Invalid scientific function choice");
        };
        
        System.out.println("Result: " + df.format(result));
    }
    
    private static void temperatureConversion() {
        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");
        int choice = getValidInt("Enter choice: ");
        
        BigDecimal temp = getValidBigDecimal("Enter temperature: ");
        String unit = switch (choice) {
            case 1 -> {
                BigDecimal result = temp.multiply(BigDecimal.valueOf(9.0/5)).add(BigDecimal.TEN);
                yield "°C = " + df.format(result) + "°F";
            }
            case 2 -> {
                BigDecimal result = temp.subtract(BigDecimal.TEN).multiply(BigDecimal.valueOf(5.0/9));
                yield "°F = " + df.format(result) + "°C";
            }
            default -> throw new IllegalArgumentException("Invalid temperature conversion");
        };
        System.out.println(unit);
    }
    
    private static void currencyConversion() {
        // Simplified rates (March 2026 estimates)
        final BigDecimal USD_TO_INR = BigDecimal.valueOf(83.50);
        final BigDecimal USD_TO_EUR = BigDecimal.valueOf(0.92);
        
        System.out.println("1. USD to INR");
        System.out.println("2. USD to EUR");
        System.out.println("3. INR to USD");
        int choice = getValidInt("Enter choice: ");
        
        BigDecimal amount = getValidBigDecimal("Enter amount in USD: ");
        String result = switch (choice) {
            case 1 -> df.format(amount.multiply(USD_TO_INR)) + " INR";
            case 2 -> df.format(amount.multiply(USD_TO_EUR)) + " EUR";
            case 3 -> df.format(amount.divide(USD_TO_INR, 6, RoundingMode.HALF_UP)) + " USD";
            default -> throw new IllegalArgumentException("Invalid currency conversion");
        };
        System.out.println("$" + df.format(amount) + " = " + result);
    }
    
    private static BigDecimal getValidBigDecimal() {
        return getValidBigDecimal("Enter number: ");
    }
    
    private static BigDecimal getValidBigDecimal(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.next().trim();
                return new BigDecimal(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format. Please enter a valid decimal number.");
            }
        }
    }
    
    private static int getValidInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                scanner.next(); // Clear invalid input
                System.out.println("Invalid integer. Please enter a whole number.");
            }
        }
    }
}
