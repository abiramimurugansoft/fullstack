package com.example.hospitalmanagementapp.config;
//

import org.springframework.cache.interceptor.KeyGenerator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

////public class DynamickeyGenerator {
////}
//import org.springframework.cache.interceptor.KeyGenerator;
//import org.springframework.stereotype.Component;
//
//import java.lang.reflect.Field;
//import java.lang.reflect.Method;
//
//import jakarta.persistence.Id;
//import jakarta.persistence.EmbeddedId;
//
//
//@Component("dynamicKeyGenerator")
//public class DynamicKeyGenerator implements KeyGenerator {
//
//    @Override
//    public Object generate(
//            Object target,
//            Method method,
//            Object... params) {
//
//        Object entity = params[0];
//
//        if (entity == null) {
//            throw new IllegalArgumentException("Entity cannot be null");
//        }
//
//        Class<?> entityClass = entity.getClass();
//
//        for (Field field : entityClass.getDeclaredFields()) {
//
//            if (field.isAnnotationPresent(Id.class) ||
//                    field.isAnnotationPresent(EmbeddedId.class)) {
//
//                try {
//                    field.setAccessible(true);
//                    return field.get(entity);
//
//                } catch (IllegalAccessException e) {
//                    throw new RuntimeException(e);
//                }
//            }
//        }
//
//        throw new IllegalArgumentException("Primary key not found");
//    }
//}

