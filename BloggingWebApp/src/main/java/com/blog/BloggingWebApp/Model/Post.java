package com.blog.BloggingWebApp.Model;


import jakarta.persistence.*;

@Entity
@Table(name="POST_DATA")
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name="TITLE")
    private String title;
    @Lob
    @Column(name="CONTENT", columnDefinition = "TEXT")
    private String content;
    @Column(name="AUTHOR")
    private String author;
    @Column(name="DATE")
    private String date;

    public Post() {
    }

    public Post(String author, int id, String title, String content, String date) {
        this.author = author;
        this.id = id;
        this.title = title;
        this.content = content;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
