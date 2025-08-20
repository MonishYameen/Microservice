package com.monish.user.service.exceptons;

import com.monish.user.service.repositories.userRepository;

public class ResourceNotFoundException extends RuntimeException{

    public ResourceNotFoundException(){
        super("Resource not found on server");
    }

    public ResourceNotFoundException(String message){
        super(message);
    }

}
