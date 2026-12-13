package com.stvgym.dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Optional;

import com.stvgym.model.Cliente;

public interface ClienteDao {

    public ArrayList<Cliente> obtenerTodos();
    int agregar(Cliente cliente) throws SQLException;
    boolean actualizar(Cliente cliente) throws SQLException;
    boolean eliminar(int id) throws SQLException;
    public Optional<Cliente> buscarPorRut(String rut) throws SQLException;
    
}
