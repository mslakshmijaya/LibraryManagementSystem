package com.airtribe.LibraryManagementSystem.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Patron {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;   //  primary key

    private String name;
    private String email;

    @Column(nullable = false, unique = true)
    private String phone;
    @OneToMany(mappedBy = "patron", cascade = CascadeType.ALL)
    @JsonManagedReference (value = "patron-borrowHistory")    // forward side
    private List<LendingRecord> borrowHistory = new ArrayList<>();

    public List<LendingRecord> getBorrowHistory() {
        return borrowHistory;
    }

    public void setBorrowHistory(List<LendingRecord> borrowHistory) {
        this.borrowHistory = borrowHistory;
    }

    // JPA requires this
    public Patron() {}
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }


}