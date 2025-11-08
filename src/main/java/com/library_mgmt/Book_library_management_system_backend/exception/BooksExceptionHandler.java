package com.library_mgmt.Book_library_management_system_backend.exception;

import com.library_mgmt.Book_library_management_system_backend.entity.ResponseStructure;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;


@ControllerAdvice
public class BooksExceptionHandler {
    @ExceptionHandler(BooksNotFoundException.class)
    public ResponseEntity<ResponseStructure<String>> handleBNFE(BooksNotFoundException exception){
        ResponseStructure<String>  structure = new ResponseStructure<>();
        structure.setMessage(exception.getMessage());

        structure.setStatusCode(HttpStatus.NOT_FOUND.value());
        structure.setData("books Not found");
        return new   ResponseEntity<ResponseStructure<String>>(structure, HttpStatus.NOT_FOUND);
    }
}
