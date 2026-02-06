package db;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    
    
    Connection con;
    String driver = "com.mysql.cj.jdbc.Driver";
    String dbName = "app_inventario";
    String url = "jdbc:mysql://localhost:3306/"+dbName+"?useSSL=false&serverTimezone=UTC";
    String usuario = "root"; 
    String password = "root0021";
    
    public Connection conectarBaseDatos(){
    
        try {
            Class.forName(driver);
            con = DriverManager.getConnection(url, usuario, password);
            System.out.println("Conexion base de datos existosa");
        } catch (ClassNotFoundException | SQLException e) {
            
            System.out.println("Error de conexion base de datos " +  e);
        }
        return con;
    }
   
}

