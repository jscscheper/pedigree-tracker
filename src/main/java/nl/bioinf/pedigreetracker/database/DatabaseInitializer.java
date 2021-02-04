/*
 * Copyright (c) 2021 Martijn van der Werff and Dennis Scheper.
 * Licensed under GPLv3. See LICENSE.
 */

package nl.bioinf.pedigreetracker.database;

import nl.bioinf.noback.db_utils.DbCredentials;
import nl.bioinf.noback.db_utils.DbUser;

/**
 * A class that handles the initiation of the database(s)
 */

import java.io.IOException;

public class DatabaseInitializer {
    private static DatabaseInterface databaseInstance;

    /**
     * A class that initializes the database based on the type defined in the web.xml
     * (in this case, only the mysql database can be used)
     * @param type of database
     * @throws DatabaseException
     */

    public static void initializeDataSource(String type) throws DatabaseException {
        if (databaseInstance != null) {
            throw new IllegalStateException("Database instance can only be initialized once!");
        }
        if (type.equals("mysql")) {
            createMySQLInstance();
        } else {
            throw new IllegalArgumentException("Unknown database requested.");
        }
    }

    /**
     * A class that checks whether a database is already initialized or not.
     * If not, throw an exception
     * @return databaseInstance
     */

    public static DatabaseInterface getDataSource() {
        if (databaseInstance == null) {
            throw new IllegalStateException("Database is not initialized!");
        }
        return databaseInstance;
    }

    /**
     * A class that tries to make a connection with the database
     * @throws DatabaseException when a field is not filled in or
     * filled in improperly.
     */

    private static void createMySQLInstance() throws DatabaseException {
        try {
            DbUser mySQLUser = DbCredentials.getMySQLuser();
            String dbUrl = "jdbc:mysql://" + mySQLUser.getHost() + ":3306/" + mySQLUser.getDatabaseName()
                    + "?useLegacyDatetimeCode=false&serverTimezone=UTC";
            String dbUser = mySQLUser.getUserName();
            String password = mySQLUser.getDatabasePassword();
            databaseInstance = MySQLImplementer.getInstance(dbUrl, dbUser, password);
            databaseInstance.connect();
        } catch (IOException | NoSuchFieldException ex) {
            throw new DatabaseException(ex);
        }
    }
}