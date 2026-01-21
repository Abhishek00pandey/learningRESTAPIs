package com.abhishek.pandey.learningRESTAPIs.repository;

import com.abhishek.pandey.learningRESTAPIs.entity.studentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RestController;

@Repository
public interface studentsRepository extends JpaRepository<studentEntity,Long> {


}
