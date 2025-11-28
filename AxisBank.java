import java.util.*;

public class AxisBank implements Bank {
    private final HashMap<String, User> usersMap = new HashMap<>();

    private final HashMap<String, Account> accountsMap = new HashMap<>();

    @Override
    public UserInfo registerUser(UserInfo userInfo) {
        User user = new User(getUniqueUserId(), userInfo);

        usersMap.put(user.getUserId(), user);

        return new UserInfo(user);
    }

    @Override
    public UserInfo getUserInfoById(String userId) {
        User user = usersMap.get(userId);

        if (user == null)
            return null;

        return new UserInfo(user);
    }

    @Override
    public UserInfo getUserInfoByAccNumber(String accNumber) {
        Account acc = accountsMap.get(accNumber);

        if (acc == null)
            return null;

        return new UserInfo(acc.getUser());
    }

    @Override
    public AccountInfo registerSavingsAcc(AccountInfo acc) {
        User user = usersMap.get(acc.getUserId());

        if (user == null)
            return null;

        Account newAcc = new SavingsAccount(getUniqueAccNumber(), user);
        user.addAccount(newAcc);

        accountsMap.put(newAcc.getAccNumber(), newAcc);
        newAcc.credit(acc.getBalance());

        return new AccountInfo(newAcc);
    }

    @Override
    public void withdraw(String accNumber, int amount) throws Exception {
        if (amount <= 0)
            throw new Exception("Invalid withdrawal amount");

        Account acc = accountsMap.get(accNumber);

        if (acc == null)
            throw new Exception("Account not found");

        if (acc.getBalance() < amount)
            throw new Exception("Insufficient funds");

        acc.debit(amount);
    }

    @Override
    public void deposit(String accNumber, int amount) throws Exception {
        if (amount <= 0)
            throw new Exception("Invalid withdrawal amount");

        Account acc = accountsMap.get(accNumber);

        if (acc == null)
            throw new Exception("Account not found");

        if (acc.getBalance() < amount)
            throw new Exception("Insufficient funds");

        acc.credit(amount);
    }

    @Override
    public void transfer(String fromAccNumber, String toAccNumber, int amount) throws Exception {
        if (amount <= 0)
            throw new Exception("Invalid withdrawal amount");

        Account fromAcc = accountsMap.get(fromAccNumber);
        Account toAcc = accountsMap.get(toAccNumber);

        if (fromAcc == null)
            throw new Exception("Sender account not found");

        if (toAcc == null)
            throw new Exception("Reciever account not found");

        if (fromAcc.getBalance() < amount)
            throw new Exception("Insufficient funds");

        fromAcc.debit(amount);
        toAcc.credit(amount);
    }

    private String getUniqueAccNumber() {
        return "ACC-" + (accountsMap.size() + 1);
    }

    private String getUniqueUserId() {
        return "ID-" + (usersMap.size() + 1);
    }
}
