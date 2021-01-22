package nl.bioinf.pedigreetracker.database;

import nl.bioinf.pedigreetracker.models.PedigreeConstructor;
import nl.bioinf.pedigreetracker.models.Role;
import nl.bioinf.pedigreetracker.models.User;

import java.util.List;

public interface DatabaseInterface {
    void connect() throws DatabaseException;

    void disconnect() throws DatabaseException;

    User getUser(String userName, String password) throws DatabaseException;

    void insertUser(String userName, String email, String password, Role role) throws DatabaseException;

    boolean checkUser(String userName, String email) throws DatabaseException;

    void insertPedigree(String title, String created_date, String notes, String jsonData, int user_id) throws DatabaseException;

    void updatePedigree(int pedigreeID, String title, String last_modified, String notes, String jsonData) throws DatabaseException;

    PedigreeConstructor getPedigree(int pedigreeID, int userID) throws DatabaseException;

    List<PedigreeConstructor> getAllPedigrees(int userID) throws DatabaseException;

    void deletePedigree(int pedigreeID) throws DatabaseException;
}
