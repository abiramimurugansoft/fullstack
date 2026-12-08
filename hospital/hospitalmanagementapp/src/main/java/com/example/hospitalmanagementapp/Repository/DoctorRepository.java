package com.example.hospitalmanagementapp.Repository;

import com.example.hospitalmanagementapp.Entity.DoctorEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<DoctorEntity,Long> {

    Page<DoctorEntity> findBySpecializationIgnoreCaseAndActiveTrue(
            String specialization, Pageable pageable
    );


    Page<DoctorEntity> findByNameContainingIgnoreCaseAndActiveTrue(
            String name, Pageable pageable
    );

    Page<DoctorEntity> findByActiveTrue(Pageable pageable);
}
