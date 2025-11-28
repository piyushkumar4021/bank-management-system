public class SavingsAccount implements Account {
    private final String accNumber;
    private final User user;
    private int balance;

    public SavingsAccount(String accNumber, User user) {
        this.accNumber = accNumber;
        this.user = user;
    }

    @Override
    public void debit(int amount) {
        balance -= amount;
    }

    @Override
    public void credit(int amount) {
        balance += amount;
    }

    @Override
    public int getBalance() {
        return balance;
    }

    @Override
    public String getAccNumber() {
        return accNumber;
    }

    @Override
    public User getUser() {
        return user;
    }

}
