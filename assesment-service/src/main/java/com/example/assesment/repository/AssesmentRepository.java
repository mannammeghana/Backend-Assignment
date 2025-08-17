package com.example.assesment.repository;

import com.example.assesment.model.Assesment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssesmentRepository extends JpaRepository<Assesment, Long> {
}
