package com.george.listener;

import com.george.util.DatabaseInitializer;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class AppContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("AppContextListener: Initializing database...");
        try {
            DatabaseInitializer.initialize();
            System.out.println("AppContextListener: Database initialized successfully.");
        } catch (Throwable e) {
            System.err.println("AppContextListener: Failed to initialize database.");
            e.printStackTrace();
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        // Cleanup if necessary
    }
}
