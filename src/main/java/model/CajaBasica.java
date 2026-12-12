package model;

public class CajaBasica extends CajaNormal {
    public CajaBasica(){

    }
    public CajaBasica(String codigo, double precioBase, String nivelMaduracion, boolean envaseRetornable, Cliente cliente){
        super(codigo, precioBase, nivelMaduracion, envaseRetornable, cliente);
    }

    @Override
    public double calcularTotal(){
        return getPrecioBase();
    }

    @Override
    public String toString(){
        return super.toString() + " - Normal";
    }
}