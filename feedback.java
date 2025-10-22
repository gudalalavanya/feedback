package fsdproject;

import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import java.sql.*;

public class feedback {
    public static void main(String[] args) {
        try {
            // Load Oracle JDBC Driver
            Class.forName("oracle.jdbc.driver.OracleDriver");

            // Connect to Oracle DB
            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:xe", "system", "manager");

            if (con != null) {
                System.out.println("✅ Connection Established");
            }

            Statement stmt = con.createStatement();

            // 1. Drop trigger if it exists
            try {
                stmt.executeUpdate("DROP TRIGGER feed_trigger");
                System.out.println("ℹ️ Existing trigger feed_trigger dropped");
            } catch (SQLException e) {
                System.out.println("⚠️ Trigger feed_trigger does not exist or already dropped");
            }

            // 2. Drop sequence if it exists
            try {
                stmt.executeUpdate("DROP SEQUENCE feed_seq");
                System.out.println("ℹ️ Existing sequence feed_seq dropped");
            } catch (SQLException e) {
                System.out.println("⚠️ Sequence feed_seq does not exist or already dropped");
            }

            // 3. Drop table if it exists
            try {
                stmt.executeUpdate("DROP TABLE feed CASCADE CONSTRAINTS");
                System.out.println("ℹ️ Existing table feed dropped");
            } catch (SQLException e) {
                System.out.println("⚠️ Table feed does not exist or already dropped");
            }

            // 4. Create table
            String createTable = "CREATE TABLE feed ("
                    + "id NUMBER PRIMARY KEY, "
                    + "roll_no VARCHAR2(30) UNIQUE, "
                    + "name VARCHAR2(40), "
                    + "course VARCHAR2(50), "
                    + "DMDW VARCHAR2(20), "
                    + "CN VARCHAR2(20), "
                    + "FLAT VARCHAR2(20), "
                    + "SET_SUB VARCHAR2(20), "
                    + "AI VARCHAR2(20), "
                    + "CONSTRAINT fk_feedback_students FOREIGN KEY (roll_no) "
                    + "REFERENCES students(roll_no) ON DELETE CASCADE"
                    + ")";
            stmt.executeUpdate(createTable);
            System.out.println("✅ Table feed created");

            // 5. Create sequence
            String createSeq = "CREATE SEQUENCE feed_seq START WITH 1 INCREMENT BY 1 NOCACHE";
            stmt.executeUpdate(createSeq);
            System.out.println("✅ Sequence feed_seq created");

            // 6. Create trigger
            String createTrigger = "CREATE OR REPLACE TRIGGER feed_trigger "
                    + "BEFORE INSERT ON feed "
                    + "FOR EACH ROW "
                    + "BEGIN "
                    + "  SELECT feed_seq.NEXTVAL INTO :NEW.id FROM dual; "
                    + "END;";
            stmt.executeUpdate(createTrigger);
            System.out.println("✅ Trigger feed_trigger created");

            // 7. Close connection
            con.close();

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
            e.printStackTrace();
        }
    }}
