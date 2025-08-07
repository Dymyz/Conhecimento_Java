package objects.auth;

public class User {
    private String username;
    private String password;

    public User(String username, String password){
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public Boolean checkPassword(String password) {
        return password.equals(this.password);
    }
}
