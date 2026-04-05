package com.mehmethalman.libarymanagementsystem.controller.impl;

import com.mehmethalman.libarymanagementsystem.controller.IBookController;
import com.mehmethalman.libarymanagementsystem.dto.DtoAuthorUI;
import com.mehmethalman.libarymanagementsystem.dto.DtoBook;
import com.mehmethalman.libarymanagementsystem.dto.DtoBookUI;
import com.mehmethalman.libarymanagementsystem.services.impl.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/rest/api/book")
public class BookController implements IBookController {

    @Autowired
    private BookService bookService;

    @PostMapping("/save")
    @Override
    public DtoBook saveBook(@RequestBody DtoBookUI dtoBookUI) {
        return bookService.saveBook(dtoBookUI);
    }

    @GetMapping(path = "/list")
    @Override
    public List<DtoBook> getAllBook() {
        return bookService.getAllBooks();
    }

    @GetMapping(path = "/list/{id}")
    @Override
    public DtoBook getByIdBook(@PathVariable(name = "id") Long id) {
        return bookService.getByIdBook(id);
    }

    @PutMapping(path = "/update/{id}")
    @Override
    public DtoBook updateBook(@PathVariable(name = "id") Long id,@RequestBody  DtoBookUI dtoBookUI) {
        return bookService.updateBook(id, dtoBookUI);
    }

    @DeleteMapping(path = "/delete/{id}")
    @Override
    public void deletedBook(@PathVariable(name = "id")  Long id) {
        bookService.deleteBook(id);
    }

    @GetMapping("/by-author/{authorId}")
    @Override
    public List<DtoBook> getBooksByAuthor(@PathVariable(name = "authorId") Long authorId) {
        return bookService.getAuthorIdByBook(authorId);
    }
}
