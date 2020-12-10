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
            throw new IllegalArgumentException("Unknown database requested. \n Your input: ");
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
            String dbUrl = "jdbc:mysql//" + mySQLUser.getHost() + "/" + mySQLUser.getDatabaseName();
            String dbUser = mySQLUser.getUserName();
            String password = mySQLUser.getDatabasePassword();
            databaseInstance = MySQLImplementer.getInstance(dbUrl, dbUser, password);
            databaseInstance.connect();
            System.out.println("HERE - 3");
        } catch (IOException | NoSuchFieldException ex) {
            throw new DatabaseException(ex);
        }
    }
}
