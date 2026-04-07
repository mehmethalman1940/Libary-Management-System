package com.mehmethalman.libarymanagementsystem.controller;

import com.mehmethalman.libarymanagementsystem.dto.DtoAuthor;
import com.mehmethalman.libarymanagementsystem.dto.DtoAuthorUI;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface IAuthorController {

    public List<DtoAuthor> findAllAuthors();
    public DtoAuthor saveAuthor(DtoAuthorUI dtoAuthorUI);
    public DtoAuthor findAllByIdAuthor(Long id);
    public DtoAuthor findUpdateByAuthor(Long id, DtoAuthorUI dtoAuthorUI);

}
