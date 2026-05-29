package com.qbank.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.qbank.entity.Test;
import com.qbank.entity.User;

public interface TestRepository extends JpaRepository<Test, Long> {
    List<Test> findByFacultyId(Long facultyId);


}
