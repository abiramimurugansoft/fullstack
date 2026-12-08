package com.example.hospitalmanagementapp.Service;

import com.example.hospitalmanagementapp.Entity.DoctorEntity;
import com.example.hospitalmanagementapp.dto.DoctorActivateDto;
import com.example.hospitalmanagementapp.dto.DoctorDto;
import com.example.hospitalmanagementapp.myapiresponse.MyApiResponse;
import com.example.hospitalmanagementapp.pojo.DoctorRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

public interface DoctorService {

    ResponseEntity<MyApiResponse<DoctorDto>> addDoctor(DoctorRequest doctorRequest);

    ResponseEntity<MyApiResponse<DoctorDto>> updateDoctor(DoctorRequest doctorRequest, Long doctorId);

    MyApiResponse<DoctorDto> getDoctorById(Long doctorId);

    ResponseEntity<MyApiResponse<DoctorActivateDto>> activateInactiveDoctor(Long doctorId, Boolean active);

    Page<DoctorEntity> searchBySpecialization(String specialization, Pageable pageable);

    Page<DoctorEntity> searchByName(String name, Pageable pageable);

    Page<DoctorEntity> getAllDoctors(Pageable pageable);
}
