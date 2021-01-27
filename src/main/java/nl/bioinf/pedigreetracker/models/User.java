/*
 * Copyright (c) 2021 Martijn van der Werff and Dennis Scheper.
 * Licensed under GPLv3. See LICENSE.
 */

package nl.bioinf.pedigreetracker.models;

public class User {
    private int userID;
    private String userName;
    private String email;
    private String password;
    private Role role;

    public User() {
    }

    public User(int userID, String userName, String email, Role role) {
        this.userID = userID;
        this.userName = userName;
        this.email = email;
        this.role = role;
    }

    public User(int userID, String userName, String email, String password, Role role) {
        this.userID = userID;
        this.userName = userName;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public void setUserID(int userID) {
        this.userID = userID;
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

    public int getUserID() {
        return userID;
    }

    public Role getRole() {
        return role;
    }
}
