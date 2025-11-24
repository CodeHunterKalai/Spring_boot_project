package com.backend_project.backend_project.repo;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.backend_project.backend_project.model.User;

public interface UserRepo extends MongoRepository<User, String> {
    User findByEmail(String email);
}
