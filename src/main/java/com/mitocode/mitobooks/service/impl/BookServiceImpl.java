package com.mitocode.mitobooks.service.impl;

import com.mitocode.mitobooks.model.Book;
import com.mitocode.mitobooks.model.Category;
import com.mitocode.mitobooks.repository.BookRep;
import com.mitocode.mitobooks.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRep repo;

    @Override
    public Book save(Book book) {
        return repo.save(book);
    }

    @Override
    public Book update(Integer id, Book book) {
        book.setIdBook(id);
        return repo.save(book);
    }

    @Override
    public List<Book> findAll() {
        return repo.findAll();
    }

    @Override
    public Book findById(Integer id) {
        return repo.findById(id).orElse(new Book(999,"Default",new Category(999,
                "NO CATEGORY"),false));
    }

    @Override
    public void deleteById(Integer id) {
        repo.deleteById(id);
    }

//    @Override
//    public Book validAndReturn(int id) {
//        if(id>0){
//            return repo.getBookById(id);
//        }else{
//            return new Book(0,"no tittle",false);
//        }
//    }

}
