package MySQL_connect;

import java.sql.*;
public class MySQLConnect_2 {
    private static final String DB_URL = "jdbc:mysql://127.0.0.1:3306/student_db";
    private static final String DB_USERNAME = "root";
    private static final String DB_PASSWORD = "447724";

    public static void main(String[] args) {
        try {
            // connect to database
            Connection con = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
            // System.out.println("Connection to DB succeed !");

            // create statement
            Statement stm = con.createStatement();

            // execute SQL query
            ResultSet rs = stm.executeQuery("SELECT * FROM Student");
            //student show
            System.out.println("Student List");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt(1) +
                        ", Name: " + rs.getString(2) +
                        ", Age: " + rs.getInt(3) +
                        ", Major: " + rs.getString(4));
            }

            rs = stm.executeQuery("SELECT * FROM Professor");
            System.out.println("Professor");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt(1) +
                        ", Name: " + rs.getString(2) +
                        ", Address: " + rs.getString(3));
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
