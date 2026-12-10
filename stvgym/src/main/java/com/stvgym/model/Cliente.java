package com.stvgym.model;

public class Cliente {
    private int id;
    private String rut;
    private String nombre;
    private String telefono;
    private String correo;

    public Cliente(int id,String rut,String nombre,String telefono,String correo){

        this.id = id;
        this.rut = rut;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;

    }
    public Cliente(String rut,String nombre,String telefono,String correo){

        this.rut = rut;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
    }
    public int getId(){

        return this.id;

    }
    public void setId(int id){

        this.id = id;

    }
    public String getRut(){

        return this.rut;
    }
    public void setRut(String rut){

        this.rut = rut;
    }
    public String getNombre(){

        return  this.nombre;
    }
    public void setNombre(String nombre){

        this.nombre = nombre;
    }
    public String getTelefono(){

        return this.telefono;
    }
    public void setTelefono(String telefono){

        this.telefono = telefono;
    }
    public String getCorreo(){

        return this.correo;
    }
    public void setCorreo(String correo){

        this.correo = correo;
    }
}   

 
