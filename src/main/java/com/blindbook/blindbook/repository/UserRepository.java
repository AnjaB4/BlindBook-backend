package com.blindbook.blindbook.repository;

import com.blindbook.blindbook.model.AppUser;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<AppUser, String> {

    AppUser findByEmail(String email);
    AppUser findByUsername(String username);
}
