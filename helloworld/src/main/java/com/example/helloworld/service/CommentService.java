package com.example.helloworld.service;

import com.example.helloworld.dto.CommentDTO;
import com.example.helloworld.dto.Result;

public interface CommentService {
    public Result<?> addComment(CommentDTO commentDTO,Long userId );
    Result<Boolean>deleteCommentById(Long commentId,Long userId);
    // 获取文章的评论列表
    Result<?> getCommentsByArticleId(Long articleId );
}
