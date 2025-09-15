package com.project.lib.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.lib.model.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

}
