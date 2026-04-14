package com.divs.AsyncDocProcessor.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.divs.AsyncDocProcessor.model.User;

public interface UserRepository extends MongoRepository<User, String> {
}
