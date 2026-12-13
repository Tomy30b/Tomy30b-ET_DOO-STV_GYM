package com.stvgym.controller;

import java.util.ArrayList;

import com.stvgym.dao.DaoDB;
import com.stvgym.repository.planRepository;

public class planController {
    private DaoDB daodb;

    public planController() {
        planRepository = new planRepository();
    }

    //crud
    public ArrayList<Plan> obtenerTodos(){
        return planRepository.obtenerTodos();
    }
    public void agregar(String tipo, String codigo, String preciotxt, String mesestxt, String estado, String idClientetxt,
         boolean extra1, boolean extra2){
        
        if (!validarTexto(codigo) || !validarTexto(estado)){
            throw new IllegalArgumentException("Ingrese los datos obligatorios (!)");
        }
        if(!validarEntero(preciotxt) || !validarEntero(mesestxt) || !validarEntero(idClientetxt)){
            throw new IllegalArgumentException("Los datos deben ser enteros mayores a 0 (!)");
        }
        int precio = Integer.parseInt(preciotxt.trim());
        int meses = Integer.parseInt(mesestxt.trim());
        int idCliente = Integer.parseInt(idClientetxt.trim());
         
        Plan nuevoPlan;
        if ("PREMIUM".equalsIgnoreCase(tipo)) {
            nuevoPlan = new PlanPremium(precio, estado, idCliente, codigo.trim().toUpperCase(), extra1, extra2);
        } else if ("ESTANDAR".equalsIgnoreCase(tipo)){
            nuevoPlan = new PlanEstandar(precio, estado, idCliente, codigo.trim().toUpperCase(), extra1, extra2);
        } else {
            throw new IllegalArgumentException("Tipo de plan invalido (!)");
        }
        nuevoPlan.setMeses(meses);
        planRepository.agregar(nuevoPlan);
    }
    

    public void actualizar(Plan plan, String preciotxt, String mesestxt, String estado, String idClientetxt, 
        boolean extra1, boolean extra2){
        if (plan == null) {
        throw new IllegalArgumentException("Selecciona un plan (!)");
        }

        if (!validarTexto(estado)) {
            throw new IllegalArgumentException("El estado es obligatorio (!)");
        }
        if (!validarEntero(preciotxt) || !validarEntero(mesestxt) || !validarEntero(idClientetxt)) {
            throw new IllegalArgumentException("Ingrese datos enteros mayores a 0");
        }

        plan.setPrecio(Integer.parseInt(preciotxt.trim()));
        plan.setMeses(Integer.parseInt(mesestxt.trim()));
        plan.setEstado(estado);
        plan.setidCliente(Integer.parseInt(idClientetxt.trim()));

        if (plan instanceof PlanPremium premium) {
            premium.setHayentrenador(extra1);
            premium.setAccesocancha(extra2);
        } else if (plan instanceof PlanEstandar estandar) {
            estandar.setAccesoZumba(extra1);
            estandar.setaccesoTinaja(extra2);
        }
        
        planRepository.actualizar(plan);

    }    
    public void eliminar(Plan plan){
    if (plan == null) {
        throw new IllegalArgumentException("Seleccione un plan (!)");
    }
    planRepository.eliminar(plan.getId());
    }


    //clases de ayuda o auxiliares por decirlo asi 

    private boolean validarTexto(String texto_a_validar){
        return texto_a_validar != null &&  !texto_a_validar.trim().isEmpty();
}
    private boolean validarEntero(String texto_a_int){
        if (texto_a_int == null || texto_a_int.trim().isEmpty()) {
            return false;
        }
        try {
            int numero_parseado = Integer.parseInt(texto_a_int.trim());
            return numero_parseado > 0;
        } catch (NumberFormatException e) {
            return false;
        }
}

// parte del cliente ------------------------------------------------------------------

    public ArrayList<cliente> obtenerTodos(){
        return 
    }
}