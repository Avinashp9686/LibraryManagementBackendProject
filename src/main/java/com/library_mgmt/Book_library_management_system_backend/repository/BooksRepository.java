package com.library_mgmt.Book_library_management_system_backend.repository;

import com.library_mgmt.Book_library_management_system_backend.entity.Books;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface BooksRepository extends JpaRepository<Books, Integer> {

}
