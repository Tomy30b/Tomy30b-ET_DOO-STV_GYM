package com.stvgym.model;

public class PlanEstandar extends Plan  {

    private boolean accesoZumba;
    private boolean accesoTinaja;


    public PlanEstandar(int id ,int precio,int meses,String estado,int idCliente,String codigo,boolean accesoZumba,boolean accesoTinaja){

        super(id, precio,meses, estado, idCliente,codigo);
        this.accesoZumba = accesoZumba;
        this.accesoTinaja = accesoTinaja;

    }
    public PlanEstandar(int precio,int meses,String estado,int idCliente,String codigo,boolean accesoZumba,boolean accesoTinaja){

        super( precio,meses, estado, idCliente, codigo);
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
        
        return super.BoletaDelGym() + 
        "Zumba: "+ (this.accesoZumba ? "Si (+$20000)" : "No" ) + "/n"
         +"| Tinaja: " + (this.accesoTinaja ? "Si (+$15000)" : "No")+ "/n"
        +"TOTAL A PAGAR: " + calcularCostofinal();
        
    }
    


        
        
    
}
