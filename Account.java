public interface Account {
    public int getBalance();

    public User getUser();

    public String getAccNumber();

    public void debit(int amount);

    public void credit(int amount);
}
