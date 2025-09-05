package com.Meraj.Library_Management_System.Controller;

import com.Meraj.Library_Management_System.DTO.BookRequestDto;
import com.Meraj.Library_Management_System.DTO.BookResponseDto;
import com.Meraj.Library_Management_System.Entity.Book;
import com.Meraj.Library_Management_System.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Book")
public class BookController {
    @Autowired
    BookService bookService;
    @PostMapping("/add")
    public BookResponseDto addBook(@RequestBody BookRequestDto bookRequestDto) throws Exception{

        return bookService.addBook(bookRequestDto);
    }
}
