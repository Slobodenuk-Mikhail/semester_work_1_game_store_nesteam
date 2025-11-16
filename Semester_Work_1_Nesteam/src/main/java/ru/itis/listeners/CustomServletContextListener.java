package ru.itis.listeners;

import org.springframework.jdbc.datasource.DriverManagerDataSource;
import ru.itis.DB.implementationRepository.*;
import ru.itis.DB.interfaceRepository.*;
import ru.itis.services.*;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class CustomServletContextListener implements ServletContextListener {

    private static final String DB_USERNAME = "postgres";
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/DB_Semester_work_1_Nesteam";
    private static final String DB_PASSWORD = System.getenv("DB_PASSWORD");
    private static final String DB_DRIVER = "org.postgresql.Driver";

    @Override
    public void contextInitialized(ServletContextEvent servletContextEvent) {

        ServletContext servletContext = servletContextEvent.getServletContext();

        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName(DB_DRIVER);
        dataSource.setUrl(DB_URL);
        dataSource.setUsername(DB_USERNAME);
        dataSource.setPassword(DB_PASSWORD);

        UserRepository userRepository = new UserRepositoryJdbcImpl(dataSource);
        RegistrationService registrationService = new RegistrationServiceImpl(userRepository);
        GameRepository gameRepository = new GameRepositoryJdbcImpl(dataSource);
        GameService gameService = new GameServiceImpl(gameRepository);
        FeedbackRepository feedbackRepository = new FeedbackRepositoryJdbcImpl(dataSource);
        AchievementRepository achievementRepository = new AchievementRepositoryJdbcImpl(dataSource);
        FilesRepository filesRepository = new FilesRepositoryImpl(dataSource);
        FilesService filesService = new FilesServiceImpl(filesRepository);
        PurchaseRepository purchaseRepository = new PurchaseRepositoryImpl(dataSource);

        servletContext.setAttribute("userRepository", userRepository);
        servletContext.setAttribute("registrationService", registrationService);
        servletContext.setAttribute("gameRepository", gameRepository);
        servletContext.setAttribute("gameService", gameService);
        servletContext.setAttribute("feedbackRepository", feedbackRepository);
        servletContext.setAttribute("achievementRepository", achievementRepository);
        servletContext.setAttribute("filesService", filesService);
        servletContext.setAttribute("purchaseRepository", purchaseRepository);

    }

    @Override
    public void contextDestroyed(ServletContextEvent servletContextEvent) {

    }
}
