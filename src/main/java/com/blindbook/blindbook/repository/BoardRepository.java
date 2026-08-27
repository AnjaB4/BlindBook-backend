package com.blindbook.blindbook.repository;

import com.blindbook.blindbook.model.Board;
import org.springframework.data.mongodb.repository.MongoRepository;


import java.util.List;
import java.util.Optional;

public interface BoardRepository extends MongoRepository<Board, String> {
    Optional<Board> findByUser1IdAndUser2Id(String user1Id, String user2Id);
    Optional<Board> findByUser2IdAndUser1Id(String user1Id, String user2Id);

    List<Board> findByUser1Id(String user1Id);
    List<Board> findByUser2Id(String user2Id);

    List<Board> findByUser1IdOrUser2Id(String user1Id, String user2Id);
}
