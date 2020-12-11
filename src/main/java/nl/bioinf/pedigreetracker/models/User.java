package nl.bioinf.pedigreetracker.models;

public class User {
    private String userName;
    private String email;
    private String password;
    private Role role;

    public User() {
    }

    public User(String userName, String email, Role role) {
        this.userName = userName;
        this.email = email;
        this.role = role;
    }

    public User(String userName, String email, String password, Role role) {
        this.userName = userName;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public void setPassword(String Password) {
        this.password = password;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public String getUserName() {
        return userName;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public Role getRole() {
        return role;
    }
}
