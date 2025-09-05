package com.Meraj.Library_Management_System.Service;

import com.Meraj.Library_Management_System.DTO.BookRequestDto;
import com.Meraj.Library_Management_System.DTO.BookResponseDto;
import com.Meraj.Library_Management_System.Entity.Author;
import com.Meraj.Library_Management_System.Entity.Book;
import com.Meraj.Library_Management_System.Repository.AuthorRepository;
import com.Meraj.Library_Management_System.Repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    @Autowired
    BookRepository bookRepository;
    @Autowired
    AuthorRepository authorRepository;
    public BookResponseDto addBook(BookRequestDto bookRequestDto) throws Exception {
       Author author=authorRepository.findById(bookRequestDto.getAuthor_id()).get();
       Book book=new Book();
       book.setTitle(bookRequestDto.getTitle());
       book.setPrice(bookRequestDto.getPrice());
       book.setGenre(bookRequestDto.getGenre());
       book.setIssued(false);
       book.setAuthor(author);

       author.getBooks().add(book);
       authorRepository.save(author); // save both book and author

       // create response
        BookResponseDto bookResponseDto=new BookResponseDto();
        bookResponseDto.setPrice(book.getPrice());
        bookResponseDto.setTitle(book.getTitle());
        return bookResponseDto;
    }

}
