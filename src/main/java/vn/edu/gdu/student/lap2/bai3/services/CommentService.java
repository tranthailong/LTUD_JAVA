package vn.edu.gdu.student.lap2.bai3.services;

import vn.edu.gdu.student.lap2.bai3.model.Comment;
import vn.edu.gdu.student.lap2.bai3.proxies.CommentNotificationProxy;
import vn.edu.gdu.student.lap2.bai3.repositories.CommentRepository;

public class CommentService {

    private final CommentRepository repository;
    private final CommentNotificationProxy proxy;

    public CommentService(
            CommentRepository repository,
            CommentNotificationProxy proxy) {

        this.repository = repository;
        this.proxy = proxy;
    }

    public void publishComment(Comment comment) {

        repository.storeComment(comment);

        proxy.sendNotification(comment);

    }

}