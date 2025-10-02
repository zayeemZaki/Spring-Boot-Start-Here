package beans;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Person {
    private String name = "Mike";
    private final Parrot parrot;

//    public Person(Parrot parrot2) {
//        this.parrot = parrot2;
//    }

    public Person(@Qualifier("parrot2") Parrot parrot) {
        this.parrot = parrot;
    }


    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Parrot getParrot() {
        return parrot;
    }

}
