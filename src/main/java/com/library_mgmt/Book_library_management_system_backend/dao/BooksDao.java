package com.library_mgmt.Book_library_management_system_backend.dao;

import com.library_mgmt.Book_library_management_system_backend.entity.Books;
import com.library_mgmt.Book_library_management_system_backend.repository.BooksRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository

public class BooksDao {
    @Autowired
    private BooksRepository booksRepository;

    //ADD Book
    public Books addBooks(Books books){
        return booksRepository.save(books);
    }
    //Get all books
    public List<Books> getAllBooks(){
        return  booksRepository.findAll();
    }

    //get book by id
    public Optional<Books> getBookById(int id){
        return  booksRepository.findById(id);
    }
    //Update Book by id
    public Books updateBookById(Books books){
        return booksRepository.save(books);
    }
    //Delete Book by id
    public boolean deleteById(int id){
        Optional<Books> recBook = getBookById(id);
        if(recBook.isPresent()){
            booksRepository.delete(recBook.get());
            return  true;
        }
        return  false;
    }

}
