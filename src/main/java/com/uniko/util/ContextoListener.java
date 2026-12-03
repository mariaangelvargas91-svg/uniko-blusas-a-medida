package com.uniko.util;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

/**
 * Abre Hibernate al iniciar la aplicación web y lo cierra al detenerla.
 */
@WebListener
public class ContextoListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent evento) {
        HibernateUtil.getSessionFactory();
        System.out.println("Uniko: Hibernate iniciado correctamente.");
    }

    @Override
    public void contextDestroyed(ServletContextEvent evento) {
        HibernateUtil.cerrar();
        System.out.println("Uniko: Hibernate cerrado.");
    }
}
