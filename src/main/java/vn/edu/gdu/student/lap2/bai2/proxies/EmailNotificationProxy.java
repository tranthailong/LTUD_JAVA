package vn.edu.gdu.student.lap2.bai2.proxies;
import org.springframework.stereotype.Component;
import vn.edu.gdu.student.lap2.bai2.model.Comment;

@Component
public class EmailNotificationProxy implements CommentNotificationProxy {

    @Override
    public void sendNotification(Comment comment) {

        System.out.println("[EMAIL] Notification sent");
        System.out.println(comment);

    }
}
