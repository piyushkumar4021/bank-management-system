public class UserInfo {
    private final String userId;
    private final String fname;
    private final String lname;

    public UserInfo(User user) {
        this(user.getUserId(), user.getFname(), user.getLname());
    }

    public UserInfo(String fname, String lname) {
        this(null, fname, lname);
    }

    private UserInfo(String userId, String fname, String lname) {
        this.userId = userId;
        this.fname = fname;
        this.lname = lname;
    }

    @Override
    public String toString() {
        String line1 = "User-ID: " + userId;
        String line2 = "Full name: " + fname + " " + lname;
        int len = Math.max(line1.length(), line2.length());
        String sep = "=".repeat(len);

        return sep + "\n" + line1 + "\n" + line2 + "\n" + sep + "\n";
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
