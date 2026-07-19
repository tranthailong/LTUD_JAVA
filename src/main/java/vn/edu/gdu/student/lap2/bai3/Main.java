package vn.edu.gdu.student.lap2.bai3;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import vn.edu.gdu.student.lap2.bai3.config.AppConfig;
import vn.edu.gdu.student.lap2.bai3.model.Comment;
import vn.edu.gdu.student.lap2.bai3.services.CommentService;

public class Main {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        CommentService service =
                context.getBean(CommentService.class);

        Comment comment =
                new Comment("Thai Long", "Hello Spring Bean");

        service.publishComment(comment);

        context.close();

    }

}