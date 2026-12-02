package com.example.myblog.repository;
import com.example.myblog.entity.Article;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ArticleRepository extends JpaRepository<Article,Long> {

}
