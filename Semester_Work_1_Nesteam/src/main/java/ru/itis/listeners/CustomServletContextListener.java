package ru.itis.listeners;

import org.springframework.jdbc.datasource.DriverManagerDataSource;
import ru.itis.DB.implementationRepository.AchievementRepositoryJdbcImpl;
import ru.itis.DB.implementationRepository.FeedbackRepositoryJdbcImpl;
import ru.itis.DB.implementationRepository.GameRepositoryJdbcImpl;
import ru.itis.DB.implementationRepository.UserRepositoryJdbcImpl;
import ru.itis.DB.interfaceRepository.*;
import ru.itis.services.GameService;
import ru.itis.services.GameServiceImpl;
import ru.itis.services.RegistrationService;
import ru.itis.services.RegistrationServiceImpl;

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

        servletContext.setAttribute("userRepository", userRepository);
        servletContext.setAttribute("registrationService", registrationService);
        servletContext.setAttribute("gameRepository", gameRepository);
        servletContext.setAttribute("gameService", gameService);
        servletContext.setAttribute("feedbackRepository", feedbackRepository);
        servletContext.setAttribute("achievementRepository", achievementRepository);

    }

    @Override
    public void contextDestroyed(ServletContextEvent servletContextEvent) {

    }
}
