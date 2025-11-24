package com.backend_project.backend_project.repo;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.backend_project.backend_project.model.verification;

public interface VerificationRepo extends MongoRepository<verification, String> {
    verification findByEmail(String email);
}
