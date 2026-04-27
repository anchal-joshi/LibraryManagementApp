package com.myLibrary.LibraryManagementApp.service;

import com.myLibrary.LibraryManagementApp.dto.MemberRequestDTO;
import com.myLibrary.LibraryManagementApp.dto.MemberRespondDTO;
import com.myLibrary.LibraryManagementApp.entity.Member;
import com.myLibrary.LibraryManagementApp.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MemberServices {

    private final MemberRepository memberRepository;

    public MemberServices(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public MemberRespondDTO toRespondDTO(Member member){
        return new MemberRespondDTO(
                member.getId(),
                member.getName(),
                member.getEmail(),
                member.getPhone()
        );
    }

    //Get all members
    public List<MemberRespondDTO>getAllMembers(){
        return memberRepository.findAll()
                .stream()
                .map(this::toRespondDTO)
                .collect(Collectors.toList());
    }

    //get all members by ID
    public MemberRespondDTO getMemberById(Long id){
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Member with this ID doesnt exist"));

        return toRespondDTO(member);
    }
    //create members
    @Transactional
    public MemberRespondDTO createMember(MemberRequestDTO dto){
        if(memberRepository.findByPhone(dto.getPhone()).isPresent()){
            throw new RuntimeException("Member with this phone number already exists");
        }

        Member member = new Member();
        member.setName(dto.getName());
        member.setEmail(dto.getEmail());
        member.setPhone(dto.getPhone());
        Member saved = memberRepository.save(member);
        return toRespondDTO(saved);
    }
    //update members

    @Transactional
    public MemberRespondDTO update(Long id, MemberRequestDTO dto){


        Member existing = memberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Member with this ID doesn't exist"));
        existing.setName(dto.getName());
        existing.setEmail(dto.getEmail());
        existing.setPhone(dto.getPhone());
        Member saved = memberRepository.save(existing);
        return toRespondDTO(saved);
    }
    //delete members

    @Transactional
    public void deleteMember(Long id){
        if(!memberRepository.existsById(id)){
            throw new RuntimeException("Member with this ID doesn't exist");
        }

        memberRepository.deleteById(id);
    }


}
