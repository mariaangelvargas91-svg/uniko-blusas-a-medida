package com.uniko.dao;

import com.uniko.modelo.Cliente;
import com.uniko.util.HibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos de la entidad Cliente usando Hibernate (Session y Transaction).
 */
public class ClienteDAO {

    /** Inserta un nuevo cliente (el objeto pasa de transitorio a persistente). */
    public boolean insertarCliente(Cliente cliente) {
        Transaction transaccion = null;
        try (Session sesion = HibernateUtil.getSessionFactory().openSession()) {
            transaccion = sesion.beginTransaction();
            sesion.persist(cliente);
            transaccion.commit();
            return true;
        } catch (Exception e) {
            revertir(transaccion);
            System.out.println("Error al insertar: " + e.getMessage());
            return false;
        }
    }

    /** Consulta todos los clientes. */
    public List<Cliente> consultarClientes() {
        try (Session sesion = HibernateUtil.getSessionFactory().openSession()) {
            return sesion.createQuery("FROM Cliente ORDER BY idCliente", Cliente.class).list();
        } catch (Exception e) {
            System.out.println("Error al consultar: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /** Busca clientes cuyo nombre o apellido contenga el texto indicado. */
    public List<Cliente> buscarClientes(String texto) {
        String hql = "FROM Cliente WHERE lower(nombre) LIKE :texto "
                + "OR lower(apellido) LIKE :texto ORDER BY idCliente";
        try (Session sesion = HibernateUtil.getSessionFactory().openSession()) {
            return sesion.createQuery(hql, Cliente.class)
                    .setParameter("texto", "%" + texto.toLowerCase() + "%")
                    .list();
        } catch (Exception e) {
            System.out.println("Error al buscar: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /** Consulta un cliente por su identificador; retorna null si no existe. */
    public Cliente consultarClientePorId(int idCliente) {
        try (Session sesion = HibernateUtil.getSessionFactory().openSession()) {
            return sesion.get(Cliente.class, idCliente);
        } catch (Exception e) {
            System.out.println("Error al consultar por id: " + e.getMessage());
            return null;
        }
    }

    /** Actualiza los datos y medidas de un cliente existente (objeto independiente). */
    public boolean actualizarCliente(Cliente cliente) {
        Transaction transaccion = null;
        try (Session sesion = HibernateUtil.getSessionFactory().openSession()) {
            transaccion = sesion.beginTransaction();
            sesion.merge(cliente);
            transaccion.commit();
            return true;
        } catch (Exception e) {
            revertir(transaccion);
            System.out.println("Error al actualizar: " + e.getMessage());
            return false;
        }
    }

    /** Elimina un cliente por su identificador. Retorna false si no existe. */
    public boolean eliminarCliente(int idCliente) {
        Transaction transaccion = null;
        try (Session sesion = HibernateUtil.getSessionFactory().openSession()) {
            transaccion = sesion.beginTransaction();
            Cliente cliente = sesion.get(Cliente.class, idCliente);
            if (cliente == null) {
                transaccion.rollback();
                return false;
            }
            sesion.remove(cliente);
            transaccion.commit();
            return true;
        } catch (Exception e) {
            revertir(transaccion);
            System.out.println("Error al eliminar: " + e.getMessage());
            return false;
        }
    }

    private void revertir(Transaction transaccion) {
        if (transaccion != null && transaccion.isActive()) {
            transaccion.rollback();
        }
    }
}
