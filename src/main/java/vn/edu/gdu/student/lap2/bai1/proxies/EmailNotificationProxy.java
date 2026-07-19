package vn.edu.gdu.student.lap2.bai1.proxies;

import vn.edu.gdu.student.lap2.bai1.model.Comment;
import org.springframework.stereotype.Component;

@Component
public class EmailNotificationProxy implements CommentNotificationProxy {

    @Override
    public void sendNotification(Comment comment) {

        System.out.println("[EMAIL] Notification sent");
        System.out.println(comment);

    }
}