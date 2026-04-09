package com.mehmethalman.libarymanagementsystem.services.impl;

import com.mehmethalman.libarymanagementsystem.dto.DtoBook;
import com.mehmethalman.libarymanagementsystem.dto.DtoMemberUI;
import com.mehmethalman.libarymanagementsystem.dto.DtoMembers;
import com.mehmethalman.libarymanagementsystem.entities.Members;
import com.mehmethalman.libarymanagementsystem.repository.MemberRepository;
import com.mehmethalman.libarymanagementsystem.services.IMembersService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class MemberService implements IMembersService {
    @Autowired
    private MemberRepository memberRepository;

    @Override
    public List<DtoMembers> getAllMembers() {
        List<Members> membersList = memberRepository.findAll();
        List<DtoMembers> dtoMembersList = new ArrayList<>();

        for (Members members: membersList){
            DtoMembers dtoMembers = new DtoMembers();
            BeanUtils.copyProperties(members, dtoMembers);
            dtoMembersList.add(dtoMembers);
        }
        return dtoMembersList;
    }

    @Override
    public DtoMembers saveMember(DtoMemberUI dtoMemberUI) {
        Members members = new Members();
        DtoMembers dtoMembers = new DtoMembers();
        BeanUtils.copyProperties(dtoMemberUI ,members);
        Members members1 = memberRepository.save(members);
        BeanUtils.copyProperties(members1, dtoMembers);
        return dtoMembers;
    }

    @Override
    public void deleteMmber(Long id) {
        Optional<Members> optionalMembers = memberRepository.findById(id);
        if (optionalMembers.isPresent()){
            memberRepository.delete(optionalMembers.get());
        }
    }

    @Override
    public DtoMembers getByIdMember(Long id) {
        Optional<Members> optionalMembers = memberRepository.findById(id);
        if (optionalMembers.isPresent()){
            DtoMembers dtoMembers = new DtoMembers();
            Members members = optionalMembers.get();
            BeanUtils.copyProperties(members, dtoMembers);
            return  dtoMembers;
        }
        return null;
    }
}
