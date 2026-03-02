package com.example.libraryApplication;

import java.time.LocalDate;
import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Rent {
    
    private @Id
    @GeneratedValue Long id;
    private Status status;
    private LocalDate dueDate;
    private Boolean isOverdue;

    @ManyToOne
    @JoinColumn(name="book_id", nullable = false)
    private Book book;

    Rent(){}

    Rent(Status status, LocalDate dueDate, Boolean isOverdue, Book book){
        this.status = status;
        this.dueDate = dueDate;
        this.isOverdue = isOverdue;
        this.book = book;
    }

    public Long getId(){
        return this.id;
    }

    public Status getStatus(){
        return this.status;
    }

    public LocalDate getDueDate(){
        return this.dueDate;
    }

    public Boolean getIsOverdue(){
        return this.isOverdue;
    }

    public Book getBook(){
        return this.book;
    }

    public void setId(Long id){
        this.id = id;
    }

    public void setStatus(Status status){
        this.status = status;
    }

    public void setDueDate(LocalDate dueDate){
        this.dueDate = dueDate;
    }

    public void setIsOverdue(Boolean isOverdue){
        this.isOverdue = isOverdue;
    }

    public void setBook(Book book){
        this.book = book;
    }

    @Override
    public boolean equals(Object o){
        if (this == o){
            return true;
        }

        if (!(o instanceof Rent)){
            return false;
        }

        Rent rent = (Rent) o;
        return this.id != null && this.id.equals(rent.id) ;
    }

    @Override
    public int hashCode(){
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "Rent{" +
                "id=" + id +
                ", status=" + status +
                ", dueDate=" + dueDate +
                ", bookId=" + (book != null ? book.getId() : null) +
                '}';
    }
}
