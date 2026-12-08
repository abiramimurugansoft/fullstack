package com.example.hospitalmanagementapp.util;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

public class PaginationUtil {
    private PaginationUtil(){}

    public static Pageable createPageable(
            int page,
            int size,
            String sortBy,
            String direction
    ){
        if(page < 0){
            throw new IllegalArgumentException(
                    "Page number cannot be negative"
            );
        }

        if(size < 1 || size >100){
            throw new IllegalArgumentException(
                    "Page size must be between 1 and 100"
            );
        }

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        return PageRequest.of(page,size,sort);
    }
}