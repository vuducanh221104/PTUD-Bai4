package com.example.bai3.service;

import com.example.bai3.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class BookService {
    private List<Book> books = new ArrayList<>();
    private AtomicInteger idGenerator = new AtomicInteger(1);

    // Khởi tạo dữ liệu mẫu
    public BookService() {
        books.add(new Book(1, "Spring boot", "Huy Cuong"));
        books.add(new Book(2, "Spring Boot V2", "Anh"));
        idGenerator.set(3); // Set ID generator bắt đầu từ 3
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public Book getBookById(int id) {
        return books.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void addBook(Book book) {
        book.setId(idGenerator.getAndIncrement());
        books.add(book);
    }

    public void updateBook(int id, Book updatedBook) {
        books.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .ifPresent(book -> {
                    book.setTitle(updatedBook.getTitle());
                    book.setAuthor(updatedBook.getAuthor());
                });
    }

    public void deleteBook(int id) {
        books.removeIf(book -> book.getId() == id);
    }
}
