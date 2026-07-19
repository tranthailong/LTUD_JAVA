package vn.edu.gdu.student.lap2.bai1.services;

import vn.edu.gdu.student.lap2.bai1.model.Comment;
import vn.edu.gdu.student.lap2.bai1.proxies.CommentNotificationProxy;
import vn.edu.gdu.student.lap2.bai1.repositories.CommentRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class CommentService {

    private final CommentRepository repository;
    private final CommentNotificationProxy proxy;

    public CommentService(
            @Qualifier("dbCommentRepository") CommentRepository repository,
            CommentNotificationProxy proxy) {

        this.repository = repository;
        this.proxy = proxy;
    }

    public void publishComment(Comment comment) {

        repository.storeComment(comment);
        proxy.sendNotification(comment);

    }
}