package be.kdg.prog5.prog5project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@EnableMethodSecurity
@SpringBootApplication
public class Prog5ProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(Prog5ProjectApplication.class, args);
    }

}
