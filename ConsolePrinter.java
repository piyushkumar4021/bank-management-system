public class ConsolePrinter {

    public void print(Object message) {
        System.out.print(message);
    }

    public void printLine(Object message) {
        System.out.println(message);
    }

    public void printWelcomeMessage() {
        System.out.println("-----------------------------------");
        System.out.println(" WELCOME TO BANK MANAGEMENT SYSTEM");
        System.out.println("-----------------------------------");
    }

    public void printMainMenu() {
        System.out.println("====== Main Menu ======");
        System.out.println("1. User Management");
        System.out.println("2. Account Management");
        System.out.println("0. Exit");
        System.out.print("Enter choice: ");
    }

    public void printUserManagementMenu() {
        System.out.println("===== User Management =====");
        System.out.println("1. Register New User");
        System.out.println("2. View User Details");
        System.out.println("3. Back to Main Menu");
        System.out.print("Enter choice: ");
    }

    public void printAccountManagementMenu() {
        System.out.println("===== Account Management =====");
        System.out.println("1. Register New Savings Account");
        System.out.println("2. Withdraw Funds");
        System.out.println("3. Deposit Funds");
        System.out.println("4. Transfer Funds");
        System.out.println("5. View Account's User Details");
        System.out.println("6. Back to Main Menu");
        System.out.print("Enter choice: ");
    }

}
