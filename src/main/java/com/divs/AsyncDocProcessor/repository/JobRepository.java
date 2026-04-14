package com.divs.AsyncDocProcessor.repository;


import org.springframework.data.mongodb.repository.MongoRepository;
import com.divs.AsyncDocProcessor.model.Job;

public interface JobRepository extends MongoRepository<Job, String> {
}
