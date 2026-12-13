package com.stvgym.dao;

import java.util.ArrayList;

import com.stvgym.model.Plan;

public interface PlanDao {
    
    public ArrayList<Plan> obtenerTodos();
    void agregar(Plan plan);
    void actualizar(Plan plan);
    void eliminar(int id);
    
}
