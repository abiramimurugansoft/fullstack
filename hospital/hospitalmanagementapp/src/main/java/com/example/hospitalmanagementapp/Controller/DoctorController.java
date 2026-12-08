package com.example.hospitalmanagementapp.Controller;

import com.example.hospitalmanagementapp.Entity.DoctorEntity;
import com.example.hospitalmanagementapp.Service.DoctorService;
import com.example.hospitalmanagementapp.dto.DoctorActivateDto;
import com.example.hospitalmanagementapp.dto.DoctorDto;
import com.example.hospitalmanagementapp.dto.PageResponse;
import com.example.hospitalmanagementapp.myapiresponse.MyApiResponse;
import com.example.hospitalmanagementapp.pojo.DoctorRequest;
import com.example.hospitalmanagementapp.util.PaginationUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/doctor")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @PostMapping
    private ResponseEntity<MyApiResponse<DoctorDto>> addDoctor(@RequestBody
            DoctorRequest doctorRequest) {
        return doctorService.addDoctor(doctorRequest);
    }

    @PutMapping
    private ResponseEntity<MyApiResponse<DoctorDto>> updateDoctor(
            @RequestBody
            DoctorRequest doctorRequest,@RequestParam Long doctorId) {
        return doctorService.updateDoctor(doctorRequest,doctorId);
    }

    @PutMapping("/status")
    private ResponseEntity<MyApiResponse<DoctorActivateDto>> activateInactiveDoctor(
          @RequestParam Long doctorId,@RequestParam Boolean active) {
        return doctorService.activateInactiveDoctor(doctorId,active);
    }



    @GetMapping
    private MyApiResponse<DoctorDto> getDoctorById(
           @RequestParam Long doctorId) {
        return doctorService.getDoctorById(doctorId);
    }

//    search by specialization demo
    @GetMapping("/{specialization}")
    public ResponseEntity<Page<DoctorEntity>> searchBySpecialization(
            @PathVariable String specialization,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ){
        Pageable pageable = PageRequest.of(page,size);
        return ResponseEntity.ok(
                doctorService.searchBySpecialization(specialization,pageable));

    }

//    search by specialization
    @GetMapping("/search/{specialization}")
    public ResponseEntity<PageResponse<DoctorEntity>> searchBySpecialization(
            @PathVariable String specialization,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ){
             Pageable pageable = PaginationUtil.createPageable(page,size,sortBy, direction);
             Page<DoctorEntity> result =
                     doctorService.searchBySpecialization(specialization,pageable);
             return ResponseEntity.ok(PageResponse.from(result));
    }
//    search by name
     @GetMapping("/searchN/{name}")
    public ResponseEntity<PageResponse<DoctorEntity>> searchByDoctorName(
            @PathVariable String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
     ){
        Pageable pageable = PaginationUtil.createPageable(page,size,sortBy,direction);
        Page<DoctorEntity> result =
                doctorService.searchByName(name,pageable);
        return ResponseEntity.ok(PageResponse.from(result));
     }

     @GetMapping("/getAllDoctors")
    public ResponseEntity<PageResponse<DoctorEntity>> getAllDoctors(
                   @RequestParam(defaultValue = "0") int page,
                   @RequestParam(defaultValue = "5") int size,
                   @RequestParam(defaultValue = "name")String sortBy,
                   @RequestParam(defaultValue = "asc") String direction
     ){
        Pageable pageable = PaginationUtil.createPageable(page,size,sortBy,direction);
        Page<DoctorEntity> result = doctorService.getAllDoctors(pageable);
        return ResponseEntity.ok(PageResponse.from(result));
     }

}
