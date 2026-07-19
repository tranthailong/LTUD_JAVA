package vn.edu.gdu.student.lap2.bai2.services;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import vn.edu.gdu.student.lap2.bai2.model.Comment;
import vn.edu.gdu.student.lap2.bai2.proxies.CommentNotificationProxy;
import vn.edu.gdu.student.lap2.bai2.repositories.CommentRepository;
import org.springframework.context.annotation.Scope;
import org.springframework.beans.factory.config.BeanDefinition;

@Service
@Scope(BeanDefinition.SCOPE_PROTOTYPE) // bỏ scope là true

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
