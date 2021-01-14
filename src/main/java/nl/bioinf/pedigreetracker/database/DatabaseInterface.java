package nl.bioinf.pedigreetracker.database;

import nl.bioinf.pedigreetracker.models.PedigreeConstructor;
import nl.bioinf.pedigreetracker.models.Role;
import nl.bioinf.pedigreetracker.models.User;

public interface DatabaseInterface {
    void connect() throws DatabaseException;

    void disconnect() throws DatabaseException;

    User getUser(String userName, String password) throws DatabaseException;

    void insertUser(String userName, String email, String password, Role role) throws DatabaseException;

    boolean checkUser(String userName, String email) throws DatabaseException;

    void insertPedigree(String JSONData) throws DatabaseException;

    void updatePedigree() throws DatabaseException;

    PedigreeConstructor getPedigree(int pedigreeID) throws DatabaseException;

    void deletePedigree(int pedigreeID) throws DatabaseException;
}
