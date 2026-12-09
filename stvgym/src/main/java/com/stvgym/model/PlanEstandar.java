package com.stvgym.model;

public class PlanEstandar extends Plan implements BoletaGym {

    private boolean accesoZumba;
    private boolean accesoTinaja;


    public PlanEstandar(int id , String nombre,String rut,int precio,String estado,int meses,boolean accesoZumba,boolean accesoTinaja){

        super(id, nombre, rut, precio, estado, meses);
        this.accesoZumba = accesoZumba;
        this.accesoTinaja = accesoTinaja;

    }
    public PlanEstandar(String nombre,String rut,int precio,String estado,int meses,boolean accesoZumba,boolean accesoTinaja){

        super(nombre, rut, precio, estado, meses);
        this.accesoZumba = accesoZumba;
        this.accesoTinaja = accesoTinaja;
    }
    public boolean getaccesoZumba(){
        return  this.accesoZumba;
    }
    public void setAccesoZumba(boolean accesoZumba){
        this.accesoZumba = accesoZumba;

    }
    public boolean getAccesoTinaja(){

        return this.accesoTinaja;

    }
    public void setaccesoTinaja(boolean accesoTinaja){

        this.accesoTinaja = accesoTinaja;
    }
    public String getTipo(){

        return "ESTANDAR";
    }
    @Override
    public int calcularCostofinal() {
        
        return meses* precio + (accesoZumba ? 20000 : 0) + (accesoTinaja ? 15000 : 0);
    }
    @Override
    public void BoletaDelGym(String nombre, int precio, int meses) {
        System.out.println("Nombre: " + nombre +"| Precio: " + precio + "| Meses pagados: " + meses );
        
    }
}
