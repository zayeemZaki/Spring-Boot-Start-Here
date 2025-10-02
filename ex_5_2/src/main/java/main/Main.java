package main;

import config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import services.CommentService;
import services.UberService;

public class Main {
    public static void main(String[] args) {
        var c = new AnnotationConfigApplicationContext(
                ProjectConfig.class);

        var s1 = c.getBean(CommentService.class);
        var s2 = c.getBean(UberService.class);

        System.out.println(
                s1.getCommentRepository() == s2.getCommentRepository()
        );
    }
}
