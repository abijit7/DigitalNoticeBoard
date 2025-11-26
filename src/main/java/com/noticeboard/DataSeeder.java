package com.noticeboard;
import com.noticeboard.model.User;
import com.noticeboard.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {
    private final UserRepository userRepo;
    public DataSeeder(UserRepository userRepo) { this.userRepo = userRepo; }

    @Override
    public void run(String... args) throws Exception {
        if(userRepo.findByEmail("admin@school.com") == null) {
            User admin = new User();
            admin.setEmail("admin@school.com");
            admin.setPassword("admin123");
            admin.setRole("ADMIN");
            userRepo.save(admin);
            System.out.println(">>> ADMIN CREATED: admin@school.com / admin123");
        }
    }
}