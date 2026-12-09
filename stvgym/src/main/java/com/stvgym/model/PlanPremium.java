package com.stvgym.model;

public  class PlanPremium extends Plan{
    private boolean hayEntrenador;
    private boolean accesoCancha;


    public PlanPremium(int id,String nombre,String rut,int precio,String estado,int meses,boolean hayEntrenador,boolean accesoCancha){

        super(id, nombre, rut, precio, estado, meses);
        this.hayEntrenador = hayEntrenador;
        this.accesoCancha = accesoCancha;
    }
    public PlanPremium(String nombre,String rut,int precio,String estado,int meses,boolean hayEntrenador,boolean accesoCancha){
        super(nombre, rut, precio, estado, meses);
        this.hayEntrenador = hayEntrenador;
        this.accesoCancha = accesoCancha;
    }
    public boolean getHayentrenador(){
        return this.hayEntrenador;

    }
    public void setHayentrenador(boolean hayEntrenador){
        this.hayEntrenador = hayEntrenador;
    }
    public boolean getAccesocancha(){

        return this.accesoCancha;
    }
    public void setAccesocancha(boolean accesoCancha){

        this.accesoCancha = accesoCancha;
    }
    public String getTipo(){

        return "PREMIUM";
    }
    @Override
    public int calcularCostofinal() {
        
        return meses*precio + (hayEntrenador ? 40000 : 0) + (accesoCancha ? 15000 : 0);
    }
    @Override
    public String BoletaDelGym() {
        
        return super.BoletaDelGym() + "Entrenador: " + this.hayEntrenador + "| Cancha " + this.accesoCancha ;
    }
    
    
    

      
}
