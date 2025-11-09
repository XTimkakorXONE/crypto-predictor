package com.backend.context;

import com.backend.util.di.CustomDiContainer;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class CustomAppContext implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        CustomDiContainer container = new CustomDiContainer("com.backend");
        ServletContext context = sce.getServletContext();
        context.setAttribute("container", container);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        ServletContextListener.super.contextDestroyed(sce);
    }
}
