package com.example.helloworld.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Article {
    private Long id;
    private String title;
    private String content;
    private String summary;
    private String coverImage;
    private Long authorId;
    private Integer viewCount;
    private Integer commentCount;
    private Integer status;
    private LocalDateTime createdTime;
    private LocalDateTime updatedTime;
    private User author;
    private Integer likeCount;     // 文章点赞数
    private Integer collectionCount; // 文章收藏数

}
