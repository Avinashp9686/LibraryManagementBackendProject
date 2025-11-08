package com.library_mgmt.Book_library_management_system_backend.exception;

public class BooksNotFoundException extends RuntimeException{
    private static  final  long serialVersionUID = 1L;
    public BooksNotFoundException(String message){
        super(message);
    }
}
