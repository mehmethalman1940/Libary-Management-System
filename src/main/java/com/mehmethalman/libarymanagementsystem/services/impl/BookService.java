package com.mehmethalman.libarymanagementsystem.services.impl;

import com.mehmethalman.libarymanagementsystem.dto.DtoAuthorUI;
import com.mehmethalman.libarymanagementsystem.dto.DtoBook;
import com.mehmethalman.libarymanagementsystem.dto.DtoBookUI;
import com.mehmethalman.libarymanagementsystem.entities.Authors;
import com.mehmethalman.libarymanagementsystem.entities.Books;
import com.mehmethalman.libarymanagementsystem.expection.BaseExpection;
import com.mehmethalman.libarymanagementsystem.expection.ErrorMessage;
import com.mehmethalman.libarymanagementsystem.expection.MessageType;
import com.mehmethalman.libarymanagementsystem.repository.AuthorRepository;
import com.mehmethalman.libarymanagementsystem.repository.BookRepository;
import com.mehmethalman.libarymanagementsystem.services.IBookService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.awt.print.Book;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService implements IBookService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    @Override
    public List<DtoBook> getAllBooks() {
        List<DtoBook> dtoBookList = new ArrayList<>();
        List<Books> booksList = bookRepository.findAll();
        if (booksList.isEmpty()) {
            throw new BaseExpection(new ErrorMessage(MessageType.NO_RECORD_EXIST, "Sistemde kayıtlı kitap bulunamadı."));
        }
        for (Books books:booksList){
            DtoBook dtoBook = new DtoBook();
            BeanUtils.copyProperties(books, dtoBook);
            dtoBookList.add(dtoBook);
        }
        return dtoBookList;
    }

    @Override
    public DtoBook saveBook(DtoBookUI dtoBookUI) {
        DtoBook dtoBook =new DtoBook();
        Books books = new Books();
        BeanUtils.copyProperties(dtoBookUI, books);

        Authors author = authorRepository.findById(dtoBookUI.getAuthorId())
                .orElseThrow(() -> new RuntimeException("Yazar bulunamadı!"));
        books.setAuthor(author);

        Books books1 = bookRepository.save(books);
        BeanUtils.copyProperties(books1, dtoBook);
        return dtoBook;
    }

    @Override
    public DtoBook getByIdBook(Long id) {
        Books books = findBookEntityById(id);
        DtoBook dtoBook = new DtoBook();
        BeanUtils.copyProperties(books, dtoBook);

        return dtoBook;
    }

    @Override
    public DtoBook updateBook(Long id, @RequestBody DtoBookUI dtoBookUI) {
        Books books = findBookEntityById(id);

        books.setTitle(dtoBookUI.getTitle());
        books.setIsbn(dtoBookUI.getIsbn());
        books.setStock(dtoBookUI.getStock());
        books.setPublishedYear(dtoBookUI.getPublishedYear());

        Books updatedBook = bookRepository.save(books);

        DtoBook dtoBook = new DtoBook();
        BeanUtils.copyProperties(updatedBook, dtoBook);

        return dtoBook;
    }

    @Override
    public void deleteBook(Long id) {
        Books books = findBookEntityById(id);

        bookRepository.delete(books);
    }

    @Override
    public List<DtoBook> getAuthorIdByBook(Long authorId) {
        List<Books> booksList = bookRepository.findByAuthor_Id(authorId);
        List<DtoBook> dtoBookList = new ArrayList<>();
        for (Books books:booksList){
            DtoBook dtoBook = new DtoBook();
            BeanUtils.copyProperties(books,dtoBook);
            dtoBookList.add(dtoBook);
        }
        return dtoBookList;
    }

    private Books findBookEntityById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new BaseExpection(new ErrorMessage(MessageType.NO_RECORD_EXIST, id.toString())));
    }
}
