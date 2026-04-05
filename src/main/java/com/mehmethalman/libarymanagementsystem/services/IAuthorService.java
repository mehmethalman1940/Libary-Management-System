package com.mehmethalman.libarymanagementsystem.services;

import com.mehmethalman.libarymanagementsystem.dto.DtoAuthor;
import com.mehmethalman.libarymanagementsystem.dto.DtoAuthorUI;
import com.mehmethalman.libarymanagementsystem.entities.Authors;

import java.util.List;

public interface IAuthorService {
    public List<DtoAuthor> findAllAuthors();
    public DtoAuthor saveAuthor(DtoAuthorUI dtoAuthorUI);
    public DtoAuthor findByIdAuthor(Long id);
    public DtoAuthor findUpdateAuthor(Long id, DtoAuthorUI dtoAuthorUI);
}
