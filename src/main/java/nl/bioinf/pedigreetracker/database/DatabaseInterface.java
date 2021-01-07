package nl.bioinf.pedigreetracker.database;

import nl.bioinf.pedigreetracker.models.Role;
import nl.bioinf.pedigreetracker.models.User;

public interface DatabaseInterface {
    void connect() throws DatabaseException;

    void disconnect() throws DatabaseException;

    User getUser(String userName, String password) throws DatabaseException;

    void insertUser(String userName, String email, String password, Role role) throws DatabaseException;

    boolean checkUser(String userName, String email) throws DatabaseException;

    //void updateData() throws DatabaseException;

    void insertPedigree(String JSONData) throws DatabaseException;

    //void deleteData() throws DatabaseException;
}
