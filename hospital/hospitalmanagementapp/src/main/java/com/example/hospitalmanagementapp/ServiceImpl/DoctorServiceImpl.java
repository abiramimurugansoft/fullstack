package com.example.hospitalmanagementapp.ServiceImpl;

import com.example.hospitalmanagementapp.Entity.DoctorEntity;
import com.example.hospitalmanagementapp.Repository.DoctorRepository;
import com.example.hospitalmanagementapp.Service.DoctorService;
import com.example.hospitalmanagementapp.dto.DoctorActivateDto;
import com.example.hospitalmanagementapp.dto.DoctorDto;
import com.example.hospitalmanagementapp.myapiresponse.MyApiResponse;
import com.example.hospitalmanagementapp.pojo.DoctorRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class DoctorServiceImpl implements DoctorService {

    @Autowired
    DoctorRepository doctorRepository;

    @Override
    public ResponseEntity<MyApiResponse<DoctorDto>> addDoctor(DoctorRequest doctorRequest) {
        DoctorEntity doctorEntity = new DoctorEntity();
        doctorEntity.setName(doctorRequest.getName());
        doctorEntity.setSpecialization( doctorRequest.getSpecialization() );
        doctorEntity.setEmail( doctorRequest.getEmail() );
        doctorEntity.setPhoneNumber( doctorRequest.getPhoneNumber() );
        doctorEntity.setExperience( doctorRequest.getExperience() );
        doctorEntity.setConsultationFee( doctorRequest.getConsultationFee() );
        doctorEntity.setAvailable( doctorRequest.getAvailable() );
        doctorEntity.setCreatedAt(LocalDateTime.now());
        doctorRepository.save( doctorEntity );

        DoctorDto doctorDto = new DoctorDto();
        doctorDto.setId( doctorEntity.getId() );
        doctorDto.setName(doctorEntity.getName());
        doctorDto.setSpecialization( doctorRequest.getSpecialization() );
        doctorDto.setEmail( doctorRequest.getEmail() );
        doctorDto.setPhoneNumber( doctorRequest.getPhoneNumber() );
        doctorDto.setExperience( doctorRequest.getExperience() );
        doctorDto.setConsultationFee( doctorRequest.getConsultationFee() );
        doctorDto.setAvailable( doctorRequest.getAvailable());

        MyApiResponse<DoctorDto> myApiResponse = new MyApiResponse<>(
                true,"Doctor saved successfully",doctorDto
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(myApiResponse);

    }

    @Override
    @CachePut(value="Product_cache",key="#result.id()")
    public ResponseEntity<MyApiResponse<DoctorDto>>
          updateDoctor(DoctorRequest doctorRequest, Long doctorId) {

        DoctorEntity doctorEntity = doctorRepository.findById(doctorId).get();
        doctorEntity.setName(doctorRequest.getName());
        doctorEntity.setSpecialization(doctorRequest.getSpecialization());
        doctorEntity.setEmail( doctorRequest.getEmail() );
        doctorEntity.setPhoneNumber( doctorRequest.getPhoneNumber() );
        doctorEntity.setExperience( doctorRequest.getExperience() );
        doctorEntity.setConsultationFee( doctorRequest.getConsultationFee() );
        doctorEntity.setAvailable( doctorRequest.getAvailable() );
        doctorEntity.setUpdatedAt(LocalDateTime.now());
        doctorRepository.save( doctorEntity );

        DoctorDto doctorDto = new DoctorDto();
        doctorDto.setId( doctorEntity.getId() );
        doctorDto.setName(doctorEntity.getName());
        doctorDto.setSpecialization( doctorRequest.getSpecialization() );
        doctorDto.setEmail( doctorRequest.getEmail() );
        doctorDto.setPhoneNumber( doctorRequest.getPhoneNumber() );
        doctorDto.setExperience( doctorRequest.getExperience() );
        doctorDto.setConsultationFee( doctorRequest.getConsultationFee() );
        doctorDto.setAvailable( doctorRequest.getAvailable());

        MyApiResponse<DoctorDto> myApiResponse = new MyApiResponse<>(
                true,"Doctor updated successfully",doctorDto
        );

        return ResponseEntity.status(HttpStatus.OK).body(myApiResponse);
    }

    @Override
    @Cacheable(value="doctor_entity",key="#doctorId")
    public MyApiResponse<DoctorDto> getDoctorById(Long doctorId) {
        DoctorEntity doctorEntity = doctorRepository.findById(doctorId).get();
        simulateSlowDbcall();
        DoctorDto doctorDto = new DoctorDto();
        doctorDto.setId( doctorEntity.getId() );
        doctorDto.setName(doctorEntity.getName());
        doctorDto.setSpecialization( doctorEntity.getSpecialization() );
        doctorDto.setEmail( doctorEntity.getEmail() );
        doctorDto.setPhoneNumber( doctorEntity.getPhoneNumber() );
        doctorDto.setExperience( doctorEntity.getExperience() );
        doctorDto.setConsultationFee( doctorEntity.getConsultationFee() );
        doctorDto.setAvailable( doctorEntity.getAvailable());

        MyApiResponse<DoctorDto> myApiResponse = new MyApiResponse<>(
                true,"Doctor get by id successfully",doctorDto
        );

        return myApiResponse;
//        return ResponseEntity.status(HttpStatus.OK).body(myApiResponse);

    }

    @Override
    public ResponseEntity<MyApiResponse<DoctorActivateDto>> activateInactiveDoctor(Long doctorId,Boolean active) {
        DoctorEntity doctorEntity = doctorRepository.findById(doctorId).get();
        System.out.println("iss"+active);
        doctorEntity.setActive( active );
        doctorRepository.save( doctorEntity );

        String message = active
                ? "Doctor activated successfully"
                : "Doctor deactivated successfully";
        DoctorActivateDto doctorDto = new DoctorActivateDto();
        doctorDto.setActive( active );

        MyApiResponse<DoctorActivateDto> myApiResponse = new MyApiResponse<>(
                true,message,doctorDto
        );

        return ResponseEntity.status(HttpStatus.OK).body(myApiResponse);

    }

    @Override
    public Page<DoctorEntity> searchBySpecialization(String specialization, Pageable pageable) {
        simulateSlowDbcall();
        return doctorRepository
                .findBySpecializationIgnoreCaseAndActiveTrue(specialization, pageable);
    }

    @Override
    public Page<DoctorEntity> searchByName(String name, Pageable pageable) {
        simulateSlowDbcall();
        return doctorRepository
                .findByNameContainingIgnoreCaseAndActiveTrue(name,pageable);
    }

    @Override
    @Cacheable(value="doctor_entity", key="#pageable")
    public Page<DoctorEntity> getAllDoctors(Pageable pageable) {
        simulateSlowDbcall();
        return doctorRepository.findByActiveTrue(pageable);
    }

//    Simulates a slow databse call(e.g.,Complex query,remote DB
     private void simulateSlowDbcall(){
        try{
            Thread.sleep(500);//500 ms artificial delay
        }catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }
     }
}
