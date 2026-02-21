package com.airtribe.LibraryManagementSystem.repository;

import com.airtribe.LibraryManagementSystem.entity.LendingRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LendingRecordRepository extends JpaRepository<LendingRecord, Long> {
    List<LendingRecord> findByPatronId(String patronId);

}
