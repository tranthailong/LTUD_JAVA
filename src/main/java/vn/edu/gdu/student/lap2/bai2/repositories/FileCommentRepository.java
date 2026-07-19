package vn.edu.gdu.student.lap2.bai2.repositories;
import org.springframework.stereotype.Repository;
import vn.edu.gdu.student.lap2.bai2.model.Comment;

@Repository
public class FileCommentRepository implements CommentRepository {

    @Override
    public void storeComment(Comment comment) {

        System.out.println("[FILE] Saving comment");
        System.out.println(comment);

    }
}
