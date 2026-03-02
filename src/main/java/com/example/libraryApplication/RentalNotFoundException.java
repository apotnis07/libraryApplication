package com.example.libraryApplication;

public class RentalNotFoundException extends RuntimeException{
    
    RentalNotFoundException(Long id){
        super("Could not find rental " + id);
    }
}
