package com.stvgym.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.stvgym.database.ConexionDB;

public class DaoDB implements PlanDao {

    @Override public ArrayList<Plan> obtenerTodos(){
        ArrayList<Plan> lista = new ArrayList<>();
        String sql = "SELECT * FROM PLANES ORDER BY id=? ASC";
        try(Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){

                while(rs.next()){
                    int id = rs.getInt("ID");
                    String tipo = rs.getString("TIPO");
                    int precio = rs.getInt("PRECIO");
                    String estado = rs.getString("ESTADO");
                    int id_cliente = rs.getInt("ID_CLIENTE");
                    String codigo = rs.getString("CODIGO");

                    if ("ESTANDAR".equalsIgnoreCase(tipo)){
                        String accesoZumba = rs.getString("ACCESO_ZUMBA");
                        String accesoTinaja = rs.getString("ACCESO_TINAJA");
                    }
                    else if ("PREMIUM".equalsIgnoreCase(tipo)){
                        String hayEntrenador = rs.getString("HAY_ENTRENADOR"); 
                        String accesoCancha = rs.getString("ACCESO_CANCHA");
                    }
                }
            } catch (Exception e) {System.out.println("Error al listar los planes" + e.getMessage());}
            return lista;
    }
    
}
