package main;

import config.projectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import services.CommentService;
import services.UberService;

public class Main {
    public static void main(String[] args) {
        var c = new AnnotationConfigApplicationContext(projectConfig.class);

        CommentService s1 = c.getBean(CommentService.class);
        UberService s2 = c.getBean(UberService.class);

        System.out.println(s1.getCommentRepository() == s2.getCommentRepository());
    }
}
