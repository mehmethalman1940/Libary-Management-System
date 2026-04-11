package com.mehmethalman.libarymanagementsystem.controller;

import com.mehmethalman.libarymanagementsystem.dto.DtoAuthor;
import com.mehmethalman.libarymanagementsystem.dto.DtoAuthorUI;
import com.mehmethalman.libarymanagementsystem.entities.RootEntity;

import java.util.List;

public interface IAuthorController {

    public RootEntity<List<DtoAuthor>> findAllAuthors();
    public RootEntity<DtoAuthor> saveAuthor(DtoAuthorUI dtoAuthorUI);
    public RootEntity<DtoAuthor> findAllByIdAuthor(Long id);
    public RootEntity<DtoAuthor> findUpdateByAuthor(Long id, DtoAuthorUI dtoAuthorUI);

}
