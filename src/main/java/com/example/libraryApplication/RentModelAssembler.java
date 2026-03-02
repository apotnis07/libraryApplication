package com.example.libraryApplication;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

@Component
public class RentModelAssembler implements RepresentationModelAssembler<Rent, EntityModel<Rent>> {

    @Override
    public EntityModel<Rent> toModel(Rent rent) {

        EntityModel<Rent> rentModel = EntityModel.of(rent,
            linkTo(methodOn(RentController.class).one(rent.getId())).withSelfRel(),
            linkTo(methodOn(RentController.class).all()).withRel("rentals")
        );

        if (rent.getStatus() == Status.RENTED){
            rentModel.add(linkTo(methodOn(RentController.class).received(rent.getId())).withRel("received"));
        }

        return rentModel;

    }

}
