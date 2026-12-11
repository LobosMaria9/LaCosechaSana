package model;

public class CajaTropical extends CajaNormal {
    //Subclase; CajaTropical: Vaa heredar atributos de la caja CajaNormal y agregando los atributos propios
    // de esta clase
    private String paisOrigen;
    private boolean requiereRefrigeracion;

    public CajaTropical(){

    }
    public CajaTropical(String codigo, double precioBase, String nivelMaduracion, boolean envaseRetornable, Cliente cliente, String paisOrigen, boolean requiereRefrigeracion){
        super(codigo, precioBase, nivelMaduracion, envaseRetornable, cliente);
        this.paisOrigen = paisOrigen;
        this.requiereRefrigeracion = requiereRefrigeracion;
    }

    public String getPaisOrigen() {
        return paisOrigen;
    }

    public void setPaisOrigen(String paisOrigen) {
        this.paisOrigen = paisOrigen;
    }

    public boolean isRequiereRefrigeracion() {
        return requiereRefrigeracion;
    }

    public void setRequiereRefrigeracion(boolean requiereRefrigeracion) {
        this.requiereRefrigeracion = requiereRefrigeracion;
    }
    @Override
    public double calcularTotal(){
        double extraRefrigeracion = requiereRefrigeracion ? 2500.0 : 0.0;
        return getPrecioBase() + extraRefrigeracion;
    }
    //Agrego un toString para que muestre el país de origen y si requiere refrigeracion junto con los datos de la clase abstracta
    @Override
    public String toString(){
        return super.toString() + " - Tropical [Pais: " + paisOrigen + ", Refrigeracion: " + (requiereRefrigeracion ? "Si" : "No") + "]";
    }
}
