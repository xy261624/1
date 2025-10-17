package com.example.helloworld.service;

import com.example.helloworld.dto.ArticleDTO;
import com.example.helloworld.dto.Result;
import com.example.helloworld.entity.Article;

public interface ArticleService {
    // 分页获取文章列表
    Result<?> listArticles(int pageNum, int pageSize);
    // 创建文章
    Result<Long> createArticle(ArticleDTO articleDTO, Long userId);

    // 更新文章
    Result<Boolean> updateArticle(Long id, ArticleDTO articleDTO, Long userId);

    // 根据ID删除文章
    Result<Boolean> deleteArticleById(Long id, Long userId);
    public Result<Article>getArticleById(Long id);
    Result<?> getHotArticles(int pageNum, int pageSize);
    public Result<?> getMyArticles(Long userId, int pageNum, int pageSize);
}
