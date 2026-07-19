package vn.edu.gdu.student.lap2.bai3.repositories;

import vn.edu.gdu.student.lap2.bai3.model.Comment;
public class DBCommentRepository implements CommentRepository {

    @Override
    public void storeComment(Comment comment) {

        System.out.println("[DB]");
        System.out.println(comment);

    }
}
