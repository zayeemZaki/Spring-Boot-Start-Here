package beans;

import org.springframework.stereotype.Component;

@Component
public class Parrot {
    private String name = "Kiki";

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String toString() {
        return "Parrot : " + name;
    }

}
