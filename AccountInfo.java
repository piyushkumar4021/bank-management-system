public class AccountInfo {
    private final String accNumber;
    private final String userId;
    private final int balance;

    public AccountInfo(Account acc) {
        this(acc.getAccNumber(), acc.getUser().getUserId(), acc.getBalance());
    }

    public AccountInfo(String userId, int deposit) {
        this(null, userId, deposit);
    }

    private AccountInfo(String accNumber, String userId, int balance) {
        this.accNumber = accNumber;
        this.userId = userId;
        this.balance = balance;
    }

    public String getAccNumber() {
        return accNumber;
    }

    public String getUserId() {
        return userId;
    }

    public int getBalance() {
        return balance;
    }

}
