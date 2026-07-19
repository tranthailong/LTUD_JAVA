package vn.edu.gdu.student.lap2.bai3.proxies;

import vn.edu.gdu.student.lap2.bai3.model.Comment;

public class EmailNotificationProxy
        implements CommentNotificationProxy {

    @Override
    public void sendNotification(Comment comment) {

        System.out.println("[EMAIL]");
        System.out.println(comment);

    }
}
