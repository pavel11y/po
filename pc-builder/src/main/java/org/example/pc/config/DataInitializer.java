package org.example.pc.config;

import org.example.pc.model.RoleEnum;
import org.example.pc.model.UserModel;
import org.example.pc.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder encoder;

    @Override
    public void run(String... args) {
        create("admin", "admin123", Set.of(RoleEnum.ADMIN, RoleEnum.MANAGER));
        create("manager", "manager123", Set.of(RoleEnum.MANAGER));
        create("user", "user123", Set.of(RoleEnum.USER));
        create("stock", "stock123", Set.of(RoleEnum.STOCK_KEEPER));
    }

    private void create(String username, String pwd, Set<RoleEnum> roles) {
        if (userRepository.findByUsername(username).isEmpty()) {
            UserModel u = new UserModel();
            u.setUsername(username);
            u.setPassword(encoder.encode(pwd));
            u.setEmail(username + "@pc.ru");
            u.setRoles(roles);
            u.setActive(true);
            userRepository.save(u);
        }
    }
}