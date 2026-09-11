package com.fsb.projet1.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;
//hthi exception global li t9bl kol exceptions li tji men controllers
@RestControllerAdvice
public class GlobalExceptionHandler {

@ExceptionHandler(MethodArgumentNotValidException.class)
public ResponseEntity<Map<String, String>> handleValidationErrors(
        MethodArgumentNotValidException ex) {

    Map<String, String> errors = new HashMap<>();//map est vide

    ex.getBindingResult()//resultat de la validation
      .getFieldErrors()
      .forEach(error ->
          errors.put(error.getField(), error.getDefaultMessage())
      );

    return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(errors);
}
@ExceptionHandler(DuplicateException.class)
public ResponseEntity<Map<String,String>> handleDuplicateRessource(DuplicateException ex){
Map<String,String> error=new HashMap<>();
error.put("error",ex.getMessage());
return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
}
}

