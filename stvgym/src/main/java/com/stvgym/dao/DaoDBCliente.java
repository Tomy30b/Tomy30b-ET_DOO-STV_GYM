package com.stvgym.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Optional;

import com.stvgym.database.ConexionDB;
import com.stvgym.model.Cliente;


public class DaoDBCliente implements ClienteDao {

    @Override public ArrayList<Cliente> obtenerTodos(){
        ArrayList<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM CLIENTE ORDER BY ID_CLIENTE ASC";
        try(Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    int id_cliente = rs.getInt("ID_CLIENTE");   
                    String rut = rs.getString("RUT");
                    String nombre = rs.getString("NOMBRE");
                    String telefono = rs.getString("TELEFONO");
                    String correo = rs.getString("CORREO_ELECTRONICO");

                    lista.add(new Cliente(id_cliente, rut, nombre, telefono, correo));
                }
            } catch (Exception e) {System.out.println("Error al listar los clientes" + e.getMessage());}
            return lista;
    }

    @Override 
    public boolean actualizar(Cliente cliente) throws SQLException {
        String sql = "UPDATE CLIENTE SET RUT=?,NOMBRE=?, TELEFONO=?, CORREO_ELECTRONICO=? WHERE ID_CLIENTE=?";
        try(Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql)){
                ps.setString(1, cliente.getRut());
                ps.setString(2, cliente.getNombre());
                ps.setString(3, cliente.getTelefono());
                ps.setString(4, cliente.getCorreo());

                ps.setInt(5, cliente.getId());
                return ps.executeUpdate() > 0;
            } 
    }

    @Override 
    public int agregar(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO CLIENTE (RUT,NOMBRE, TELEFONO, CORREO_ELECTRONICO) VALUES (?,?,?,?)";
        try(Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql, new String[]{"ID_CLIENTE"})){
                ps.setString(1, cliente.getRut());
                ps.setString(2, cliente.getNombre());
                ps.setString(3, cliente.getTelefono());
                ps.setString(4, cliente.getCorreo());
                ps.executeUpdate();

                try(ResultSet rs = ps.getGeneratedKeys()){
                    if (rs.next()){
                        int idGenerado = rs.getInt(1);
                        cliente.setId(idGenerado);
                        return idGenerado;
                    }
                    
                }
            } throw new SQLException("Error al actualizar los clientes");
    }

    @Override 
    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM CLIENTE WHERE ID_CLIENTE=?";
        try(Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);){    
                ps.setInt(1, id);
                return ps.executeUpdate() > 0;
            } 
    } 

    @Override
    public Optional<Cliente> buscarPorRut(String rut) throws SQLException {
        
        String sql = "SELECT * FROM CLIENTE WHERE RUT=?";
        try (Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql)){
                ps.setString(1, rut);
                try(ResultSet rs = ps.executeQuery()){
                    if (rs.next()){
                        return Optional.of(new Cliente(
                            rs.getInt("ID_CLIENTE"),
                            rs.getString("RUT"),
                            rs.getString("NOMBRE"),
                            rs.getString("TELEFONO"),
                            rs.getString("CORREO_ELECTRONICO")
                        ));
                    }
                }
            }
        return Optional.empty();
    }

}
