package com.Meraj.Library_Management_System.Service;

import com.Meraj.Library_Management_System.DTO.IssueBookRequestDto;
import com.Meraj.Library_Management_System.DTO.IssueBookResponseDto;
import com.Meraj.Library_Management_System.Entity.Book;
import com.Meraj.Library_Management_System.Entity.LibraryCard;
import com.Meraj.Library_Management_System.Entity.Transaction;
import com.Meraj.Library_Management_System.Enum.CardStatus;
import com.Meraj.Library_Management_System.Enum.TransactionStatus;
import com.Meraj.Library_Management_System.Repository.BookRepository;
import com.Meraj.Library_Management_System.Repository.CardRepository;
import com.Meraj.Library_Management_System.Repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.pulsar.PulsarProperties;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class TransactionService {
    @Autowired
    CardRepository cardRepository;
    @Autowired
    TransactionRepository transactionRepository;
    @Autowired
    BookRepository bookRepository;
    @Autowired
    private JavaMailSender emailSender;
    public IssueBookResponseDto issueBook(IssueBookRequestDto issueBookRequestDto) throws Exception {

        Transaction transaction=new Transaction();
        transaction.setTransactionNumber(String.valueOf(UUID.randomUUID()));
        transaction.setIssuedOperation(true);

        LibraryCard card;
        try {
             card = cardRepository.findById(issueBookRequestDto.getCardId()).get();
        }
        catch(Exception e){
            transaction.setTransactionStatus(TransactionStatus.FAILED);
            transaction.setMessage("Invalid ID card");
            transactionRepository.save(transaction);
            throw new Exception("Invalid ID card");
        }
        Book book;
        try{
            book=bookRepository.findById(issueBookRequestDto.getBookId()).get();
        }
        catch(Exception e){
            transaction.setTransactionStatus(TransactionStatus.FAILED);
            transaction.setMessage("Invalid Book ID");
            transactionRepository.save(transaction);
            throw new Exception("Invalid book ID");
        }
        transaction.setBook(book);
        transaction.setCard(card);


        if(card.getStatus()!= CardStatus.ACTIVETED){
            transaction.setTransactionStatus(TransactionStatus.FAILED);
            transaction.setMessage("Your card is not activated");
            transactionRepository.save(transaction);
            throw new Exception("Invalid card is not activated");
        }
        if(book.isIssued()==true){
            transaction.setTransactionStatus(TransactionStatus.FAILED);
            transaction.setMessage("Book is already Issued");
            transactionRepository.save(transaction);
            throw new Exception("Invalid book is Already issued! Sorry");
        }
        transaction.setTransactionStatus(TransactionStatus.SUCCESS);
        transaction.setMessage("Transaction successfull");

        book.setIssued(true);
        book.setCard(card);
        book.getTransaction().add(transaction);
        card.getTransactionList().add(transaction);
        card.getBookIssued().add(book);

        cardRepository.save(card); // will save both book and transaction
         // prepare response
        IssueBookResponseDto issueBookResponseDto=new IssueBookResponseDto();
         issueBookResponseDto.setTransactionId(transaction.getTransactionNumber());
         issueBookResponseDto.setTransactionStatus(transaction.getTransactionStatus());
         issueBookResponseDto.setBookName(book.getTitle());

        String text = "Congrats !!." + card.getStudent().getName()+ "You have been issued "+book.getTitle()+" book.";

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("merajahm002@gmail.com");
        message.setTo(card.getStudent().getEmail());
        message.setSubject("Issue Book Notification");
        message.setText(text);
        emailSender.send(message);

        return issueBookResponseDto;


    }
}
