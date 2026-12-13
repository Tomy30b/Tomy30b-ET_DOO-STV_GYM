package com.stvgym.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;          
import java.util.ArrayList;

import com.stvgym.database.ConexionDB;
import com.stvgym.model.Plan;
import com.stvgym.model.PlanEstandar;
import com.stvgym.model.PlanPremium;

public class DaoDB implements PlanDao {

    @Override public ArrayList<Plan> obtenerTodos(){
        ArrayList<Plan> lista = new ArrayList<>();
        String sql = "SELECT * FROM PLANES ORDER BY ID_PLAN ASC";
        try(Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    int id = rs.getInt("ID_PLAN");
                    String tipo = rs.getString("TIPO");
                    int precio = rs.getInt("PRECIO");
                    int meses = rs.getInt("MESES");
                    String estado = rs.getString("ESTADO");
                    int id_cliente = rs.getInt("ID_CLIENTE");
                    String codigo = rs.getString("CODIGO");

                    if ("ESTANDAR".equalsIgnoreCase(tipo)){
                        boolean accesoZumba = "S".equalsIgnoreCase(rs.getString("ACCESO_ZUMBA"));
                        boolean accesoTinaja = "S".equalsIgnoreCase(rs.getString("ACCESO_TINAJA"));
                        lista.add(new PlanEstandar(id, precio,meses, estado, id_cliente, codigo, accesoZumba,accesoTinaja));
                    }
                    else if ("PREMIUM".equalsIgnoreCase(tipo)){
                        boolean hayEntrenador = "S".equalsIgnoreCase(rs.getString("HAY_ENTRENADOR")); 
                        boolean accesoCancha = "S".equalsIgnoreCase(rs.getString("ACCESO_CANCHA"));
                        lista.add(new PlanPremium(id, precio,meses, estado, id_cliente, codigo,hayEntrenador ,accesoCancha ));
                    }
                }
            } catch (Exception e) {System.out.println("Error al listar los planes" + e.getMessage());}
            return lista;
    }

    @Override 
    public void agregar(Plan plan){
        String sql = "INSERT INTO PLANES (TIPO,PRECIO,MESES,ESTADO,ID_CLIENTE,CODIGO,ACCESO_ZUMBA,ACCESO_TINAJA,HAY_ENTRENADOR,ACCESO_CANCHA) VALUES (?,?,?,?,?,?,?,?,?,?)";
        try(Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);){
                ps.setString(1, plan.getTipo());
                ps.setInt(2, plan.getPrecio());
                ps.setInt(3,plan.getMeses());
                ps.setString(4, plan.getEstado());
                ps.setInt(5, plan.getIdCliente());
                ps.setString(6, plan.getCodigo());
                if (plan instanceof PlanEstandar estandar){
                    ps.setString(7, estandar.getAccesoTinaja() ? "S" : "N");
                    ps.setString(8, estandar.getaccesoZumba() ? "S" : "N");
                    ps.setNull(9, java.sql.Types.INTEGER);
                    ps.setNull(10, java.sql.Types.INTEGER);
                }
                else if (plan instanceof PlanPremium premium){
                    ps.setString(9, premium.getHayentrenador() ? "S" : "N");
                    ps.setString(10, premium.getAccesocancha() ? "S" : "N");
                    ps.setNull(7, java.sql.Types.INTEGER);
                    ps.setNull(8, java.sql.Types.INTEGER);
                }
                
                ps.executeUpdate();
            } catch (Exception e) {System.out.println("Error al guardar el plan" + e.getMessage());}
    }

    @Override 
    public void actualizar(Plan plan){
        String sql = "UPDATE PLANES SET TIPO=?, PRECIO=?,MESES=?, ESTADO=?, ID_CLIENTE=?, CODIGO=?, ACCESO_TINAJA=?, ACCESO_ZUMBA=?, HAY_ENTRENADOR=?, ACCESO_CANCHA=? WHERE ID_PLAN=?";
        try(Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);){
                ps.setString(1, plan.getTipo());
                ps.setInt(2, plan.getPrecio());
                ps.setInt(3, plan.getMeses());
                ps.setString(4, plan.getEstado());
                ps.setInt(5, plan.getIdCliente());
                ps.setString(6, plan.getCodigo());
                if (plan instanceof PlanEstandar estandar){
                    ps.setString(7, estandar.getAccesoTinaja() ? "S" : "N");
                    ps.setString(8, estandar.getaccesoZumba() ? "S" : "N");
                    ps.setNull(9, java.sql.Types.INTEGER);
                    ps.setNull(10, java.sql.Types.INTEGER);
                }
                else if (plan instanceof PlanPremium premium){
                    ps.setString(9, premium.getHayentrenador() ? "S" : "N");
                    ps.setString(10, premium.getAccesocancha() ? "S" : "N");
                    ps.setNull(7, java.sql.Types.INTEGER);
                    ps.setNull(8, java.sql.Types.INTEGER);
                }
                ps.setInt(11, plan.getId());
                ps.executeUpdate();
            } catch (Exception e) {System.out.println("Error al actualizar el plan" + e.getMessage());}
    }

    @Override 
    public void eliminar(int id){
        String sql = "DELETE FROM PLANES WHERE ID_PLAN=?";
        try(Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);){    
                ps.setInt(1, id);
                ps.executeUpdate();
            } catch (Exception e) {System.out.println("Error al eliminar el plan" + e.getMessage());}
    }
}
