public interface Bank {

    public UserInfo getUserInfoById(String userId);

    public UserInfo getUserInfoByAccNumber(String accNumber);

    public UserInfo registerUser(UserInfo user);

    public AccountInfo registerSavingsAcc(AccountInfo acc);

    public void withdraw(String accountNumber, int amount) throws Exception;

    public void deposit(String accountNumber, int amount) throws Exception;

    public void transfer(String fromAcc, String toAcc, int amount) throws Exception;
}
