/*
 * Copyright (c) 2021 Martijn van der Werff and Dennis Scheper.
 * Licensed under GPLv3. See LICENSE.
 */

package nl.bioinf.pedigreetracker.database;

import nl.bioinf.pedigreetracker.models.Pedigree;
import nl.bioinf.pedigreetracker.models.Role;
import nl.bioinf.pedigreetracker.models.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A class that handles every database-interaction possible, based on
 * the DatabaseInterface, which defines every interaction.
 */

public final class MySQLImplementer implements DatabaseInterface {
    private static final String GET_USER = "get_user";
    private static final String INSERT_USER = "insert_user";
    private static final String CHECK_USER = "check_user";
    private static final String INSERT_PEDIGREE = "insert_pedigree";
    private static final String GET_PEDIGREE = "get_pedigree";
    private static final String GET_ALL_PEDIGREES = "get_all_pedigrees";
    private static final String UPDATE_PEDIGREE = "update_pedigree";
    private static final String DELETE_PEDIGREE = "delete_pedigree";
    private final String url;
    private final String dbUser;
    private final String dbPassword;
    private Connection connection;
    private Map<String, PreparedStatement> preparedStatements = new HashMap<>();
    private static MySQLImplementer uniqueInstance;

    /**
     * A simple constructor
     * @param url
     * @param dbUser
     * @param dbPassword
     */

    private MySQLImplementer(String url, String dbUser, String dbPassword) {
        this.url = url;
        this.dbUser = dbUser;
        this.dbPassword = dbPassword;
    }

    /**
     * A method that checks whether an instance that wants to connect to the database is unique.
     * @param url
     * @param dbUser
     * @param dbPassword
     * @return uniqueInstance
     */

    public static MySQLImplementer getInstance(String url, String dbUser, String dbPassword) {
        if (uniqueInstance == null) {
            uniqueInstance = new MySQLImplementer(url, dbUser, dbPassword);
        }
        return uniqueInstance;
    }

    /**
     * A method that tries to make connection to the database.
     * @throws DatabaseException whenever a connection is not made properly.
     */

