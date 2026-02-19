package com.example.librarydemo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LibraryController
{
    List<Book> bookList = new ArrayList<>();

    @GetMapping("/welcome")
    public String welcome()
    {
        return "Welcome to Online Library System!";
    }

    @GetMapping("/count")
    public int countBooks()
    {
        return 120;
    }

    @GetMapping("/price")
    public double bookPrice()
    {
        return 499.99;
    }

    @GetMapping("/books")
    public List<String> getBooks()
    {
        return Arrays.asList("Java", "Spring Boot", "Python", "DBMS");
    }

    @GetMapping("/books/{id}")
    public String getBookDetails(@PathVariable int id)
    {
        return "Book Details: ID = " + id + ", Title = Sample Book";
    }

    @GetMapping("/search")
    public String searchBook(@RequestParam String title)
    {
        return "Search request received for: " + title;
    }

    @GetMapping("/author/{name}")
    public String author(@PathVariable String name)
    {
        return "Books written by author: " + name;
    }

    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book)
    {
        bookList.add(book);
        return "Book added successfully: " + book.getTitle();
    }

    @GetMapping("/viewbooks")
    public List<Book> viewBooks()
    {
        return bookList;
    }
}

