public class BMS {
    private final Bank bank;
    private final ConsolePrinter printer;
    private final ConsoleReader reader;

    public BMS(Bank bank, ConsolePrinter printer, ConsoleReader reader) {
        this.bank = bank;
        this.printer = printer;
        this.reader = reader;
    }

    public void start() {
        printer.printWelcomeMessage();

        int choice;
        do {
            printer.printMainMenu();
            choice = reader.readInt();

            switch (choice) {
                case 1 -> handleUserManagement();
                case 2 -> handleAccManagement();
                default -> printer.printLine("Invalid choice");
            }
        } while (choice != 0);
    }

    private void handleUserManagement() {
        int choice;
        do {
            printer.printUserManagementMenu();
            choice = reader.readInt();

            switch (choice) {
                case 1 -> handleCreateNewUser();
                case 2 -> handleViewUserInfo();
                default -> printer.printLine("Invalid choice");
            }
        } while (choice != 3);
    }

    private void handleAccManagement() {
        int choice;
        do {
            printer.printAccountManagementMenu();
            choice = reader.readInt();

            switch (choice) {
                case 1 -> handleCreateNewSavingsAcc();
                case 2 -> handleWithdraw();
                case 3 -> handleDeposit();
                case 4 -> handleTransfer();
                case 5 -> handleGetUserByAccNumber();
                default -> printer.printLine("Invalid choice");
            }
        } while (choice != 3);
    }

    private void handleCreateNewUser() {
        String fname = reader.readLine("First name: ").toUpperCase();
        String lname = reader.readLine("Last name: ").toUpperCase();

        UserInfo userInfo = bank.registerUser(new UserInfo(fname, lname));

        System.out.println(userInfo);
    }

    private void handleViewUserInfo() {
        String userId = reader.readLine("Enter user-id: ").toUpperCase();
        UserInfo userInfo = bank.getUserInfoById(userId);

        System.out.println(userInfo != null ? userInfo : "User not found");
    }

    private void handleCreateNewSavingsAcc() {
        String userId = reader.readLine("Enter user-id: ").toUpperCase();
        int deposit = reader.readInt("Deposit Amount: ");

        try {
            bank.registerSavingsAcc(new AccountInfo(userId, deposit));
        } catch (Exception ex) {
            System.out.println(ex);
        }
    }

    private void handleWithdraw() {
        String accNumber = reader.readLine("Account Number: ").toUpperCase();
        int amount = reader.readInt("Withdrawal Amount: ");

        try {
            bank.withdraw(accNumber, amount);
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    private void handleDeposit() {
        String accNumber = reader.readLine("Account Number: ").toUpperCase();
        int amount = reader.readInt("Deposit Amount: ");

        try {
            bank.deposit(accNumber, amount);
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    private void handleTransfer() {
        String senderAccNumber = reader.readLine("Sender Account Number: ").toUpperCase();
        String receiverAccNumber = reader.readLine("Receiver Account Number: ").toUpperCase();
        int amount = reader.readInt("Withdrawal Amount: ");

        try {
            bank.transfer(senderAccNumber, receiverAccNumber, amount);
        } catch (Exception e) {
            System.out.println(e);
        }

    }

    private void handleGetUserByAccNumber() {
        String accNumber = reader.readLine("Account Number: ");

        UserInfo user = bank.getUserInfoByAccNumber(accNumber);
        System.out.println(user);

    }
}
