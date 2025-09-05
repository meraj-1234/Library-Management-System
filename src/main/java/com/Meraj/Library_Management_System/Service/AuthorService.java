package com.Meraj.Library_Management_System.Service;

import com.Meraj.Library_Management_System.Entity.Author;
import com.Meraj.Library_Management_System.Repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthorService {
    @Autowired
    AuthorRepository authorRepository;
    public void addAuthor(Author author){
        authorRepository.save(author);
    }

}
