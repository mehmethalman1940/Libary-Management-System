package com.mehmethalman.libarymanagementsystem.controller.impl;

import com.mehmethalman.libarymanagementsystem.controller.IAuthorController;
import com.mehmethalman.libarymanagementsystem.dto.DtoAuthor;
import com.mehmethalman.libarymanagementsystem.dto.DtoAuthorUI;
import com.mehmethalman.libarymanagementsystem.services.impl.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/rest/api/author")
public class AuthorController implements IAuthorController {

    @Autowired
    private AuthorService authorService;

    @GetMapping(path = "/list")
    @Override
    public List<DtoAuthor> findAllAuthors() {
        return authorService.findAllAuthors();
    }

    @PostMapping("/save")
    @Override
    public DtoAuthor saveAuthor(@RequestBody DtoAuthorUI dtoAuthorUI) {
        return authorService.saveAuthor(dtoAuthorUI);
    }

    @GetMapping(path = "/list/{id}")
    @Override
    public DtoAuthor findAllByIdAuthor(@PathVariable(name = "id") Long id) {
        return authorService.findByIdAuthor(id);
    }

    @PutMapping(path = "/update/{id}")
    @Override
    public DtoAuthor findUpdateByAuthor(@PathVariable(name = "id") Long id, @RequestBody DtoAuthorUI dtoAuthorUI) {
        return authorService.findUpdateAuthor(id, dtoAuthorUI);
    }

}
