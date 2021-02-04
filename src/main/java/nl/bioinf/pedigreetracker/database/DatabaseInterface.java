/*
 * Copyright (c) 2021 Martijn van der Werff and Dennis Scheper.
 * Licensed under GPLv3. See LICENSE.
 */

package nl.bioinf.pedigreetracker.database;

import nl.bioinf.pedigreetracker.models.Pedigree;
import nl.bioinf.pedigreetracker.models.Role;
import nl.bioinf.pedigreetracker.models.User;

import java.util.List;

/**
 * An interface that covers every database-interaction possible
 */

public interface DatabaseInterface {
    void connect() throws DatabaseException;

    void disconnect() throws DatabaseException;

    User getUser(String userName, String password) throws DatabaseException;

    void insertUser(String userName, String email, String password, Role role) throws DatabaseException;

    boolean checkUser(String userName, String email) throws DatabaseException;

    void insertPedigree(String title, String created_date, String notes, String jsonData, int user_id) throws DatabaseException;

    void updatePedigree(int pedigreeID, String title, String last_modified, String notes, String jsonData, int user_id)
            throws DatabaseException;

    Pedigree getPedigree(int pedigreeID, int userID) throws DatabaseException;

    List<Pedigree> getAllPedigrees(int userID) throws DatabaseException;

    void deletePedigree(int pedigreeID) throws DatabaseException;
}
