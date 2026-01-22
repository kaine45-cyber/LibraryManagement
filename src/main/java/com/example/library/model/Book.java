package com.example.library.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "books")

@NoArgsConstructor
@AllArgsConstructor
public class Book {
    
    @Id
    @Column(name = "id", length = 50)
    private String id;
    
    @Column(name = "title", nullable = false, length = 500)
    private String title;
    
    @Column(name = "author", nullable = false, length = 200)
    private String author;
    
    @Column(name = "publish_year", nullable = false)
     private Integer publishYear;

    
    @Column(name = "publisher", nullable = false, length = 200)
    private String publisher;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    public String getId() {
        return id;
    }

    public Category getCategory() {
        return category;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public Integer getPublishYear() {
        return publishYear;
    }

   

    public String getPublisher() {
        return publisher;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPublishYear(Integer publishYear) {
        this.publishYear = publishYear;
    }

 
    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return "Book{" + "id=" + id + ", title=" + title + ", author=" + author + ", publishYear=" + publishYear + ", publisher=" + publisher + ", category=" + category + '}';
    }

   

    
    
    
}
