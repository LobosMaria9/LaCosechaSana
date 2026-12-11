package repository;

import dao.CajaDao;
import model.CajaNavidenia;
import model.CajaNormal;
import model.CajaTropical;

import java.util.List;

public class CajaRepository {
    private final CajaDao cajaDao;

    public CajaRepository(){
        this.cajaDao = new CajaDao();
    }
    public CajaRepository(CajaDao cajaDao){
        this.cajaDao = cajaDao;
    }
    public boolean registrarCajaNavidenia(CajaNavidenia caja, String empaqueFestivo, double recargoFestivo){
        validarCajaComun(caja);
        if (empaqueFestivo == null || empaqueFestivo.isBlank()){
            throw new IllegalArgumentException("El empaque festivo es obligatorio");
        }
        if (recargoFestivo < 0){
            throw new IllegalArgumentException("El recargo festino no puede ser negativo");
        }
        if (cajaDao.buscarPorCodigo((caja.getCodigo()) != null)){
            throw new IllegalStateException("Ya existe una caja con el codigo: " + caja.getCodigo());
        }
        return cajaDao.insertarCajaNavidena(caja, empaqueFestivo.trim(), recargoFestivo);
    }
    public boolean registrarCajaTropical(CajaTropical caja){
        validarCajaComun(caja);
        if (caja.getPaisOrigen() == null || caja.getPaisOrigen().isBlank()){
            throw new IllegalStateException("Ya existe un caja con ese codigo: " + caja.getCodigo());
        }
        return cajaDao.insertarCajaTropical(caja);
    }
    public List<CajaNormal> obtenerTodas(){
        return cajaDao.listarCajas();
    }
    public CajaNormal buscarPorCodigo(String codigo){
        if (codigo == null || codigo.isBlank()){
            throw new IllegalArgumentException("Ingrese un codigo para buscar");
        }
        return cajaDao.buscarPorCodigo(codigo.trim());
    }
    public boolean eliminarPorCodigo(String codigo){
        if (codigo == null || codigo.isBlank()){
            throw new IllegalArgumentException("Ingrese un codigo para eliminar");
        }
        return cajaDao.eliminarPorCodigo(codigo.trim());
    }
    public void validarCajaComun(CajaNormal caja){
        if (caja == null){
            throw new IllegalArgumentException("La caja no puede ser nula");
        }
        if (caja.getCodigo() == null || caja.getCodigo().isBlank()){
            throw new IllegalArgumentException("El codigo de la caja es obligatorio");
        }
        if (caja.getPrecioBase() <= 0){
            throw new IllegalArgumentException("El precio base debe ser mayor que 0");
        }
        if (caja.getNivelMaduracion() == null || caja.getNivelMaduracion().isBlank()){
            throw new IllegalArgumentException("El nivel de maduracion es obligatorio");
        }
        if (caja.getCliente() == null || caja.getCliente().getId() <= 0){
            throw new IllegalArgumentException("Debes asociar un cliente valido");
        }
    }
}
