package com.mehmethalman.libarymanagementsystem.services.impl;

import com.mehmethalman.libarymanagementsystem.dto.DtoAuthor;
import com.mehmethalman.libarymanagementsystem.dto.DtoAuthorUI;
import com.mehmethalman.libarymanagementsystem.entities.Authors;
import com.mehmethalman.libarymanagementsystem.repository.AuthorRepository;
import com.mehmethalman.libarymanagementsystem.services.IAuthorService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AuthorService implements IAuthorService {

    @Autowired
    private AuthorRepository authorRepository;

    @Override
    public List<DtoAuthor> findAllAuthors() {

        List<DtoAuthor> dtoAuthors = new ArrayList<>();
        List<Authors> authorsList = authorRepository.findAllAuthorsNative();

        for (Authors authors: authorsList){
            DtoAuthor dtoAuthor = new DtoAuthor();
            BeanUtils.copyProperties(authors,dtoAuthor);
            dtoAuthors.add(dtoAuthor);
        }
        return dtoAuthors;
    }

    @Override
    public DtoAuthor saveAuthor(DtoAuthorUI dtoAuthorUI) {
        Authors authors = new Authors();
        DtoAuthor dtoAuthor = new DtoAuthor();
        BeanUtils.copyProperties(dtoAuthorUI, authors);
        Authors authors1 = authorRepository.save(authors);
        BeanUtils.copyProperties(authors1, dtoAuthor);
        return dtoAuthor;
    }

    @Override
    public DtoAuthor findByIdAuthor(Long id) {
        Optional<Authors> optionalAuthor = authorRepository.findById(id);

        if (optionalAuthor.isPresent()) {
            Authors dbAuthor = optionalAuthor.get();
            DtoAuthor dtoAuthor = new DtoAuthor();
            BeanUtils.copyProperties(dbAuthor, dtoAuthor);

            return dtoAuthor;
        }
        return null;
    }

    @Override
    public DtoAuthor findUpdateAuthor(Long id, DtoAuthorUI dtoAuthorUI) {
        DtoAuthor dtoAuthor = new DtoAuthor();
        Optional<Authors> optionalAuthor = authorRepository.findById(id);
        if (optionalAuthor.isPresent()){
            Authors authors = optionalAuthor.get();
            authors.setFirstName(dtoAuthorUI.getFirstName());
            authors.setLastName(dtoAuthorUI.getLastName());
            authors.setBirthYear(dtoAuthorUI.getBirthYear());
            authors.setNationality(dtoAuthorUI.getNationality());

            Authors dbAuthors = authorRepository.save(authors);
            BeanUtils.copyProperties(dbAuthors, dtoAuthor);
            return dtoAuthor;
        }
        return null;
    }
}
