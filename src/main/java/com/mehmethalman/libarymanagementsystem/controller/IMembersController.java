package com.mehmethalman.libarymanagementsystem.controller;

import com.mehmethalman.libarymanagementsystem.dto.DtoMemberUI;
import com.mehmethalman.libarymanagementsystem.dto.DtoMembers;
import com.mehmethalman.libarymanagementsystem.entities.RootEntity;

import java.util.List;

public interface IMembersController {

    public RootEntity<List<DtoMembers>> getAllMembers();
    public RootEntity<DtoMembers> saveMembers(DtoMemberUI dtoMemberUI);
    public RootEntity<DtoMembers> getByIdMembers(Long id);
    public void  deletedMember(Long id);
}
