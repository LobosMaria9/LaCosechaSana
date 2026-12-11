package dao;

import config.ConexionBD;
import model.CajaNavidenia;
import model.CajaNormal;
import model.CajaTropical;
import model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CajaDao {
    // La clase DAO es para insertar y consultar registros de la tabla Caja en MySQL y mapearlos al modelo.
    public boolean insertarCajaNavidena(CajaNavidenia caja, String empaqueFestivo, double recargoFestivo) {
        String sql = """
                INSERT TO Caja (
                codigo, precio_base, nivel_maduracion, envase_retornable, 
                tipo_caja, empaque_festivo, recargo_festivo, pais_origen,
                requiere_refrigeracion, cliente_id
                ) VALUES (?, ?, ?, ?, 'NADENIA', ?, ?, NULL, NULL, ?)
                """;

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, caja.getCodigo());
            stmt.setDouble(2, caja.getPrecioBase());
            stmt.setString(3, caja.getNivelMaduracion());
            stmt.setBoolean(4, caja.isEnvaseRetornable());
            stmt.setString(5, empaqueFestivo);
            stmt.setDouble(6, recargoFestivo);
            stmt.setInt(7, caja.getCliente().getId()); //Aqui se ajusta si la clase cliente usa otro getter de ID

            return stmt.executeUpdate() > 0;
        }catch (SQLException e){
            System.out.println("Error al insertar caja navideña: " + e.getMessage());
            return false;
        }
    }
    public List<CajaNormal> listarCajas(){
        List<CajaNormal> lista = new ArrayList<>();
        String sql = "SELECT * FROM Caja";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String tipo = rs.getString("tipo_caja");
                CajaNormal caja = null;

                if ("NAVIDENIA".equalsIgnoreCase(tipo)) {
                    CajaNavidenia navidena = new CajaNavidenia();
                    // Aquí asignas campos propios de CajaNavidena si aplican
                    caja = navidena;
                } else if ("TROPICAL".equalsIgnoreCase(tipo)) {
                    CajaTropical tropical = new CajaTropical();
                    // Aquí asignas campos propios de CajaTropical si aplican
                    caja = tropical;
                }
                if (caja  != null){
                    caja.setCodigo(rs.getString("codigo"));
                    caja.setPrecioBase(rs.getDouble("precio_base"));
                    caja.setNivelMaduracion(rs.getString("nivel_maduracion"));
                    caja.setEnvaseRetornable(rs.getBoolean("envase_retornable"));

                    Cliente cliente = new Cliente();
                    cliente.setId(rs.getInt("cliente_id")); // Aqui se ajusta si la clase cliente utilza otro setter
                    caja.setCliente(cliente);

                    lista.add(caja);
                }
            }
        }catch (SQLException e){
            System.out.println("Error al listar cajas: " + e.getMessage());
        }
        return lista;
    }
}
