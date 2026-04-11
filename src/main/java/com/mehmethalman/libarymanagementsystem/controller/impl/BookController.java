package com.mehmethalman.libarymanagementsystem.controller.impl;

import com.mehmethalman.libarymanagementsystem.controller.IBookController;
import com.mehmethalman.libarymanagementsystem.dto.DtoAuthorUI;
import com.mehmethalman.libarymanagementsystem.dto.DtoBook;
import com.mehmethalman.libarymanagementsystem.dto.DtoBookUI;
import com.mehmethalman.libarymanagementsystem.entities.RootEntity;
import com.mehmethalman.libarymanagementsystem.services.impl.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/rest/api/book")
public class BookController extends RestBaseController implements IBookController {

    @Autowired
    private BookService bookService;

    @PostMapping("/save")
    @Override
    public RootEntity<DtoBook> saveBook(@RequestBody DtoBookUI dtoBookUI) {
        return ok(bookService.saveBook(dtoBookUI));
    }

    @GetMapping(path = "/list")
    @Override
    public RootEntity<List<DtoBook>> getAllBook() {
        return ok(bookService.getAllBooks());
    }

    @GetMapping(path = "/list/{id}")
    @Override
    public RootEntity<DtoBook> getByIdBook(@PathVariable(name = "id") Long id) {
        return ok(bookService.getByIdBook(id));
    }

    @PutMapping(path = "/update/{id}")
    @Override
    public RootEntity<DtoBook> updateBook(@PathVariable(name = "id") Long id, @RequestBody  DtoBookUI dtoBookUI) {
        return ok(bookService.updateBook(id, dtoBookUI));
    }

    @DeleteMapping(path = "/delete/{id}")
    @Override
    public void deletedBook(@PathVariable(name = "id")  Long id) {
        bookService.deleteBook(id);
    }

    @GetMapping("/by-author/{authorId}")
    @Override
    public RootEntity<List<DtoBook>> getBooksByAuthor(@PathVariable(name = "authorId") Long authorId) {
        return ok(bookService.getAuthorIdByBook(authorId));
    }
}
