package com.example.helloworld.dto;

import lombok.Data;

@Data
public class CommentDTO {
    private Long articleId;
    private String content;
    private int parentId;
}
