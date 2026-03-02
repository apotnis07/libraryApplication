package com.example.libraryApplication;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.IanaLinkRelations;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
public class BookController {

    private final BookRepository bookRepository;
    private final BookModelAssembler assembler;

    BookController(BookRepository bookRepository, BookModelAssembler assembler){
        this.bookRepository = bookRepository;
        this.assembler = assembler;
    }

    @GetMapping("/books")
    public CollectionModel<EntityModel<Book>> all() {
        List<EntityModel<Book>> books = bookRepository.findAll().stream()
        .map(assembler::toModel).collect(Collectors.toList());

        return CollectionModel.of(books, linkTo(methodOn(BookController.class).all()).withSelfRel());
    }
    

    @GetMapping("/books/{id}")
    public EntityModel<Book> one(@PathVariable Long id) {

        Book book = bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException(id));

        return assembler.toModel(book);

    }
    
    @PostMapping("/books")
    public ResponseEntity<?> newBook(@RequestBody Book newBook) {
        
        EntityModel<Book> entityModel = assembler.toModel(bookRepository.save(newBook));

        return ResponseEntity.created(entityModel.getRequiredLink(IanaLinkRelations.SELF).toUri()).body(entityModel);
    }

    @PutMapping("/books/{id}")
    public ResponseEntity<?> replaceBook(@PathVariable Long id, @RequestBody Book newBook) {

        Book updatedBook = bookRepository.findById(id)
        .map(book -> {
            book.setTitle(newBook.getTitle());
            book.setAuthor(newBook.getAuthor());
            book.setYear(newBook.getYear());

            return bookRepository.save(book);
        })
        .orElseGet(() -> {
            return bookRepository.save(newBook);
        });

        EntityModel<Book> entityModel = assembler.toModel(updatedBook);

        return ResponseEntity.created(entityModel.getRequiredLink(IanaLinkRelations.SELF).toUri()).body(entityModel);
    }

    @DeleteMapping("/books/{id}")
    ResponseEntity<?> deleteBook(@PathVariable Long id){
        bookRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
    
    
}
