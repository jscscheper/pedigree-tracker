/*
 * Copyright (c) 2021 Martijn van der Werff and Dennis Scheper.
 * Licensed under GPLv3. See LICENSE.
 */

package nl.bioinf.pedigreetracker.database;

import nl.bioinf.noback.db_utils.DbCredentials;
import nl.bioinf.noback.db_utils.DbUser;

import java.io.IOException;

public class DatabaseInitializer {
    private static DatabaseInterface databaseInstance;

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

    public static DatabaseInterface getDataSource() {
        if (databaseInstance == null) {
            throw new IllegalStateException("Database is not initialized!");
        }
        return databaseInstance;
    }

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