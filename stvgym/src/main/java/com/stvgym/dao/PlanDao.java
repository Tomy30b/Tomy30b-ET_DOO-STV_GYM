package com.stvgym.dao;

import java.util.ArrayList;

public interface PlanDao {

    public ArrayList<Plan> obtenerTodos();
    void agregar(Plan plan);
    void actualizar(Plan plan);
    void eliminar(int id);
    
}
