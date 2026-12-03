package com.uniko.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * Crea y entrega la única SessionFactory de la aplicación a partir de hibernate.cfg.xml.
 */
public class HibernateUtil {

    private static final SessionFactory SESSION_FACTORY = construirSessionFactory();

    private HibernateUtil() { }

    private static SessionFactory construirSessionFactory() {
        try {
            return new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        } catch (Exception e) {
            System.out.println("Error al crear la SessionFactory: " + e.getMessage());
            throw new ExceptionInInitializerError(e);
        }
    }

    /** Retorna la SessionFactory compartida por toda la aplicación. */
    public static SessionFactory getSessionFactory() {
        return SESSION_FACTORY;
    }

    /** Cierra la SessionFactory al detener la aplicación. */
    public static void cerrar() {
        if (SESSION_FACTORY != null && !SESSION_FACTORY.isClosed()) {
            SESSION_FACTORY.close();
        }
    }
}
