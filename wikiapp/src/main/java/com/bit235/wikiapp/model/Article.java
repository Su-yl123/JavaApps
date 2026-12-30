/*
Student Name: yang xinqi
Student ID: S1580542
BIT235 Assessment 2 Part B
Wiki Content Management and Admin Console
*/
package com.bit235.wikiapp.model;

import java.time.LocalDate;

/**
 * Model for wiki article entity
 */
public class Article {
    private Long id;
    private String title;
    private String content;
    private LocalDate createdDate;
    private Long categoryId;

    public Article(){}

    public Article(Long id, String title, String content, LocalDate createdDate, Long categoryId) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.createdDate = createdDate;
        this.categoryId = categoryId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public LocalDate getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDate createdDate) { this.createdDate = createdDate; }
    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }

    /**
     * Get short summary preview of article content, max 140 characters
     * @return truncated preview string
     */
    public String getSummary(){
        if(content == null) return "";
        int len = Math.min(140, content.length());
        return content.substring(0, len) + (content.length()>140 ? "..." : "");
    }
}
