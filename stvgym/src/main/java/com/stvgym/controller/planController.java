package com.stvgym.controller;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;



public class planController {
    private ClienteDAO clienteDAO;
    private PlanDAO planDAO;

    public planController() {
        this.clienteDao = new ClienteDaoImpl();
        this.planDAO = new planDAOImpl();
    }
    public void guardarSuscripcion(Cliente cliente, Plan plan) throws SQLException {
        validarDatos(cliente, plan);

        List<Plan> listaPlanes = planDao.listarTodos();
        for (plan p : listaPlanes) {
            if (p.getCodigo().equalsIgnoreCase(plan,getCodigo())) {
                throw new IllegalArgumentException("Ese codigo de plan ya existe");
            }
        }
    int idCliente;
    Optional<Cliente> clienteEncontrado = clienteDAO.buscarPorRut(cliente.getRut());

    if (clienteEncontrado.isPresent()) {
        idCliente = clienteEncontrado.get().getId;
        cliente.setId(idCliente);
    
        for (Plan p : listaPlanes) {
            if (p.getIdCliente() == idCliente && p.getEstado().equalsIgnoreCase("Por pagar")) {
                throw new IllegalArgumentException("El cliente tiene un plan por pagar, no puede sacar otro");
            }
        }
       clienteDAO.actualizar(cliente); 
    } else {
        idCliente = clienteDAO.insertar(Cliente);
    }

    plan.setidCliente(idCliente);
    planDAO.insertar(plan);

    }
    public void actualizarSuscripcion(Cliente cliente, Plan plan) throws SQLException {
        validarDatos(cliente, plan);

        List<Plan> listaPlanes = PlanDAO.listarTodos();
        for (Plan p : listaPlanes) {
            if (p.getId() != plan.getId() && p.getCodigo().equalsIgnoreCase(plan.getCodigo())) {
                throw new IllegalArgumentException("Ese codigo ya lo usa otro plan");
            }
        }
        clienteDAO.actualizar(cliente);
        planDAO.actualizar(plan);
    }    

    public void eliminarPlan(int idplan, int idCliente) throws SQLException {
        List<Plan> listaPlanes = PlanDAO.listarTodos();
        
        for (Plan p : listaPlanes) {
            if (p.getId( == idplan && p.getEstado().equalsIgnoreCase("Por pagar"))) {
                throw new IllegalArgumentException("No se puede eliminar un plan que esta por pagar");
            }
        }
        planDAO.eliminar(idplan);

        boolean tieneMasPlanes = false;
        for (Plan p : listaPlanes) {
            if (p.getId() != idplan && p.getIdCliente() == idCliente) {
                tieneMasPlanes = true;
                break;
            }
        }
        if (!tieneMasPlanes) {
            clienteDAO.eliminar(idCliente);

        }
    }
    public List<Plan> listarPlanes() throws SQLException {
        return planDAO.listarTodos();
    }
    public List<Cliente> listarClientes() throws SQLException {
        return clienteDAO.listarTodos();
    }


// metodos privados de validacion
    //Cliente
private void validarDatos(Cliente cliente, Plan plan){
    if (cliente.getRut().isEmpty || cliente.getRut().length() < 8) {
        throw new IllegalArgumentException("El rut ingresado es muy corto");
    }
    if (cliente.getNombre().isEmpty()) {
        throw new IllegalArgumentException("El nombre no puede quedar vacio");
    }
    if (!cliente.getCorreo().contains("@")) {
        throw new IllegalArgumentException("El correo debe de contener un '@' . ");
    }
    //reglas plan
    if (plan.getMeses() < 1 || plan.getMeses() > 12) {
        throw new IllegalArgumentException("Los meses deben estar entre 1 y 12");

    }
    if (plan instanceof planEstandar && plan.getPrecio() < 15000) {
        throw new IllegalArgumentException("El plan estandar cuesta minimo $15,000");
    }
    if (plan instanceof PlanPremium && plan.getPrecio() < 30000) {
        throw new IllegalArgumentException("El plan Premium cuesta minimo $30,000");
        }
    }
}