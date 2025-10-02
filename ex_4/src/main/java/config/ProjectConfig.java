package config;

import main.Parrot;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProjectConfig {

    @Bean(name = "Miki")
    Parrot parrot1() {
        Parrot p = new Parrot();
        p.setName("Miki");
        return p;
    }

    @Bean (name = "Chiki")
    Parrot parrot2() {
        Parrot p = new Parrot();
        p.setName("Chiki");
        return p;
    }

    @Bean (name = "Pinky")
    Parrot parrot3() {
        Parrot p = new Parrot();
        p.setName("Pinky");
        return p;
    }
}
