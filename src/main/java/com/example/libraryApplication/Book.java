package com.example.libraryApplication;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Book {
    
    private @Id 
    @GeneratedValue Long id;
    private String title;
    private String author;
    
    @Column(name = "published_year")
    private Integer year;

    Book(){}

    Book(String title, String author, Integer year){
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public Long getId(){
        return this.id;
    }

    public String getTitle(){
        return this.title;
    }

    public String getAuthor(){
        return this.author;
    }

    public Integer getYear(){
        return this.year;
    }

    public void setId(Long id){
        this.id = id;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public void setAuthor(String author){
        this.author = author;
    }

    public void setYear(Integer year){
        this.year = year;
    }

    @Override
    public boolean equals(Object o){
        if(this == o){
            return true;
        }
        if (!(o instanceof Book)){
            return false;
        }
        Book book = (Book) o;
        return this.id != null && this.id.equals(book.id);
    }

    @Override
    public int hashCode(){
        return getClass().hashCode();
    }
    
    @Override
    public String toString(){
        return "Book{" + "id=" + this.id + ", title='" + this.title + '\'' + ", author='" + this.author + '\'' + ", year='" + this.year + '\'' + '}';
    }
}
