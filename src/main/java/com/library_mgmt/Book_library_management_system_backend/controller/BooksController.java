package com.library_mgmt.Book_library_management_system_backend.controller;

import com.library_mgmt.Book_library_management_system_backend.entity.Books;
import com.library_mgmt.Book_library_management_system_backend.entity.ResponseStructure;
import com.library_mgmt.Book_library_management_system_backend.service.BooksService;
import jakarta.persistence.GeneratedValue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class BooksController {
    @Autowired
    private BooksService booksService;
    @PostMapping(value = "/saveBooks")
    public ResponseEntity<ResponseStructure<Books>> addBooks(@RequestBody Books books){
        return booksService.addBooks(books);
    }
    @GetMapping(value = "/getAllBooks")
    public  ResponseEntity<ResponseStructure<List<Books>>> getAllBooks(){
        return booksService.getAllBooks();
    }
    @GetMapping(value = "/book/{id}")
    public  ResponseEntity<ResponseStructure<Optional<Books>>> getBookById(@PathVariable int id){
        return  booksService.getBookById(id);
    }
    @PutMapping(value = "/book/{id}")
    public ResponseEntity<ResponseStructure<Books>> updateBooksById(@RequestBody Books books, @PathVariable int id){
        return  booksService.updateBooksById(books, id);
    }
    @DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteById(@PathVariable int id){
        return  booksService.deleteById(id);
    }

}
