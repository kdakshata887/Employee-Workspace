package com.example.project.service;

import com.example.project.model.Comment;
import java.util.List;

public interface CommentService {

    Comment addComment(Comment comment);

    List<Comment> getAllComments();

    Comment getCommentById(Long id);

    Comment updateComment(Long id, Comment comment);

    void deleteComment(Long id);
}
