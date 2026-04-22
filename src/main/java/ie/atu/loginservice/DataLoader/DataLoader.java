package ie.atu.loginservice.DataLoader;

import ie.atu.loginservice.model.User;
import ie.atu.loginservice.repository.UserRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(UserRepo userRepo) {
        return args -> {
            if (userRepo.count() > 0) {
                return;
            }

            User user1 = new User();
            user1.setUsername("rons");
            user1.setPassword("1234");
            userRepo.save(user1);

            User user2 = new User();
            user2.setUsername("david");
            user2.setPassword("4321");
            userRepo.save(user2);

            User user3 = new User();
            user3.setUsername("james");
            user3.setPassword("donkey");
            userRepo.save(user3);

            System.out.println("Dummy user data loaded.");
        };
    }
}
