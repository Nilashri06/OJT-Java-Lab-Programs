import java.util.Scanner;

// Custom Exception
class InsufficientBalanceError extends Exception {
    InsufficientBalanceError(String message) {
        super(message);
    }
}

public class BankManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance = 10000;
        int choice;

        do {
            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Check Account Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.println("Account Balance: Rs. " + balance);
                        break;

                    case 2:
                        System.out.print("Enter deposit amount: ");
                        double deposit = sc.nextDouble();

                        if (deposit <= 0) {
                            throw new IllegalArgumentException(
                                "Deposit amount must be greater than zero.");
                        }

                        balance += deposit;

                        System.out.println("Money deposited successfully!");
                        System.out.println("Updated Balance: Rs. " + balance);
                        break;

                    case 3:
                        System.out.print("Enter withdrawal amount: ");
                        double withdraw = sc.nextDouble();

                        if (withdraw <= 0) {
                            throw new IllegalArgumentException(
                                "Withdrawal amount must be greater than zero.");
                        }

                        if (withdraw > balance) {
                            throw new InsufficientBalanceError(
                                "Insufficient account balance!");
                        }

                        balance -= withdraw;

                        System.out.println("Money withdrawn successfully!");
                        System.out.println("Remaining Balance: Rs. " + balance);
                        break;

                    case 4:
                        System.out.println("Thank you for using our bank!");
                        break;

                    default:
                        System.out.println("Invalid choice! Please try again.");
                }

            } catch (InsufficientBalanceError e) {
                System.out.println("Bank Error: " + e.getMessage());

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());

            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid input! Please enter numbers only.");

            } finally {
                System.out.println("Transaction process completed.");
            }

            // Clear invalid input from Scanner
            if (sc.hasNextLine()) {
                sc.nextLine();
            }

            choice = 0;

        } while (choice != 4);

        sc.close();
    }
}
