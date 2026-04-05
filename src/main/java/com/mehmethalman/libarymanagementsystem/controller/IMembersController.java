package com.mehmethalman.libarymanagementsystem.controller;

import com.mehmethalman.libarymanagementsystem.dto.DtoMemberUI;
import com.mehmethalman.libarymanagementsystem.dto.DtoMembers;

import java.util.List;

public interface IMembersController {

    public List<DtoMembers> getAllMembers();
    public DtoMembers saveMembers(DtoMemberUI dtoMemberUI);
}
