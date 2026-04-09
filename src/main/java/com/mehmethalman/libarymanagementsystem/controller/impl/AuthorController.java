package com.mehmethalman.libarymanagementsystem.controller.impl;

import com.mehmethalman.libarymanagementsystem.controller.IAuthorController;
import com.mehmethalman.libarymanagementsystem.dto.DtoAuthor;
import com.mehmethalman.libarymanagementsystem.dto.DtoAuthorUI;
import com.mehmethalman.libarymanagementsystem.entities.RootEntity;
import com.mehmethalman.libarymanagementsystem.services.impl.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/rest/api/author")
public class AuthorController extends RestBaseController implements IAuthorController {

    @Autowired
    private AuthorService authorService;

    @GetMapping(path = "/list")
    @Override
    public RootEntity<List<DtoAuthor>> findAllAuthors() {
        return ok(authorService.findAllAuthors());
    }

    @PostMapping("/save")
    @Override
    public RootEntity<DtoAuthor> saveAuthor(@RequestBody DtoAuthorUI dtoAuthorUI) {
        return ok(authorService.saveAuthor(dtoAuthorUI));
    }

    @GetMapping(path = "/list/{id}")
    @Override
    public RootEntity<DtoAuthor> findAllByIdAuthor(@PathVariable(name = "id") Long id) {
        return ok(authorService.findByIdAuthor(id));
    }

    @PutMapping(path = "/update/{id}")
    @Override
    public RootEntity<DtoAuthor> findUpdateByAuthor(@PathVariable(name = "id") Long id, @RequestBody DtoAuthorUI dtoAuthorUI) {
        return ok(authorService.findUpdateAuthor(id, dtoAuthorUI));
    }

}
