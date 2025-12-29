/*
 * Simple implementation of DbCredentials that reads from .my.cnf or uses environment variables
 */
package nl.bioinf.noback.db_utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class DbCredentials {

    /**
     * Get MySQL user credentials from .my.cnf file or environment variables.
     * First tries to read from ~/.my.cnf, then falls back to environment variables.
     * 
     * @return DbUser with MySQL credentials
     * @throws IOException          if the file cannot be read
     * @throws NoSuchFieldException if required fields are missing
     */
    public static DbUser getMySQLuser() throws IOException, NoSuchFieldException {
        // Try to read from .my.cnf file first
        File myCnf = new File(System.getProperty("user.home"), ".my.cnf");

        if (myCnf.exists()) {
            Properties props = parseMyCnf(myCnf);

            String host = props.getProperty("host", "localhost");
            String database = props.getProperty("database");
            String user = props.getProperty("user");
            String password = props.getProperty("password", "");

            if (database == null) {
                throw new NoSuchFieldException("database property not found in .my.cnf");
            }
            if (user == null) {
                throw new NoSuchFieldException("user property not found in .my.cnf");
            }

            return new DbUser(host, database, user, password);
        }

        // Fall back to environment variables
        String host = System.getenv("MYSQL_HOST");
        String database = System.getenv("MYSQL_DATABASE");
        String user = System.getenv("MYSQL_USER");
        String password = System.getenv("MYSQL_PASSWORD");

        if (host == null)
            host = "localhost";
        if (database == null) {
            throw new NoSuchFieldException("MYSQL_DATABASE environment variable not set and .my.cnf not found");
        }
        if (user == null) {
            throw new NoSuchFieldException("MYSQL_USER environment variable not set and .my.cnf not found");
        }
        if (password == null)
            password = "";

        return new DbUser(host, database, user, password);
    }

    private static Properties parseMyCnf(File file) throws IOException {
        Properties props = new Properties();
        boolean inClientSection = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();

                // Skip comments and empty lines
                if (line.isEmpty() || line.startsWith("#") || line.startsWith(";")) {
                    continue;
                }

                // Check for section headers
                if (line.startsWith("[")) {
                    inClientSection = line.equalsIgnoreCase("[client]");
                    continue;
                }

                // Parse key=value pairs in [client] section
                if (inClientSection && line.contains("=")) {
                    int idx = line.indexOf('=');
                    String key = line.substring(0, idx).trim();
                    String value = line.substring(idx + 1).trim();
                    // Remove quotes if present
                    if ((value.startsWith("\"") && value.endsWith("\"")) ||
                            (value.startsWith("'") && value.endsWith("'"))) {
                        value = value.substring(1, value.length() - 1);
                    }
                    props.setProperty(key, value);
                }
            }
        }

        return props;
    }
}
