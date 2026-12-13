package com.stvgym.model;

public abstract class Plan implements BoletaGym {
    protected  int id;
    protected String tipo;
    protected  int precio;
    protected String estado;
    protected int idCliente;
    protected int meses;
    protected String codigo;


    public Plan(int id, String tipo ,int precio,String estado,int idCliente,String codigo){

        this.id = id;
        this.tipo = tipo;
        this.precio = precio;
        this.estado = estado;
        this.idCliente = idCliente;
        this.codigo = codigo;
    }
    public Plan(String tipo, int precio,String estado,int idCliente,String codigo){
        this.tipo = tipo;
        this.precio = precio;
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
    public String getTipo(){
        return tipo;
    }
    public void setTipo(String tipo){
        
        this.tipo = tipo;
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
        return "Codigo: " + codigo +  "Precio: " + precio + "Meses pagados: " + meses;
    }
    public abstract String getTipo();

    public int getCostoFinal(){

        return calcularCostofinal();
    }




}
