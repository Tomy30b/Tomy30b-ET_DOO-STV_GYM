package com.stvgym.repository;

import java.util.ArrayList;

import com.stvgym.dao.DaoDB;
import com.stvgym.model.Plan;

public class planRepository {
    private DaoDB daoDB;

    public planRepository() {
        daoDB = new DaoDB();
    }
    
    //Crud
    public ArrayList<Plan> obtenerTodos(){
        return daoDB.obtenerTodos();
    }      
    public void agregar(Plan plan){
        daoDB.agregar(plan);
    }
    public void actualizar(Plan plan){
        daoDB.actualizar(plan);
    }
    public void eliminar(int id){
        daoDB.eliminar(id);
    }

}
