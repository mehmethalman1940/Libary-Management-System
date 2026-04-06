package com.mehmethalman.libarymanagementsystem.controller.impl;

import com.mehmethalman.libarymanagementsystem.controller.IMembersController;
import com.mehmethalman.libarymanagementsystem.dto.DtoMemberUI;
import com.mehmethalman.libarymanagementsystem.dto.DtoMembers;
import com.mehmethalman.libarymanagementsystem.services.impl.MemberService;
import org.antlr.v4.runtime.atn.ParserATNSimulator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/rest/api/member")
public class MembersController implements IMembersController {

    @Autowired
    private MemberService memberService;

    @GetMapping(path = "/list")
    @Override
    public List<DtoMembers> getAllMembers() {
        return memberService.getAllMembers();
    }

    @PostMapping(path = "/save")
    @Override
    public DtoMembers saveMembers(@RequestBody DtoMemberUI dtoMemberUI) {
        return memberService.saveMember(dtoMemberUI);
    }

    @GetMapping(path = "/list/{id}")
    @Override
    public DtoMembers getByIdMembers(@PathVariable(name = "id")  Long id) {
        return memberService.getByIdMember(id);
    }

    @DeleteMapping(path = "/delete/{id}")
    @Override
    public void deletedMember(@PathVariable(name = "id") Long id) {
        memberService.deleteMmber(id);
    }
}
