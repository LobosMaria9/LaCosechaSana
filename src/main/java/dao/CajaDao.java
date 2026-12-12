package dao;

import config.ConexionBD;
import model.CajaBasica;
import model.CajaNavidenia;
import model.CajaNormal;
import model.CajaTropical;
import model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class CajaDao {

    public boolean insertarCajaNavidena(CajaNavidenia caja, String empaqueFestivo, double recargoFestivo) {
        if (caja == null || caja.getCliente() == null) {
            throw new IllegalArgumentException("La caja y su cliente son obligatorios.");
        }

        String sql = """
                INSERT INTO Caja (
                    codigo, precio_base, nivel_maduracion, envase_retornable,
                    tipo_caja, empaque_festivo, recargo_festivo, pais_origen,
                    requiere_refrigeracion, cliente_id
                ) VALUES (?, ?, ?, ?, 'NAVIDENIA', ?, ?, NULL, NULL, ?)
                """;

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, caja.getCodigo());
            stmt.setDouble(2, caja.getPrecioBase());
            stmt.setString(3, caja.getNivelMaduracion());
            stmt.setBoolean(4, caja.isEnvaseRetornable());
            stmt.setString(5, empaqueFestivo);
            stmt.setDouble(6, recargoFestivo);
            stmt.setInt(7, caja.getCliente().getId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar caja navideña: " + e.getMessage());
            return false;
        }
    }

    public boolean insertarCajaTropical(CajaTropical caja) {
        if (caja == null || caja.getCliente() == null) {
            throw new IllegalArgumentException("La caja tropical y su cliente son obligatorios.");
        }

        String sql = """
                INSERT INTO Caja (
                    codigo, precio_base, nivel_maduracion, envase_retornable,
                    tipo_caja, empaque_festivo, recargo_festivo, pais_origen,
                    requiere_refrigeracion, cliente_id
                ) VALUES (?, ?, ?, ?, 'TROPICAL', NULL, NULL, ?, ?, ?)
                """;

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, caja.getCodigo());
            stmt.setDouble(2, caja.getPrecioBase());
            stmt.setString(3, caja.getNivelMaduracion());
            stmt.setBoolean(4, caja.isEnvaseRetornable());
            stmt.setString(5, caja.getPaisOrigen());
            stmt.setBoolean(6, caja.isRequiereRefrigeracion());
            stmt.setInt(7, caja.getCliente().getId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar caja tropical: " + e.getMessage());
            return false;
        }
    }

    public boolean insertarCajaNormal(CajaBasica caja) {
        if (caja == null || caja.getCliente() == null) {
            throw new IllegalArgumentException("La caja normal y su cliente son obligatorios.");
        }

        String sql = """
                INSERT INTO Caja (
                    codigo, precio_base, nivel_maduracion, envase_retornable,
                    tipo_caja, empaque_festivo, recargo_festivo, pais_origen,
                    requiere_refrigeracion, cliente_id
                ) VALUES (?, ?, ?, ?, 'NORMAL', NULL, NULL, NULL, NULL, ?)
                """;

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, caja.getCodigo());
            stmt.setDouble(2, caja.getPrecioBase());
            stmt.setString(3, caja.getNivelMaduracion());
            stmt.setBoolean(4, caja.isEnvaseRetornable());
            stmt.setInt(5, caja.getCliente().getId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar caja normal: " + e.getMessage());
            return false;
        }
    }

    public List<CajaNormal> listarCajas() {
        List<CajaNormal> lista = new ArrayList<>();
        String sql = "SELECT * FROM Caja";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                CajaNormal caja = mapearCaja(rs);
                if (caja != null) {
                    lista.add(caja);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al listar cajas: " + e.getMessage());
        }
        return lista;
    }

    public CajaNormal buscarPorCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código no puede estar vacío.");
        }

        String sql = "SELECT * FROM Caja WHERE codigo = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, codigo.trim());

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearCaja(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar caja por código: " + e.getMessage());
        }
        return null;
    }

    public boolean eliminarPorCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código no puede estar vacío.");
        }

        String sql = "DELETE FROM Caja WHERE codigo = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, codigo.trim());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar caja: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizarCaja(CajaNormal caja) {
        if (caja == null || caja.getCodigo() == null || caja.getCodigo().isBlank()) {
            throw new IllegalArgumentException("La caja y su código son obligatorios para actualizar.");
        }
        if (caja.getCliente() == null || caja.getCliente().getId() <= 0) {
            throw new IllegalArgumentException("Debe asociar un cliente válido.");
        }

        String sql = """
                UPDATE Caja SET
                    precio_base = ?,
                    nivel_maduracion = ?,
                    envase_retornable = ?,
                    empaque_festivo = ?,
                    recargo_festivo = ?,
                    pais_origen = ?,
                    requiere_refrigeracion = ?,
                    cliente_id = ?
                WHERE codigo = ?
                """;

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, caja.getPrecioBase());
            stmt.setString(2, caja.getNivelMaduracion());
            stmt.setBoolean(3, caja.isEnvaseRetornable());

            if (caja instanceof CajaNavidenia navidena) {
                stmt.setString(4, navidena.getEmpaqueFestivo());
                stmt.setDouble(5, navidena.getRecargoFestivo());
                stmt.setNull(6, Types.VARCHAR);
                stmt.setNull(7, Types.BOOLEAN);
            } else if (caja instanceof CajaTropical tropical) {
                stmt.setNull(4, Types.VARCHAR);
                stmt.setNull(5, Types.DOUBLE);
                stmt.setString(6, tropical.getPaisOrigen());
                stmt.setBoolean(7, tropical.isRequiereRefrigeracion());
            } else {
                stmt.setNull(4, Types.VARCHAR);
                stmt.setNull(5, Types.DOUBLE);
                stmt.setNull(6, Types.VARCHAR);
                stmt.setNull(7, Types.BOOLEAN);
            }

            stmt.setInt(8, caja.getCliente().getId());
            stmt.setString(9, caja.getCodigo().trim());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar caja: " + e.getMessage());
            return false;
        }
    }

    private CajaNormal mapearCaja(ResultSet rs) throws SQLException {
        String tipo = rs.getString("tipo_caja");
        CajaNormal caja = null;

        if ("NAVIDENIA".equalsIgnoreCase(tipo)) {
            CajaNavidenia navidena = new CajaNavidenia();
            navidena.setEmpaqueFestivo(rs.getString("empaque_festivo"));
            navidena.setRecargoFestivo(rs.getDouble("recargo_festivo"));
            caja = navidena;
        } else if ("TROPICAL".equalsIgnoreCase(tipo)) {
            CajaTropical tropical = new CajaTropical();
            tropical.setPaisOrigen(rs.getString("pais_origen"));
            tropical.setRequiereRefrigeracion(rs.getBoolean("requiere_refrigeracion"));
            caja = tropical;
        } else if ("NORMAL".equalsIgnoreCase(tipo)) {
            caja = new CajaBasica();
        }

        if (caja != null) {
            caja.setCodigo(rs.getString("codigo"));
            caja.setPrecioBase(rs.getDouble("precio_base"));
            caja.setNivelMaduracion(rs.getString("nivel_maduracion"));
            caja.setEnvaseRetornable(rs.getBoolean("envase_retornable"));

            Cliente cliente = new Cliente();
            cliente.setId(rs.getInt("cliente_id"));
            caja.setCliente(cliente);
        }
        return caja;
    }
}