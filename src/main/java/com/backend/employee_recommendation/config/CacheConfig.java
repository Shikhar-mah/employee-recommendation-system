package com.backend.employee_recommendation.config;

import org.springframework.boot.cache.autoconfigure.RedisCacheManagerBuilderCustomizer;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.serializer.JdkSerializationRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import java.time.Duration;

@Configuration
@EnableCaching
public class CacheConfig {

    public static final String EMPLOYEES = "employees";
    public static final String EMPLOYEE_SKILLS = "employeeSkills";
//    public static final String PROJECTS = "projects";
//    public static final String PROJECT_SKILLS = "projectSkills";
    public static final String SKILLS = "skills";
//    public static final String RECOMMENDATIONS = "recommendations";

    @Bean
    public RedisCacheConfiguration cacheConfiguration() {
        return RedisCacheConfiguration.defaultCacheConfig()
                .entryTtl(Duration.ofMinutes(10))
                .disableCachingNullValues()
                .serializeKeysWith(
                        RedisSerializationContext.SerializationPair.fromSerializer(
                                new StringRedisSerializer()
                        )
                )
                .serializeValuesWith(
                        RedisSerializationContext.SerializationPair.fromSerializer(
                                new JdkSerializationRedisSerializer()
                        )
                );
    }

    @Bean
    public RedisCacheManagerBuilderCustomizer redisCacheManagerBuilderCustomizer(
            RedisCacheConfiguration baseConfig) {

        return builder -> builder
                .withCacheConfiguration(EMPLOYEES, baseConfig.entryTtl(Duration.ofMinutes(30)))
                .withCacheConfiguration(EMPLOYEE_SKILLS, baseConfig.entryTtl(Duration.ofMinutes(30)))
//                .withCacheConfiguration(PROJECTS, baseConfig.entryTtl(Duration.ofMinutes(20)))
//                .withCacheConfiguration(PROJECT_SKILLS, baseConfig.entryTtl(Duration.ofMinutes(20)))
                .withCacheConfiguration(SKILLS, baseConfig.entryTtl(Duration.ofHours(1)));
//                .withCacheConfiguration(RECOMMENDATIONS, baseConfig.entryTtl(Duration.ofMinutes(5)));
    }
}
