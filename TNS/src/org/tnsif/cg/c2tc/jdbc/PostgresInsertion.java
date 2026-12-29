package org.tnsif.cg.c2tc.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

public class PostgresInsertion {

    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost:5432/postgres";
        String username = "postgres";
        String password = "dhanu123";

        try {
            // Step 1: Load PostgreSQL JDBC Driver
            Class.forName("org.postgresql.Driver");

            // Step 2: Establish database connection
            try (Connection c = DriverManager.getConnection(
                    url, username, password)) {

                c.setAutoCommit(false);

                System.out.println("Opened database successfully");

                try (Statement stmt = c.createStatement()) {

                    // Step 3: Find the next available ID
                    int nextId = 1;

                    try (ResultSet rs = stmt.executeQuery(
                            "SELECT COALESCE(MAX(ID), 0) + 1 FROM COMPANY")) {

                        if (rs.next()) {
                            nextId = rs.getInt(1);
                        }
                    }

                    // Step 4: Insert first record
                    String sql = "INSERT INTO COMPANY "
                            + "(ID, NAME, AGE, ADDRESS, SALARY) "
                            + "VALUES (" + nextId
                            + ", 'Suresh', 32, 'California', 20000.00)";

                    stmt.executeUpdate(sql);

                    // Step 5: Insert second record
                    sql = "INSERT INTO COMPANY "
                            + "(ID, NAME, AGE, ADDRESS, SALARY) "
                            + "VALUES (" + (nextId + 1)
                            + ", 'Ramesh', 25, 'Texas', 15000.00)";

                    stmt.executeUpdate(sql);

                    // Step 6: Insert third record
                    sql = "INSERT INTO COMPANY "
                            + "(ID, NAME, AGE, ADDRESS, SALARY) "
                            + "VALUES (" + (nextId + 2)
                            + ", 'Ram', 23, 'Norway', 20000.00)";

                    stmt.executeUpdate(sql);

                    // Step 7: Insert fourth record
                    sql = "INSERT INTO COMPANY "
                            + "(ID, NAME, AGE, ADDRESS, SALARY) "
                            + "VALUES (" + (nextId + 3)
                            + ", 'Sham', 25, 'Rich-Mond', 65000.00)";

                    stmt.executeUpdate(sql);

                    // Step 8: Save changes
                    c.commit();

                    System.out.println("Records created successfully");

                    // Step 9: Display inserted records
                    try (ResultSet rs = stmt.executeQuery(
                            "SELECT * FROM COMPANY ORDER BY ID")) {

                        System.out.println("\nCOMPANY TABLE:");
                        System.out.println(
                                "ID\tNAME\tAGE\tADDRESS\tSALARY");

                        while (rs.next()) {

                            System.out.println(
                                    rs.getInt("ID") + "\t"
                                    + rs.getString("NAME") + "\t"
                                    + rs.getInt("AGE") + "\t"
                                    + rs.getString("ADDRESS") + "\t"
                                    + rs.getDouble("SALARY"));
                        }
                    }

                } catch (Exception e) {

                    c.rollback();
                    System.err.println("Error: " + e.getMessage());
                }
            }

        } catch (Exception e) {

            System.err.println(
                    e.getClass().getName() + ": " + e.getMessage());
        }
    }
}