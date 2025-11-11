import java.util.*;

class Transaction {
    String type;
    double amount;
    String details;
    Date date;

    Transaction(String type, double amount, String details) {
        this.type = type;
        this.amount = amount;
        this.details = details;
        this.date = new Date();
    }

    @Override
    public String toString() {
        return date + " | " + type + " | Amount: " + amount + " | " + details;
    }
}

class Account {
    private String name;
    private String accountNumber;
    private double balance;
    private ArrayList<Transaction> history;

    public Account(String name, String accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.history = new ArrayList<>();
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        history.add(new Transaction("Deposit", amount, "Money deposited"));
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        history.add(new Transaction("Withdraw", amount, "Money withdrawn"));
        return true;
    }

    public boolean transfer(Account toAccount, double amount) {
        if (amount > balance)
            return false;

        balance -= amount;
        toAccount.balance += amount;

        history.add(new Transaction("Transfer Sent", amount, "To: " + toAccount.getAccountNumber()));
        toAccount.history.add(new Transaction("Transfer Received", amount, "From: " + this.getAccountNumber()));
        return true;
    }

    public void showHistory() {
        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }
        for (Transaction t : history) {
            System.out.println(t);
        }
    }
}

public class BankApplication {
    private static HashMap<String, Account> accounts = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Pre-loaded Accounts (optional)
        accounts.put("1001", new Account("Akash", "1001", 5000));
        accounts.put("1002", new Account("Rahul", "1002", 3000));

        while (true) {
            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Login to Account");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    createAccount();
                    break;

                case 2:
                    login();
                    break;

                case 3:
                    System.out.println("Thank you for using the Banking System!");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // Create New Account
    private static void createAccount() {
        sc.nextLine(); // clear input buffer
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        String accountNumber = "AC" + (accounts.size() + 1);

        accounts.put(accountNumber, new Account(name, accountNumber, balance));

        System.out.println("✅ Account Created Successfully!");
        System.out.println("Your Account Number: " + accountNumber);
    }

    // Login to Account
    private static void login() {
        System.out.print("Enter Account Number: ");
        String accNo = sc.next();

        Account account = accounts.get(accNo);

        if (account == null) {
            System.out.println("❌ Account not found!");
            return;
        }

        System.out.println("✅ Login Successful. Welcome " + account.getName() + "!");
        accountMenu(account);
    }

    // Account Menu
    private static void accountMenu(Account account) {
        while (true) {
            System.out.println("\n===== ACCOUNT MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer Money");
            System.out.println("5. Transaction History");
            System.out.println("6. Logout");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Your Balance: ₹" + account.getBalance());
                    break;

                case 2:
                    System.out.print("Enter amount: ");
                    account.deposit(sc.nextDouble());
                    System.out.println("✅ Deposit successful");
                    break;

                case 3:
                    System.out.print("Enter amount: ");
                    if (account.withdraw(sc.nextDouble()))
                        System.out.println("✅ Withdrawal successful");
                    else
                        System.out.println("❌ Insufficient Balance!");
                    break;

                case 4:
                    System.out.print("Enter Receiver Account Number: ");
                    String toAccNo = sc.next();
                    Account toAcc = accounts.get(toAccNo);

                    if (toAcc == null) {
                        System.out.println("❌ Receiver account not found!");
                        break;
                    }

                    System.out.print("Enter Amount: ");
                    double amt = sc.nextDouble();

                    if (account.transfer(toAcc, amt))
                        System.out.println("✅ Transfer successful");
                    else
                        System.out.println("❌ Transfer failed! Not enough funds.");
                    break;

                case 5:
                    System.out.println("\n---- TRANSACTION HISTORY ----");
                    account.showHistory();
                    break;

                case 6:
                    System.out.println("✅ Logged Out.");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
