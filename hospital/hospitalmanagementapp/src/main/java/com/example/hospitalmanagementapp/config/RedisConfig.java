package com.example.hospitalmanagementapp.config;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.cache.annotation.EnableCaching;

import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.serializer.GenericJacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import tools.jackson.databind.DeserializationFeature;

import tools.jackson.databind.jsontype.BasicPolymorphicTypeValidator;

import java.time.Duration;
import java.util.List;

@Configuration
@EnableCaching
public class RedisConfig {

    @Bean
    public RedisCacheManager cacheManager(
            RedisConnectionFactory connectionFactory) {

        // Allow only application, Spring Data and Java collection types
        BasicPolymorphicTypeValidator validator =
                BasicPolymorphicTypeValidator.builder()
                        .allowIfSubType("com.example.hospitalmanagementapp.")
                        .allowIfSubType("org.springframework.data.domain.")
                        .allowIfSubType("java.math.")
                        .allowIfSubType("java.time.")
                        .allowIfSubType("java.util.")
                        .build();

        // Jackson 3 Redis serializer
        GenericJacksonJsonRedisSerializer serializer =
                GenericJacksonJsonRedisSerializer.builder()

                        // Enable type information for deserialization
                        .enableDefaultTyping(validator)

                        // Register pagination MixIns
                        .customize(mapperBuilder -> {
                            mapperBuilder.addMixIn(
                                    PageImpl.class,
                                    PageImplMixIn.class
                            );

                            mapperBuilder.addMixIn(
                                    PageRequest.class,
                                    PageRequestMixIn.class
                            );

                            mapperBuilder.addMixIn(
                                    Sort.class,
                                    SortMixIn.class
                            );

                            mapperBuilder.disable(
                                    DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES
                            );
                        })

                        .build();

        // Redis cache configuration
        RedisCacheConfiguration config =
                RedisCacheConfiguration.defaultCacheConfig()

                        // Cache expiration: 10 minutes
                        .entryTtl(Duration.ofMinutes(10))

                        // String keys
                        .serializeKeysWith(
                                RedisSerializationContext.SerializationPair
                                        .fromSerializer(
                                                new StringRedisSerializer()
                                        )
                        )

                        // Jackson 3 JSON values
                        .serializeValuesWith(
                                RedisSerializationContext.SerializationPair
                                        .fromSerializer(serializer)
                        )

                        // Do not cache null values
                        .disableCachingNullValues();

        return RedisCacheManager.builder(connectionFactory)
                .cacheDefaults(config)
                .build();
    }

    // PageImpl MixIn
    @JsonIgnoreProperties(ignoreUnknown = true)
    private abstract static class PageImplMixIn<T> {

        @JsonCreator
        public PageImplMixIn(
                @JsonProperty("content") List<T> content,
                @JsonProperty("pageable") Pageable pageable,
                @JsonProperty("totalElements") long total) {
        }
    }

    // PageRequest MixIn
    @JsonIgnoreProperties(ignoreUnknown = true)
    private abstract static class PageRequestMixIn {

        @JsonCreator
        public PageRequestMixIn(
                @JsonProperty("pageNumber") int page,
                @JsonProperty("pageSize") int size,
                @JsonProperty("sort") Sort sort) {
        }
    }

    // Sort MixIn
    @JsonIgnoreProperties(ignoreUnknown = true)
    private abstract static class SortMixIn {

        @JsonCreator
        public SortMixIn(
                @JsonProperty("orders") List<Sort.Order> orders) {
        }
    }
}
