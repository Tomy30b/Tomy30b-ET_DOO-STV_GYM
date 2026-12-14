package com.stvgym.model;

public abstract class Plan implements BoletaGym {
    protected  int id;
    protected  int precio;
    protected String estado;
    protected int idCliente;
    protected int meses;
    protected String codigo;


    public Plan(int id,int precio,int meses,String estado,int idCliente,String codigo){

        this.id = id;
        this.precio = precio;
        this.meses = meses;
        this.estado = estado;
        this.idCliente = idCliente;
        this.codigo = codigo;
    }
    public Plan(int precio,int meses,String estado,int idCliente,String codigo){
        this.precio = precio;
        this.meses = meses;
        this.estado = estado;
        this.idCliente = idCliente;
        this.codigo =  codigo;

    }
    public int getId(){

        return this.id;
    }
    public void setId(int id){

        this.id = id;
    }
   
    
    public String getCodigo(){

        return this.codigo;
    }
    public void setCodigo(String Codigo){

        this.codigo = Codigo;


    }
    
    public int getPrecio(){

        return this.precio;
    }
    public void setPrecio(int precio){

        this.precio = precio;
    }
    public String getEstado(){

        return this.estado;
    }
    public void setEstado(String estado){
        this.estado =  estado;
    }
    public int getMeses(){
        return this.meses;
    }
    public void setMeses(int meses){

        this.meses = meses;
    }
    public int getIdCliente(){

        return this.idCliente;
    }
    public void setidCliente(int idCliente){

        this.idCliente = idCliente;
    }
    public abstract int calcularCostofinal();

    @Override
    public String BoletaDelGym() {
        return "Codigo: " + codigo + "\n" 
        +" Tipo de plan: " + getTipo() + "\n"
         +"Precio Base mensual: " + precio + "\n"
         + "Meses pagados: " + meses + "\n" 
         +"Estado de pago: " + estado + "\n";
    }
    public abstract String getTipo();

    public int getCostoFinal(){

        return calcularCostofinal();
    }




}
