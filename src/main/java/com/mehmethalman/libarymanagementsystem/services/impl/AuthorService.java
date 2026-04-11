package com.mehmethalman.libarymanagementsystem.services.impl;

import com.mehmethalman.libarymanagementsystem.dto.DtoAuthor;
import com.mehmethalman.libarymanagementsystem.dto.DtoAuthorUI;
import com.mehmethalman.libarymanagementsystem.entities.Authors;
import com.mehmethalman.libarymanagementsystem.entities.Books;
import com.mehmethalman.libarymanagementsystem.expection.BaseExpection;
import com.mehmethalman.libarymanagementsystem.expection.ErrorMessage;
import com.mehmethalman.libarymanagementsystem.expection.MessageType;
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
        if (authorsList.isEmpty()) {
            throw new BaseExpection(new ErrorMessage(MessageType.NO_RECORD_EXIST, "Sistemde kayıtlı kitap bulunamadı."));
        }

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
        Authors authors= findAuthorEntityById(id);
        DtoAuthor dtoAuthor = new DtoAuthor();
        BeanUtils.copyProperties(authors, dtoAuthor);
        return dtoAuthor;
    }

    @Override
    public DtoAuthor findUpdateAuthor(Long id, DtoAuthorUI dtoAuthorUI) {
        Authors authors = findAuthorEntityById(id);

        authors.setFirstName(dtoAuthorUI.getFirstName());
        authors.setLastName(dtoAuthorUI.getLastName());
        authors.setBirthYear(dtoAuthorUI.getBirthYear());
        authors.setNationality(dtoAuthorUI.getNationality());

        Authors updatedAuthor = authorRepository.save(authors);

        DtoAuthor dtoAuthor = new DtoAuthor();
        BeanUtils.copyProperties(updatedAuthor, dtoAuthor);
        return dtoAuthor;
    }

    private Authors findAuthorEntityById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new BaseExpection(new ErrorMessage(MessageType.NO_RECORD_EXIST, "Yazar ID: " + id)));
    }
}
