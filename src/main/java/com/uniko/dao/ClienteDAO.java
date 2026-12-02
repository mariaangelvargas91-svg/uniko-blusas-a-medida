package com.uniko.dao;

import com.uniko.conexion.ConexionBD;
import com.uniko.modelo.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos de la tabla cliente (operaciones CRUD con JDBC).
 */
public class ClienteDAO {

    /** Inserta un nuevo cliente. */
    public boolean insertarCliente(Cliente cliente) {
        String sql = "INSERT INTO cliente (nombre, apellido, telefono, correo, busto, cintura, "
                + "cadera, largo_blusa, ancho_hombro, largo_manga) VALUES (?,?,?,?,?,?,?,?,?,?)";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            asignarParametros(ps, cliente);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar: " + e.getMessage());
            return false;
        }
    }

    /** Consulta todos los clientes. */
    public List<Cliente> consultarClientes() {
        List<Cliente> listaClientes = new ArrayList<>();
        String sql = "SELECT * FROM cliente";
        try (Connection con = ConexionBD.obtenerConexion();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                listaClientes.add(convertirFila(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar: " + e.getMessage());
        }
        return listaClientes;
    }

    /** Consulta un cliente por su identificador; retorna null si no existe. */
    public Cliente consultarClientePorId(int idCliente) {
        String sql = "SELECT * FROM cliente WHERE id_cliente=?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return convertirFila(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar por id: " + e.getMessage());
        }
        return null;
    }

    /** Actualiza los datos y medidas de un cliente existente. */
    public boolean actualizarCliente(Cliente cliente) {
        String sql = "UPDATE cliente SET nombre=?, apellido=?, telefono=?, correo=?, busto=?, "
                + "cintura=?, cadera=?, largo_blusa=?, ancho_hombro=?, largo_manga=? WHERE id_cliente=?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            asignarParametros(ps, cliente);
            ps.setInt(11, cliente.getIdCliente());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar: " + e.getMessage());
            return false;
        }
    }

    /** Elimina un cliente por su identificador. */
    public boolean eliminarCliente(int idCliente) {
        String sql = "DELETE FROM cliente WHERE id_cliente=?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
            return false;
        }
    }

    private void asignarParametros(PreparedStatement ps, Cliente cliente) throws SQLException {
        ps.setString(1, cliente.getNombre());
        ps.setString(2, cliente.getApellido());
        ps.setString(3, cliente.getTelefono());
        ps.setString(4, cliente.getCorreo());
        ps.setDouble(5, cliente.getBusto());
        ps.setDouble(6, cliente.getCintura());
        ps.setDouble(7, cliente.getCadera());
        ps.setDouble(8, cliente.getLargoBlusa());
        ps.setDouble(9, cliente.getAnchoHombro());
        ps.setDouble(10, cliente.getLargoManga());
    }

    private Cliente convertirFila(ResultSet rs) throws SQLException {
        Cliente cliente = new Cliente();
        cliente.setIdCliente(rs.getInt("id_cliente"));
        cliente.setNombre(rs.getString("nombre"));
        cliente.setApellido(rs.getString("apellido"));
        cliente.setTelefono(rs.getString("telefono"));
        cliente.setCorreo(rs.getString("correo"));
        cliente.setBusto(rs.getDouble("busto"));
        cliente.setCintura(rs.getDouble("cintura"));
        cliente.setCadera(rs.getDouble("cadera"));
        cliente.setLargoBlusa(rs.getDouble("largo_blusa"));
        cliente.setAnchoHombro(rs.getDouble("ancho_hombro"));
        cliente.setLargoManga(rs.getDouble("largo_manga"));
        return cliente;
    }
}
