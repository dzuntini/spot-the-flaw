package com.example.blog;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Article {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private boolean published;
    private LocalDate publicationDate;
    @ManyToOne(fetch = FetchType.LAZY)
    private Author author;
    @OneToMany(mappedBy = "article", cascade = CascadeType.ALL)
    private List<Comment> comments = new ArrayList<>();

    protected Article() {
    }

    public Article(String title, Author author, boolean published, LocalDate publicationDate) {
        this.title = title;
        this.author = author;
        this.published = published;
        this.publicationDate = publicationDate;
    }

    public void addComment(String text) {
        comments.add(new Comment(this, text));
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public boolean isPublished() { return published; }
    public LocalDate getPublicationDate() { return publicationDate; }
    public Author getAuthor() { return author; }
    public List<Comment> getComments() { return comments; }
}
