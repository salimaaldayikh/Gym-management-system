package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    public static Connection connect() {

        try {

            Class.forName("org.sqlite.JDBC");

            Connection con =
                    DriverManager.getConnection("jdbc:sqlite:gym.db");

            System.out.println("Database Connected");
            System.out.println(new java.io.File("gym.db").getAbsolutePath());

            return con;

        } catch (Exception e) {

            System.out.println(e);

            return null;
        }
    }
}