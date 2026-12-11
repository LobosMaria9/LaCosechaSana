package config;

import java.sql.Connection;

//Esto es para que la clase PruebaConexion se relacion con la claseDao
import dao.CajaDao;
import model.CajaNormal;
import java.sql.Connection;
import java.util.List;

public class PruebaConexion {
    //Clase temporal para comprobar que ConexionBD abre bien y la comunicacion con la BD: La_Cosecha_Sana
    public static void main(String[] args){
        //Este codigo debe abrir la conexion y cierra automaticamente al termninar el bloque
        try (Connection conn = ConexionBD.obtenerConexion()){
            System.out.println("Conexion exitosa a La_Cosecha_Sana");

            //He agregado este bloque de codigo para probar el listarcajas de la clasedao
            CajaDao cajaDao = new CajaDao();
            List<CajaNormal> cajas = cajaDao.listarCajas();
            System.out.println("Cajas encontradas en BD: " + cajas.size());
            for (CajaNormal c : cajas){
                System.out.println(c.getCodigo() + " - " + c.getNivelMaduracion());
            }

        }catch (Exception e){
            System.out.println("Error al conectar: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
