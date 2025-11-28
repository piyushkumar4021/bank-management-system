import java.util.LinkedList;
import java.util.List;

public class User {
    private final String userId;
    private final String fname;
    private final String lname;
    private final List<Account> accounts = new LinkedList<>();

    public User(String userId, UserInfo user) {
        this.userId = userId;
        this.fname = user.getFname();
        this.lname = user.getLname();
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public String getUserId() {
        return userId;
    }

    public String getFname() {
        return fname;
    }

    public String getLname() {
        return lname;
    }
}
