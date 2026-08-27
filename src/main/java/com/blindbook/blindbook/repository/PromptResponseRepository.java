package com.blindbook.blindbook.repository;

import com.blindbook.blindbook.model.PromptResponse;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface PromptResponseRepository extends MongoRepository<PromptResponse, String> {

    List<PromptResponse> findByPromptId(String promptId);

    long countByPromptId(String promptId); //cuva koliko prompt responses ima odredjeni prompt po id-ju

    void deleteByPromptId(String promptId); //brise responses za obrisani prompt
}
