package com.rikkei.hackathon.repository;

import com.rikkei.hackathon.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Repository
public class BookRepository {
    private Map<Long, Book> books = new HashMap<>();
    private Long nextId = 1L;
    public List<Book> findAll() {
        return new ArrayList<>(books.values());
    }


    public Book findById(Long id) {
        return books.get(id);
    }

    public void save(Book book) {
        if (book.getId() == null) {
            book.setId(nextId++);


        }

        books.put(book.getId(), book);
    }


    public void delete(Long id) {
        books.remove(id);
    }

    public List<Book> search(String keyword) {
        if (keyword == null || keyword.isEmpty()) {


            return findAll();
        }


        String lowerKeyword = keyword.toLowerCase();
        return books.values().stream().filter(b -> b.getTitle().toLowerCase().contains(lowerKeyword) || b.getAuthor().toLowerCase().contains(lowerKeyword)).collect(Collectors.toList());



    }
}