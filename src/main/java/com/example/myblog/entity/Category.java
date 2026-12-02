package com.example.myblog.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
public class Category {

    @Column(nullable = false,unique = true)
    private String name;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime createdat;
    @PrePersist
    public void prepersist(){
        this.createdat=LocalDateTime.now();
    }
    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id=id;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public LocalDateTime getcreatedat(){
        return createdat;
    }
    public void setCreatedAt(LocalDateTime createdat){
        this.createdat=createdat;
    }
    public Category(){

    }



}
