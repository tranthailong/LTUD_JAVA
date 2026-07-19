package vn.edu.gdu.student.lap2.bai1.repositories;

import vn.edu.gdu.student.lap2.bai1.model.Comment;
import org.springframework.stereotype.Repository;

@Repository
public class FileCommentRepository implements CommentRepository {

    @Override
    public void storeComment(Comment comment) {

        System.out.println("[FILE] Saving comment");
        System.out.println(comment);

    }
}