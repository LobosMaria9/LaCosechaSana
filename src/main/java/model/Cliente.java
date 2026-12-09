package model;

public class Cliente {
    //Atributos unicos
    private int id;
    private String nombre;
    private String celular;
    private String telefonoFijo;
    private String correo;

    //Constructores vacio y con parametros
    public Cliente(){

    }
    public Cliente(int id, String nombre, String celular, String telefonoFijo, String correo){
        this.id = id;
        this.nombre = nombre;
        this.celular = celular;
        this.telefonoFijo  = telefonoFijo;
        this.correo = correo;
    }
    //Get y setter de cada atributo de la clase de cliente

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getTelefonoFijo() {
        return telefonoFijo;
    }

    public void setTelefonoFijo(String telefonoFijo) {
        this.telefonoFijo = telefonoFijo;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
}
