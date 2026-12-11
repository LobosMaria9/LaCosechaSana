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


    // Se agrega la validacion de recargo festivo para que evite que sea menos que 0 lanzando un IllegalArgumentException
    public void setRecargoFestivo(double recargoFestivo) {
        if (recargoFestivo < 0 ){
            throw new IllegalArgumentException("El recargo festivo no puede ser negativo");
        }
        this.recargoFestivo = recargoFestivo;
    }
    @Override
    public double calcularTotal(){
        return getPrecioBase() + recargoFestivo;
    }
    @Override
    //Se agrega el toString para que cuando se imprima una cajanavdenia se vera el empaque y el recargo festivo junto con los datos heredados
    public String toString(){
        return super.toString() + "- Navidenia [Empaque: " + empaqueFestivo + ", Recargo: " + recargoFestivo;
    }
}
