package com.fsb.projet1.exceptions;
//hthi exception pour corriger les erreurs de validation
public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String message){
        super(message);

    }
}
