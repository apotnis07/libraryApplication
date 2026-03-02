package com.example.libraryApplication;

import org.springframework.web.bind.annotation.RestController;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.IanaLinkRelations;
import org.springframework.hateoas.MediaTypes;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.http.HttpHeaders;
import org.springframework.hateoas.mediatype.problem.Problem;




@RestController
public class RentController {
    
    private final RentRepository rentRepository;
    private final RentModelAssembler assembler;

    RentController(RentRepository rentRepository, RentModelAssembler assembler){
        this.rentRepository = rentRepository;
        this.assembler = assembler;
    }

    @GetMapping("/rentals/{id}")
    public EntityModel<Rent> one(@PathVariable Long id) {
        Rent rent = rentRepository.findById(id).orElseThrow(() -> new RentalNotFoundException(id));
        return assembler.toModel(rent);
    }

    @GetMapping("/rentals")
    public CollectionModel<EntityModel<Rent>> all() {
        List<EntityModel<Rent>> rentals = rentRepository.findAll().stream()
        .map(assembler::toModel).collect(Collectors.toList());
        return CollectionModel.of(rentals, linkTo(methodOn(RentController.class).all()).withSelfRel());
    }
    
    @PostMapping("/rentals")
    public ResponseEntity<?> newRental(@RequestBody Rent newRental) {
        
        EntityModel<Rent> entityModel = assembler.toModel(rentRepository.save(newRental));
        return ResponseEntity.created(entityModel.getRequiredLink(IanaLinkRelations.SELF).toUri()).body(entityModel);
    }

    @PutMapping("/rentals/{id}")
    public ResponseEntity<?> replaceRental(@PathVariable Long id, @RequestBody Rent newRental) {
        
        Rent updatedRental = rentRepository.findById(id)
        .map(rent -> {
            rent.setStatus(newRental.getStatus());
            rent.setDueDate(newRental.getDueDate());
            rent.setIsOverdue(newRental.getIsOverdue());
            rent.setBook(newRental.getBook());

            return rentRepository.save(rent);
        })
        .orElseGet(() -> {
            return rentRepository.save(newRental);
        });

        EntityModel<Rent> entityModel = assembler.toModel(updatedRental);
        return ResponseEntity.created(entityModel.getRequiredLink(IanaLinkRelations.SELF).toUri()).body(entityModel);
    }

    @PutMapping("/rentals/{id}/received")
    public ResponseEntity<?> received(@PathVariable Long id) {
        
        Rent rent = rentRepository.findById(id).orElseThrow(() -> new RentalNotFoundException(id));

        if(rent.getStatus() == Status.RENTED){
            rent.setStatus(Status.AVAILABLE);
            return ResponseEntity.ok(assembler.toModel(rentRepository.save(rent)));
        }

        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED)
        .header(HttpHeaders.CONTENT_TYPE, MediaTypes.HTTP_PROBLEM_DETAILS_JSON_VALUE)
        .body(Problem.create().withTitle("Method not allowed")
        .withDetail("You can't return a book with " + rent.getStatus() + " status"));
    }
    
   //Put mapping for renting a book
}
