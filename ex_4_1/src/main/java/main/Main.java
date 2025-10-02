package main;

import config.ProjectConfiguration;
import model.Comment;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import repositories.DBCommentRepository;
import proxies.EmailCommentNotificationProxy;
import services.CommentService;

public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ProjectConfiguration.class);

        CommentService commentService = context.getBean(CommentService.class);

        var comment = new Comment();
        comment.setText("DEMO TEXT");
        comment.setAuthor("ZAYEEM");

        commentService.publishComment(comment);
    }
}
