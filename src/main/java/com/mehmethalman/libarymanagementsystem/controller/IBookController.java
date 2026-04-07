package com.mehmethalman.libarymanagementsystem.controller;

import com.mehmethalman.libarymanagementsystem.dto.DtoBook;
import com.mehmethalman.libarymanagementsystem.dto.DtoBookUI;

import java.util.List;


public interface IBookController {
    public DtoBook saveBook(DtoBookUI dtoBookUI);
    public List<DtoBook> getAllBook();
    public DtoBook getByIdBook(Long id);
    public DtoBook updateBook(Long id, DtoBookUI dtoBookUI);
    public void deletedBook(Long id);
    public List<DtoBook> getBooksByAuthor(Long authorId);
}
