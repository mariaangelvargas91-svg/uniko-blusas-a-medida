package com.uniko.dao;

import com.uniko.modelo.Pedido;
import com.uniko.util.HibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos de la entidad Pedido usando Hibernate (Session y Transaction).
 */
public class PedidoDAO {

    /** Inserta un nuevo pedido (el objeto pasa de transitorio a persistente). */
    public boolean insertarPedido(Pedido pedido) {
        Transaction transaccion = null;
        try (Session sesion = HibernateUtil.getSessionFactory().openSession()) {
            transaccion = sesion.beginTransaction();
            sesion.persist(pedido);
            transaccion.commit();
            return true;
        } catch (Exception e) {
            revertir(transaccion);
            System.out.println("Error al insertar pedido: " + e.getMessage());
            return false;
        }
    }

    /** Consulta todos los pedidos, del más reciente al más antiguo. */
    public List<Pedido> consultarPedidos() {
        try (Session sesion = HibernateUtil.getSessionFactory().openSession()) {
            return sesion.createQuery(
                            "FROM Pedido ORDER BY fechaPedido DESC, idPedido DESC", Pedido.class)
                    .list();
        } catch (Exception e) {
            System.out.println("Error al consultar pedidos: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /** Consulta un pedido por su identificador; retorna null si no existe. */
    public Pedido consultarPedidoPorId(int idPedido) {
        try (Session sesion = HibernateUtil.getSessionFactory().openSession()) {
            return sesion.get(Pedido.class, idPedido);
        } catch (Exception e) {
            System.out.println("Error al consultar pedido por id: " + e.getMessage());
            return null;
        }
    }

    /** Actualiza los datos de un pedido existente (objeto independiente). */
    public boolean actualizarPedido(Pedido pedido) {
        Transaction transaccion = null;
        try (Session sesion = HibernateUtil.getSessionFactory().openSession()) {
            transaccion = sesion.beginTransaction();
            sesion.merge(pedido);
            transaccion.commit();
            return true;
        } catch (Exception e) {
            revertir(transaccion);
            System.out.println("Error al actualizar pedido: " + e.getMessage());
            return false;
        }
    }

    /** Elimina un pedido por su identificador. Retorna false si no existe. */
    public boolean eliminarPedido(int idPedido) {
        Transaction transaccion = null;
        try (Session sesion = HibernateUtil.getSessionFactory().openSession()) {
            transaccion = sesion.beginTransaction();
            Pedido pedido = sesion.get(Pedido.class, idPedido);
            if (pedido == null) {
                transaccion.rollback();
                return false;
            }
            sesion.remove(pedido);
            transaccion.commit();
            return true;
        } catch (Exception e) {
            revertir(transaccion);
            System.out.println("Error al eliminar pedido: " + e.getMessage());
            return false;
        }
    }

    /** Revierte la transacción si todavía está activa. */
    private void revertir(Transaction transaccion) {
        if (transaccion != null && transaccion.isActive()) {
            transaccion.rollback();
        }
    }
}