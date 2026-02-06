package models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import db.ConexionDB;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class ProductoDAO {
    
    ConexionDB conexion = new ConexionDB();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;
    
    
    public List listar(){
        String consultaSQL = "SELECT * FROM productos;";
        
        List<Producto> lista = new ArrayList<>();
        
        try {
            con = conexion.conectarBaseDatos();
            ps = con.prepareStatement(consultaSQL);
            rs = ps.executeQuery();
            
            while(rs.next()){
                
                Producto producto = new Producto();
                producto.setCodigo(rs.getInt(1));
                producto.setNombre(rs.getString(2));
                producto.setPrecio(rs.getDouble(3));
                producto.setInventario(rs.getInt(4));
                
                lista.add(producto);
          
            }
            
        } catch (SQLException e) {
            System.out.println("Error al  listar productos: " +  e);
        }
        
        return lista;

    }
    
    
    public void agregar(Producto producto){
        
        String consultaSQL = "insert into productos(nombre, precio, inventario) values (?,?,?)";
        
        try {
            con = conexion.conectarBaseDatos();
            ps = con.prepareStatement(consultaSQL);
            ps.setString(1, producto.getNombre());
            ps.setDouble(2, producto.getPrecio());
            ps.setInt(3, producto.getInventario());
            ps.executeUpdate();
        
        } catch (SQLException e) {
            System.out.println(e);
            System.out.println("Error al agregar el producto: " + e);
        }
    }
}
