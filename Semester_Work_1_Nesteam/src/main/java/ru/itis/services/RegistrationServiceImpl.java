package ru.itis.services;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import ru.itis.DB.interfaceRepository.UserRepository;
import ru.itis.DB.dto.RegistrationForm;
import ru.itis.models.User;

import java.sql.SQLException;
import java.util.List;

public class RegistrationServiceImpl implements RegistrationService {

    private PasswordEncoder passwordEncoder;
    private UserRepository userRepository;

    public RegistrationServiceImpl(UserRepository userRepository){
        this.passwordEncoder = new BCryptPasswordEncoder();
        this.userRepository = userRepository;
    }
    @Override
    public boolean registration(RegistrationForm form) throws SQLException {

        User user = User.builder()
                .login(form.getLogin())
                .email(form.getEmail())
                .hashPassword(passwordEncoder.encode(form.getHashPassword()))
                .build();

        return userRepository.save(user);
    }

    @Override
    public List<User> getAll() throws SQLException {
        return userRepository.findAll();
    }
}
