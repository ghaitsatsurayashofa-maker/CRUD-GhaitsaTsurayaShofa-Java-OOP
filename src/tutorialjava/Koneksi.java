package tutorialjava;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {
    private static Connection mysqlconfig;
    public static Connection configDB() throws SQLException {
        try {
           
            String url = "jdbc:mysql://localhost:3306/tutorialjavaghaitsa"; 
            String user = "root"; 
            String pass = "";     
            
            DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
            mysqlconfig = DriverManager.getConnection(url, user, pass);            
        } catch (Exception e) {
            System.err.println("Koneksi ke database gagal: " + e.getMessage());
        }
        return mysqlconfig;
    }    
}
