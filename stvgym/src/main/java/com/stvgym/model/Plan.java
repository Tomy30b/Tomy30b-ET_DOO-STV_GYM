package com.stvgym.model;

public abstract class Plan implements BoletaGym {
    protected  int id;
    protected  String nombre;
    protected  String rut;
    protected  int precio;
    protected String estado;
    protected int meses;


    public Plan(int id,String nombre,String rut,int precio,String estado,int meses){

        this.id = id;
        this.nombre = nombre;
        this.rut = rut;
        this.precio = precio;
        this.estado = estado;
        this.meses = meses;
    }
    public Plan(String nombre,String rut,int precio,String estado,int meses){
        this.nombre = nombre;
        this.rut = nombre;
        this.precio = precio;
        this.estado = estado;
        this.meses = meses;

    }
    public int getId(){

        return this.id;
    }
    public void setId(int id){

        this.id = id;
    }
    public String getNombre(){

        return this.nombre;
    }
    public void setNombre(String nombre){

        this.nombre = nombre;


    }
    public String getRut(){

        return this.rut;
    }
    public void setRut(String rut){

        this.rut = rut;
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
    public abstract int calcularCostofinal();

    @Override
    public String BoletaDelGym() {
        return "Nombre: " + this.nombre + "Precio: " + precio + "Meses pagados: " + meses;
    }




}
