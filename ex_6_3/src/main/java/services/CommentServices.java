package services;

import model.Comment;
import org.springframework.stereotype.Service;

import java.util.logging.Logger;

@Service
public class CommentServices {

    private Logger logger = Logger.getLogger(CommentServices.class.getName());

    public String publishComment(Comment comment) {
        logger.info("Publishing commment : " + comment.getText());
        return "SUCCESS";
    }
}
