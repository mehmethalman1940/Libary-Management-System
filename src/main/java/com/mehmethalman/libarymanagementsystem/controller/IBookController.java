package com.mehmethalman.libarymanagementsystem.controller;

import com.mehmethalman.libarymanagementsystem.dto.DtoBook;
import com.mehmethalman.libarymanagementsystem.dto.DtoBookUI;
import com.mehmethalman.libarymanagementsystem.entities.RootEntity;

import java.util.List;


public interface IBookController {
    public RootEntity<DtoBook> saveBook(DtoBookUI dtoBookUI);
    public RootEntity<List<DtoBook>> getAllBook();
    public RootEntity<DtoBook> getByIdBook(Long id);
    public RootEntity<DtoBook> updateBook(Long id, DtoBookUI dtoBookUI);
    public void deletedBook(Long id);
    public RootEntity<List<DtoBook>> getBooksByAuthor(Long authorId);
}
