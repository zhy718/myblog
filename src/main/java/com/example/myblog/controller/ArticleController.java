package com.example.myblog.controller;
import java.util.Map;
import com.example.myblog.entity.Article;
import com.example.myblog.repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import com.example.myblog.common.Result;
@RestController
@RequestMapping("/articles")
public class ArticleController {
    @Autowired
    private ArticleRepository articleRepository;
    //功能一:增加文章
    @PostMapping
    public Result<Article> create(@RequestBody Article article){

        return Result.success(articleRepository.save(article));
    }
    //功能二:查询文章列表,带分页
    @GetMapping
    public  Result<Page<Article>>getAll(
            @RequestParam(defaultValue = "0")int page,
            @RequestParam(defaultValue = "5")int size)
    {return Result.success(articleRepository.findAll(PageRequest.of(page,size)));}
    @GetMapping("/{id}")
    public Result<Article> getById(@PathVariable Long id){
        return Result.success(articleRepository.findById(id).orElse(null));
    }
    //功能三:更新文章(前端客人发出请求)
    @PutMapping("/id")
    public Result<Article> update(@PathVariable Long id,@RequestBody Article articleData){
        return Result.success(articleRepository.findById(id).map(article -> {
            article.setTitle(articleData.getTitle());
            article.setContent(articleData.getContent());
            article.setAuthor(articleData.getAuthor());
            article.setCategoryid(articleData.getCategoryid());
            return articleRepository.save(article);

        }).orElse(null));

    }
    //功能四:查询所有文章
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id){
        articleRepository.deleteById(id);
        return Result.success( "删除成功");
    };
}
