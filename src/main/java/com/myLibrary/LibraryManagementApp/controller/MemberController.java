package com.myLibrary.LibraryManagementApp.controller;

import com.myLibrary.LibraryManagementApp.dto.MemberRequestDTO;
import com.myLibrary.LibraryManagementApp.dto.MemberRespondDTO;
import com.myLibrary.LibraryManagementApp.service.MemberServices;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    private final MemberServices memberServices;

    public MemberController(MemberServices memberServices) {
        this.memberServices = memberServices;
    }

    @GetMapping
    public ResponseEntity<List<MemberRespondDTO>>getAllMembers(){
        return ResponseEntity.ok(memberServices.getAllMembers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MemberRespondDTO>getMemberById(@PathVariable Long id){
        return ResponseEntity.ok(memberServices.getMemberById(id));
    }

    @PostMapping
    public ResponseEntity<MemberRespondDTO>create(
            @Valid @RequestBody MemberRequestDTO dto
    ){
        MemberRespondDTO member = memberServices.createMember(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(member);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MemberRespondDTO>update(
            @PathVariable Long id,
            @Valid @RequestBody MemberRequestDTO dto){
        MemberRespondDTO member = memberServices.update(id, dto);
        return ResponseEntity.ok(member);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String>delete(@PathVariable Long id){
        memberServices.deleteMember(id);
        return ResponseEntity.ok("Member deleted@");
    }
}
