package com.mehmethalman.libarymanagementsystem.services;

import com.mehmethalman.libarymanagementsystem.dto.DtoAuthorUI;
import com.mehmethalman.libarymanagementsystem.dto.DtoBook;
import com.mehmethalman.libarymanagementsystem.dto.DtoBookUI;

import java.security.PublicKey;
import java.util.List;

public interface IBookService {

    public List<DtoBook> getAllBooks();
    public DtoBook saveBook(DtoBookUI dtoBookUI);
    public DtoBook getByIdBook(Long id);
    public DtoBook updateBook(Long id, DtoBookUI dtoBookUI);
    public void deleteBook(Long id);
    public List<DtoBook> getAuthorIdByBook(Long authorId);
}
