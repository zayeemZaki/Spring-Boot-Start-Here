package main;

import config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import services.CommentService;

public class Main {
    public static void main(String[] args) {
        var c = new AnnotationConfigApplicationContext(ProjectConfig.class);

        CommentService s1 = c.getBean(CommentService.class);
        CommentService s2 = c.getBean(CommentService.class);

        System.out.println(s1 == s2);
    }
}
