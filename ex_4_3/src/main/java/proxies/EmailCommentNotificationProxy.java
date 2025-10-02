package proxies;

import model.Comment;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

@Component
public class EmailCommentNotificationProxy implements CommentNotificationProxy {

    public void sendComment(Comment comment) {
        System.out.println("Sending comment : " + comment.getText() + "by author : " + comment.getAuthor() );
    }
}
