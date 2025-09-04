package com.mitocode.mitobooks.repository;

import com.mitocode.mitobooks.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRep extends JpaRepository<Book,Integer> {
}
