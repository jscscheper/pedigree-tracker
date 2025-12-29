/*
 * Simple implementation of DbUser for MySQL credentials
 */
package nl.bioinf.noback.db_utils;

public class DbUser {
    private final String host;
    private final String databaseName;
    private final String userName;
    private final String databasePassword;

    public DbUser(String host, String databaseName, String userName, String databasePassword) {
        this.host = host;
        this.databaseName = databaseName;
        this.userName = userName;
        this.databasePassword = databasePassword;
    }

    public String getHost() {
        return host;
    }

    public String getDatabaseName() {
        return databaseName;
    }

    public String getUserName() {
        return userName;
    }

    public String getDatabasePassword() {
        return databasePassword;
    }
}
