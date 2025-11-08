package com.library_mgmt.Book_library_management_system_backend.service;

import com.library_mgmt.Book_library_management_system_backend.dao.BooksDao;
import com.library_mgmt.Book_library_management_system_backend.entity.Books;
import com.library_mgmt.Book_library_management_system_backend.entity.ResponseStructure;
import com.library_mgmt.Book_library_management_system_backend.exception.BooksNotFoundException;
import org.hibernate.sql.Update;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.awt.print.Book;
import java.util.List;
import java.util.Optional;

@Service
public class BooksService {
    @Autowired
    private BooksDao booksDao ;
    //Add book
    public ResponseEntity<ResponseStructure<Books>> addBooks(Books books){
        ResponseStructure<Books> structure = new ResponseStructure<>();
        structure.setData(booksDao.addBooks(books));
        structure.setMessage("Books Added Sucessfully ");
        structure.setStatusCode(HttpStatus.CREATED.value());
        return  new ResponseEntity<ResponseStructure<Books>>(structure, HttpStatus.CREATED);
    }
    //get all Book

    public  ResponseEntity<ResponseStructure<List<Books>>> getAllBooks(){
        ResponseStructure<List<Books>> structure = new ResponseStructure<>();
        List<Books> recBooks = booksDao.getAllBooks();
        if(!recBooks.isEmpty()){
            structure.setMessage("Books Found");
            structure.setData(recBooks);
            structure.setStatusCode(HttpStatus.OK.value());
            return new ResponseEntity<ResponseStructure<List<Books>>>(structure, HttpStatus.OK);
        }
        throw new BooksNotFoundException("No Books Found in the Library");
    }
    //get By id
    public  ResponseEntity<ResponseStructure<Optional<Books>>> getBookById(int id){
        ResponseStructure<Optional<Books>> structure = new ResponseStructure<>();
        Optional<Books> recBook = booksDao.getBookById(id);
        if(!recBook.isEmpty()){
            structure.setMessage("Book Found By Id");
            structure.setData(recBook);
            structure.setStatusCode(HttpStatus.ACCEPTED.value());
            return new ResponseEntity<ResponseStructure<Optional<Books>>>(structure, HttpStatus.ACCEPTED);
        }
        throw  new BooksNotFoundException("Books not found with your id :" +id);
    }
    //Update by id
    public ResponseEntity<ResponseStructure<Books>> updateBooksById(Books books, int id){
        ResponseStructure<Books> structure = new ResponseStructure<>();
        Optional<Books> recBooks = booksDao.getBookById(id);
        if(recBooks.isPresent()){
            Books existBook = recBooks.get();
            existBook.setTitle(books.getTitle());
            existBook.setAuthor(books.getAuthor());
            existBook.setPublisher(books.getPublisher());
            existBook.setIsbn(books.getIsbn());
            existBook.setCategory(books.getCategory());
            existBook.setAvailableCopies(books.getAvailableCopies());
            existBook.setPublishedDate(books.getPublishedDate());
            existBook.setTotalCopies(books.getTotalCopies());

            Books update = booksDao.addBooks(existBook);

            structure.setMessage("Books Updated Sucessfully with id " +id);
            structure.setData(update);
            structure.setStatusCode(HttpStatus.OK.value());

            return  new ResponseEntity<ResponseStructure<Books>>(structure, HttpStatus.OK);

        }
        throw new BooksNotFoundException("Book not found of that id" +id);
    }

    //Delete Books by Id
    public ResponseEntity<ResponseStructure<String>> deleteById(int id){
        ResponseStructure<String> structure = new ResponseStructure<>();
        Optional<Books> recBook = booksDao.getBookById(id);
        if ((recBook.isPresent())){
            booksDao.deleteById(id);
            structure.setMessage("Book Deleted By Id");
            structure.setData("Deleted Sucessfully");
            structure.setStatusCode(HttpStatus.NO_CONTENT.value());
            return  new  ResponseEntity<ResponseStructure<String>>(structure, HttpStatus.NO_CONTENT);
        }
    throw new BooksNotFoundException("Books Not Fouond with your Id" +id);
    }
}
