package com.myLibrary.LibraryManagementApp.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "members")
public class Member {

    public Member() {
    }

    public Member(Long id, String name, String email, Long phone, List<BorrowRecord> borrowRecord) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.borrowRecord = borrowRecord;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false, unique = true)
    private Long phone;

    @OneToMany(
            mappedBy = "member",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY
    )
    private List<BorrowRecord> borrowRecord;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getPhone() {
        return phone;
    }

    public void setPhone(Long phone) {
        this.phone = phone;
    }

    public List<BorrowRecord> getBorrowRecord() {
        return borrowRecord;
    }

    public void setBorrowRecord(List<BorrowRecord> borrowRecord) {
        this.borrowRecord = borrowRecord;
    }
}
