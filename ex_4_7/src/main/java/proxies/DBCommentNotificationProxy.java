package proxies;

import model.Comment;
import org.springframework.stereotype.Component;

@Component
public class DBCommentNotificationProxy implements CommentNotificationProxy{

    @Override
    public void sendComment(Comment comment) {
        System.out.println("Sending comment : " + comment.getText());
    }
}
