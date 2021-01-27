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

    private MySQLImplementer(String url, String dbUser, String dbPassword) {
        this.url = url;
        this.dbUser = dbUser;
        this.dbPassword = dbPassword;
    }

    public static MySQLImplementer getInstance(String url, String dbUser, String dbPassword) {
        if (uniqueInstance == null) {
            uniqueInstance = new MySQLImplementer(url, dbUser, dbPassword);
        }
        return uniqueInstance;
    }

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

    private void prepareStatements() throws SQLException {
        String fetchQuery = "SELECT * FROM Users WHERE user_name = ? AND user_password = ?";
        PreparedStatement statement = connection.prepareStatement(fetchQuery);
        this.preparedStatements.put(GET_USER, statement);

        String checkUserQuery = "SELECT user_name, user_email FROM Users WHERE user_name = ? AND user_email = ?";
        statement = connection.prepareStatement(checkUserQuery);
        this.preparedStatements.put(CHECK_USER, statement);

        String insertQuery = "INSERT INTO Users (user_name, user_password, user_email, user_role) " +
                " VALUES (?, ?, ?, ?)";
        statement = connection.prepareStatement(insertQuery);
        this.preparedStatements.put(INSERT_USER, statement);

        String insertPedigree = "INSERT INTO Pedigrees (title, created_date, notes, pedigree_data, user_id)" +
                "VALUES (?, ?, ?, ?, ?)";
        statement = connection.prepareStatement(insertPedigree);
        this.preparedStatements.put(INSERT_PEDIGREE, statement);

        String fetchQueryPedigree = "SELECT * FROM Pedigrees WHERE pedigree_id = ? AND user_id = ?";
        statement = connection.prepareStatement(fetchQueryPedigree);
        this.preparedStatements.put(GET_PEDIGREE, statement);

        String fetchQueryAllPedigrees = "SELECT * FROM Pedigrees WHERE user_id = ?";
        statement = connection.prepareStatement(fetchQueryAllPedigrees);
        this.preparedStatements.put(GET_ALL_PEDIGREES, statement);

        String updatePedigree = "UPDATE Pedigrees SET title = ?, last_modified = ?, notes = ?, pedigree_data = ? " +
                "WHERE pedigree_id = ? and user_id = ?";
        statement = connection.prepareStatement(updatePedigree);
        this.preparedStatements.put(UPDATE_PEDIGREE, statement);

        String deletePedigree = "DELETE FROM Pedigrees WHERE pedigree_id = ?";
        statement = connection.prepareStatement(deletePedigree);
        this.preparedStatements.put(DELETE_PEDIGREE, statement);
    }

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
