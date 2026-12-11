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
    //Le agrego una validacion para evitar que quede vacio o nulo para pdroteger el dato
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()){ //Detecta si no se envio el nombre (null), si esta vacio ("") o si solo tiene espacios ("  ")
            throw  new IllegalArgumentException("El nombre del cliente no puede estar vacio");
        }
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
    //Se agrega el toString para que asi en la clase cajaNormal muestre el cliente, que salga el nombre, el correo, celular, etc en vez de un codigo raro de memoria
    @Override
    public String toString(){
        return nombre + (correo != null && !correo.isBlank() ? "(" + correo + ")" : "");
    }
}
