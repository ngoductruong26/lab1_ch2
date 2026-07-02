package com.lab.repositories;

import com.lab.model.Comment;
import org.springframework.stereotype.Repository;

@Repository("dbCommentRepository")
public class DBCommentRepository implements CommentRepository {

    @Override
    public void storeComment(Comment comment) {
        System.out.println("[DB] Storing: " + comment);
    }
}