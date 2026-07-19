package vn.edu.gdu.student.lap2.bai3.config;
import vn.edu.gdu.student.lap2.bai3.proxies.CommentNotificationProxy;
import vn.edu.gdu.student.lap2.bai3.proxies.EmailNotificationProxy;
import vn.edu.gdu.student.lap2.bai3.repositories.CommentRepository;
import vn.edu.gdu.student.lap2.bai3.repositories.DBCommentRepository;
import vn.edu.gdu.student.lap2.bai3.services.CommentService;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public CommentRepository commentRepository() {

        return new DBCommentRepository();

    }

    @Bean
    public CommentNotificationProxy notificationProxy() {

        return new EmailNotificationProxy();

    }

    @Bean
    public CommentService commentService() {

        return new CommentService(
                commentRepository(),
                notificationProxy()
        );

    }

}