package com.stvgym.model;

public class Plan {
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

}
