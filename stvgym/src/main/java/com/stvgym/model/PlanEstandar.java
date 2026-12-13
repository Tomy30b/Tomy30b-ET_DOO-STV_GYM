package com.stvgym.model;

public class PlanEstandar extends Plan  {

    private boolean accesoZumba;
    private boolean accesoTinaja;


    public PlanEstandar(int id , String tipo, int precio,String estado,int idCliente,String codigo,boolean accesoZumba,boolean accesoTinaja){

        super(id, tipo, precio, estado, idCliente,codigo);
        this.accesoZumba = accesoZumba;
        this.accesoTinaja = accesoTinaja;

    }
    public PlanEstandar(String tipo, int precio,String estado,int idCliente,String codigo,boolean accesoZumba,boolean accesoTinaja){

        super(tipo, precio, estado, idCliente, codigo);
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
    @Override
    public String getTipo() {
        
        return "ESTANDAR";
    }
    @Override
    public int calcularCostofinal() {
        
        return meses* precio + (accesoZumba ? 20000 : 0) + (accesoTinaja ? 15000 : 0);
    }
    @Override
    public String BoletaDelGym() {
        
        return super.BoletaDelGym() + "Zumba: "+ this.accesoZumba + "| Tinaja: " + this.accesoTinaja;
        
    }
    


        
        
    
}
