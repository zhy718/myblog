package com.example.myblog.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
public class Article {
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Id
    private Long id;
    @Column(nullable = false)
    private String title;
    public  String getTitle(){
        return title;
    }
    public void setTitle(String title){
        this.title=title;
    }
    @Column(columnDefinition="TEXT")
    private String content;
    public String getContent(){
        return content;
    }
    public void setContent(String content){
        this.content=content;
    }
    private String author;
    private Long categoryid;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    @PrePersist
    public void prePersist(){
        this.createdAt=LocalDateTime.now();
        this.updatedAt=LocalDateTime.now();
    }
    @PreUpdate
    public void preUpdate(){
        this.updatedAt=LocalDateTime.now();
    }

    public Article(){}



    public Long getCategoryid() {
        return categoryid;
    }

    public void setCategoryid(Long categoryid) {
        this.categoryid = categoryid;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }


}
