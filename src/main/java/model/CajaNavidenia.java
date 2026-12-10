package model;

public class CajaNavidenia extends CajaNormal {
    //Subclase CajaNavidenia: Va a heredar la clase de cajaNormal, agregando los atributos festivos
    // Y calcular el total
    private String empaqueFestivo;
    private double recargoFestivo;

    public CajaNavidenia(){

    }
    public CajaNavidenia(String codigo, double precioBase, String nivelMaduracion, boolean envaseRetornable, Cliente cliente, String empaqueFestivo, double recargoFestivo){
        super(codigo, precioBase, nivelMaduracion, envaseRetornable, cliente);
        this.empaqueFestivo = empaqueFestivo;
        this.recargoFestivo = recargoFestivo;
    }

    public String getEmpaqueFestivo() {
        return empaqueFestivo;
    }

    public void setEmpaqueFestivo(String empaqueFestivo) {
        this.empaqueFestivo = empaqueFestivo;
    }

    public double getRecargoFestivo() {
        return recargoFestivo;
    }

    public void setRecargoFestivo(double recargoFestivo) {
        this.recargoFestivo = recargoFestivo;
    }
    @Override
    public double calcularTotal(){
        return getPrecioBase() + recargoFestivo;
    }
}
