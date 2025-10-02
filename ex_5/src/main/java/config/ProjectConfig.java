package config;

import main.Parrot;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class ProjectConfig {

    @Bean
    Parrot parrot1() {
        Parrot p = new Parrot();
        p.setName("Miki Mouse");
        return p;
    }

    @Bean
    Parrot parrot2() {
        Parrot p = new Parrot();
        p.setName("Hicki Ditchki");
        return p;
    }

    @Bean
    @Primary
    Parrot parrot3() {
        Parrot p = new Parrot();
        p.setName("Ilaichi");
        return p;
    }
}
