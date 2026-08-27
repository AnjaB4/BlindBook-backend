package com.blindbook.blindbook.repository;

import com.blindbook.blindbook.model.Prompt;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface PromptRepository extends MongoRepository<Prompt, String> {
                                          // mongo repository ima ugradjene crud fje
    List<Prompt> findByBoardId(String boardId);
}
