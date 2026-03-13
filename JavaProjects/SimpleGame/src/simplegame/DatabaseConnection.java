package simplegame;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    private static final String URL =
            "jdbc:sqlserver://localhost:1433;"
            + "databaseName=TroChoiDonGian;"
            + "user=sa;"
            + "password=123456;"
            + "encrypt=true;"
            + "trustServerCertificate=true;";

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL);
    }
}