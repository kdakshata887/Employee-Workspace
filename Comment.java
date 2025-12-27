package com.example.project.model;

import jakarta.persistence.*;
import com.example.project.model.Grievance;
import com.example.project.model.User;
@Entity
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long commentId;

    private String content;

    private Boolean isInternal;  // Use wrapper Boolean for JSON mapping

    @ManyToOne
    private Grievance grievance;

    @ManyToOne
    private User user;

    // Getters and Setters
    public Long getCommentId() { return commentId; }
    public void setCommentId(Long commentId) { this.commentId = commentId; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public Boolean getIsInternal() { return isInternal; }
    public void setIsInternal(Boolean isInternal) { this.isInternal = isInternal; }

    public Grievance getGrievance() { return grievance; }
    public void setGrievance(Grievance grievance) { this.grievance = grievance; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}