    @Override
    public void connect() throws DatabaseException {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            connection = DriverManager.getConnection(url, dbUser, dbPassword);
            prepareStatements();
        } catch (Exception ex) {
            ex.printStackTrace();
            throw new DatabaseException("We tried to connect you to the database, but something went wrong.",
                    ex.getCause());
        }
    }

    /**
     * A method that defines every database command for inserting, getting and deleting data
     * in the database.
     * @throws SQLException whenever a command fails to deliver
     */

    private void prepareStatements() throws SQLException {
        // Statement that check if a username and password combination is valid (login)
        String fetchQuery = "SELECT * FROM Users WHERE user_name = ? AND user_password = ?";
        PreparedStatement statement = connection.prepareStatement(fetchQuery);
        this.preparedStatements.put(GET_USER, statement);

        // Statement that checks if user is in database (register)
        String checkUserQuery = "SELECT user_name, user_email FROM Users WHERE user_name = ? AND user_email = ?";
        statement = connection.prepareStatement(checkUserQuery);
        this.preparedStatements.put(CHECK_USER, statement);

        // Statement that inserts a newly registered user
        String insertQuery = "INSERT INTO Users (user_name, user_password, user_email, user_role) " +
                " VALUES (?, ?, ?, ?)";
        statement = connection.prepareStatement(insertQuery);
        this.preparedStatements.put(INSERT_USER, statement);

        // Statement that inserts a newly constructed pedigree
        String insertPedigree = "INSERT INTO Pedigrees (title, created_date, notes, pedigree_data, user_id)" +
                "VALUES (?, ?, ?, ?, ?)";
        statement = connection.prepareStatement(insertPedigree);
        this.preparedStatements.put(INSERT_PEDIGREE, statement);

        // Statement that fetches a pedigree that a user wants to modify
        String fetchQueryPedigree = "SELECT * FROM Pedigrees WHERE pedigree_id = ? AND user_id = ?";
        statement = connection.prepareStatement(fetchQueryPedigree);
        this.preparedStatements.put(GET_PEDIGREE, statement);

        // Statement that fetches every pedigree a specific user has made and stored
        String fetchQueryAllPedigrees = "SELECT * FROM Pedigrees WHERE user_id = ?";
        statement = connection.prepareStatement(fetchQueryAllPedigrees);
        this.preparedStatements.put(GET_ALL_PEDIGREES, statement);

        // Statement that updates a modified pedigree
        String updatePedigree = "UPDATE Pedigrees SET title = ?, last_modified = ?, notes = ?, pedigree_data = ? " +
                "WHERE pedigree_id = ? and user_id = ?";
        statement = connection.prepareStatement(updatePedigree);
        this.preparedStatements.put(UPDATE_PEDIGREE, statement);

        // Statement that deletes a pedigree entry
        String deletePedigree = "DELETE FROM Pedigrees WHERE pedigree_id = ?";
        statement = connection.prepareStatement(deletePedigree);
        this.preparedStatements.put(DELETE_PEDIGREE, statement);
    }

    /**
     * Method that gets a user's information from the database for login purposes
     * @param userName
     * @param password
     * @return user
     * @throws DatabaseException whenever a username and password combination is wrong
     */

    @Override
    public User getUser(String userName, String password) throws DatabaseException {
        try {
            PreparedStatement statement = this.preparedStatements.get(GET_USER);
            statement.setString(1, userName);
            statement.setString(2, password);
            ResultSet result = statement.executeQuery();
            while (result.next()) {
                String userMail = result.getString("user_email");
                int userId = result.getInt("user_id");
                String userRoleStr = result.getString("user_role");
                Role role = Role.valueOf(userRoleStr);
                User user = new User(userId, userName, userMail, password, role);
                return user;
            }
            result.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
            throw new DatabaseException("Something went wrong with loading an already existing user: " + userName,
                    ex.getCause());
        }
        return null;
    }

    /**
     * Checks if user that tries to make an account is unique for registering purposes
     * @param userName
     * @param email
     * @return user
     * @throws DatabaseException whenever an email or username is already taken
     */

    @Override
    public boolean checkUser(String userName, String email) throws DatabaseException {
        try {
            PreparedStatement statement = this.preparedStatements.get(CHECK_USER);
            statement.setString(1, userName);
            statement.setString(2, email);
            ResultSet result = statement.executeQuery();
            return !result.next();
        } catch (SQLException ex) {
            ex.printStackTrace();
            throw new DatabaseException("Something went wrong when trying to look if " + userName + " and " + email +
                    " are unique.", ex.getCause());
        }
    }

    /**
     * Method that registers new users to the database
     * @param userName
     * @param password
     * @param email
     * @param role - ADMIN or USER
     * @throws DatabaseException if an insert is going wrong
     */

    @Override
    public void insertUser(String userName, String password, String email, Role role) throws DatabaseException {
        try {
            PreparedStatement statement = this.preparedStatements.get(INSERT_USER);
            statement.setString(1, userName);
            statement.setString(2, password);
            statement.setString(3, email);
            statement.setString(4, role.toString());
            statement.executeUpdate();
            statement.close();
        } catch (Exception ex) {
            ex.printStackTrace();
            throw new DatabaseException("Something went wrong with creating a new user: ", ex.getCause());
        }
    }

    /**
     * A method that saves pedigree data to the database and links it to the user's account
     * @param title
     * @param created_date
     * @param notes
     * @param jsonData - pedigree data in JSON format
     * @param user_id
     * @throws DatabaseException whenever a insert went wrong
     */

    @Override
    public void insertPedigree(String title, String created_date, String notes, String jsonData, int user_id) throws DatabaseException {
        try {
            PreparedStatement statement = this.preparedStatements.get(INSERT_PEDIGREE);
            statement.setString(1, title);
            statement.setString(2, created_date);
            statement.setString(3, notes);
            statement.setString(4, jsonData);
            statement.setInt(5, user_id);
            statement.executeUpdate();
        } catch (Exception ex) {
            throw new DatabaseException("Something is wrong with the pedigree: ", ex.getCause());
        }
    }

    /**
     * A method that gets a specific user-linked pedigree from the database,
     * ready for loading in and can be modified thereafter
     * @param pedigreeID
     * @param user_id
     * @return pedigree data
     * @throws DatabaseException whenever a search for a specific pedigree went wrong
     */

    @Override
    public Pedigree getPedigree(int pedigreeID, int user_id) throws DatabaseException {
        try {
            PreparedStatement statement = this.preparedStatements.get(GET_PEDIGREE);
            statement.setInt(1, pedigreeID);
            statement.setInt(2, user_id);
            ResultSet result = statement.executeQuery();
            if (result.next()) {
                String title = result.getString("title");
                String createdData = result.getString("created_date");
                String lastModified = result.getString("last_modified");
                String notes = result.getString("notes");
                String jsonData = result.getString("pedigree_data");
                Pedigree ped =
                        new Pedigree(pedigreeID, title, createdData, lastModified, notes, jsonData);
                return ped;
            }
            result.close();
        } catch (Exception ex) {
            ex.printStackTrace();
            throw new DatabaseException("Getting pedigree failed ", ex.getCause());
        }
        return null;
    }

    /**
     * A method that fetches all pedigrees a user has build and saved
     * @param userID
     * @return all user-linked pedigrees
     * @throws DatabaseException  whenever a search for all user-linked pedigrees went wrong
     */

    @Override
    public List<Pedigree> getAllPedigrees(int userID) throws DatabaseException {
        List<Pedigree> allPedigrees = new ArrayList<>();
        try {
            PreparedStatement statement = this.preparedStatements.get(GET_ALL_PEDIGREES);
            statement.setInt(1, userID);
            ResultSet result = statement.executeQuery();
            while (result.next()) {
                int pedigreeID = result.getInt("pedigree_id");
                String title = result.getString("title");
                String createdData = result.getString("created_date");
                String lastModified = result.getString("last_modified");
                String notes = result.getString("notes");
                String jsonData = result.getString("pedigree_data");
                allPedigrees.add(new Pedigree(pedigreeID, title, createdData, lastModified, notes, jsonData));
            }
            result.close();
            return allPedigrees;
        } catch (Exception ex) {
            ex.printStackTrace();
            throw new DatabaseException("Something went wrong getting all pedigrees",
                    ex.getCause());
        }
    }

    /**
     * A method that updates an existing pedigree
     * @param pedigreeID
     * @param title
     * @param last_modified
     * @param notes
     * @param jsonData
     * @param user_id
     * @throws DatabaseException whenever updating a pedigree went wrong
     */

    @Override
    public void updatePedigree(int pedigreeID, String title, String last_modified,
                               String notes, String jsonData, int user_id) throws DatabaseException {
        try {
            PreparedStatement statement = this.preparedStatements.get(UPDATE_PEDIGREE);
            statement.setString(1, title);
            statement.setString(2, last_modified);
            statement.setString(3, notes);
            statement.setString(4, jsonData);
            statement.setInt(5, pedigreeID);
            statement.setInt(6, user_id);
            statement.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
            throw new DatabaseException("Update of pedigree failed", ex.getCause());
        }
    }

    /**
     * A method that deletes a pedigree entry from the database
     * @param pedigreeID
     * @throws DatabaseException whenever a deletion went wrong
     */

    @Override
    public void deletePedigree(int pedigreeID) throws DatabaseException {
        try {
            PreparedStatement statement = this.preparedStatements.get(DELETE_PEDIGREE);
            statement.setInt(1, pedigreeID);
            statement.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
            throw new DatabaseException("Deletion of pedigree failed", ex.getCause());
        }
    }

    /**
     * A method that disconnects the webapp from the database
     * @throws DatabaseException whenever the disconnection went wrong
     */

    @Override
    public void disconnect() throws DatabaseException {
        try {
            for(String key : this.preparedStatements.keySet()) {
                this.preparedStatements.get(key).close();
            }
        } catch (Exception ex) {
            ex.printStackTrace();

        }
        finally {
            try {
                connection.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }
}
