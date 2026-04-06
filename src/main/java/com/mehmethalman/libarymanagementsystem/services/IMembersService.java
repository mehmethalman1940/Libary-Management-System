package com.mehmethalman.libarymanagementsystem.services;

import com.mehmethalman.libarymanagementsystem.dto.DtoMemberUI;
import com.mehmethalman.libarymanagementsystem.dto.DtoMembers;

import java.util.List;

public interface IMembersService {

    public List<DtoMembers> getAllMembers();
    public DtoMembers saveMember(DtoMemberUI dtoMemberUI);
    public void deleteMmber(Long id);
    public DtoMembers getByIdMember(Long id);
}
