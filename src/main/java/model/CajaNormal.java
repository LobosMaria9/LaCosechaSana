package model;

public abstract class CajaNormal {
    // Esta es la clase abstracta que tendra: atributos comunes y propios (nivelMaduracion, envaseretornable)
    // relacion con cliente, constructores , getters y setters y metodo abstracto
    private String codigo;
    private double precioBase;
    private String nivelMaduracion;
    private boolean envaseRetornable;
    private Cliente cliente;

    public CajaNormal(){

    }
    public CajaNormal(String codigo, double precioBase, String nivelMaduracion, boolean envaseRetornable, Cliente cliente){
        this.codigo = codigo;
        this.precioBase = precioBase;
        this.nivelMaduracion = nivelMaduracion;
        this.envaseRetornable = envaseRetornable;
        this.cliente = cliente;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    public String getNivelMaduracion() {
        return nivelMaduracion;
    }

    public void setNivelMaduracion(String nivelMaduracion) {
        this.nivelMaduracion = nivelMaduracion;
    }

    public boolean isEnvaseRetornable() {
        return envaseRetornable;
    }

    public void setEnvaseRetornable(boolean envaseRetornable) {
        this.envaseRetornable = envaseRetornable;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    public abstract double calcularTotal();

    //Agrego una sobrecarga para que calcule el descuento en pesos
    public double calcularTotal(double descuento){
        if (descuento < 0){
            throw new IllegalArgumentException("El descuento no puede ser negativo"); //Esto evita valores negativos con error claro y especifico
        }
        double totalDescuento = calcularTotal() - descuento;
        return Math.max(0, totalDescuento);
    }
    @Override // El Override se encarga de: Usar el calcularTotal() de cada subclase y resta un descuento sin bajar de 0
    public String toString(){
        // EL toString nos sirven para reviar rapido los datos de la clase caja sin que salga un codigo raro de memoria
        String nombreCliente = (cliente != null) ? cliente.toString() : "Sin cliente";
        return "Caja [" + codigo + "] - Maduracion " + nivelMaduracion + "- Base: " + precioBase + "- Retornable: " + (envaseRetornable ? "Si" : "No") + "- Cliente: " + nombreCliente;
    }
}
