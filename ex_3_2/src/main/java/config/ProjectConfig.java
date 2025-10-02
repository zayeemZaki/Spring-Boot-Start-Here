package config;

import main.Parrot;
import main.Person;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProjectConfig {

    @Bean
    Parrot parrot() {
        Parrot p = new Parrot();
        p.setName("Kuku");
        return p;
    }

    @Bean
    Person person() {
        Person p = new Person();
        p.setName("Ruku");
        p.setParrot(parrot());
        return p;
    }
}
