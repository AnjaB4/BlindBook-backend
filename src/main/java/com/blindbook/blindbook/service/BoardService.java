package com.blindbook.blindbook.service;

import com.blindbook.blindbook.dto.BoardResponseDTO;
import com.blindbook.blindbook.model.AppUser;
import com.blindbook.blindbook.model.Board;
import com.blindbook.blindbook.repository.BoardRepository;
import com.blindbook.blindbook.repository.UserRepository;
import com.blindbook.blindbook.security.CurrentUserService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BoardService {

    private final BoardRepository boardRepository;
    private final UserRepository userRepository;
    private final CurrentUserService currentUserService;

    public BoardService(BoardRepository boardRepository, UserRepository userRepository, CurrentUserService currentUserService) {
        this.boardRepository = boardRepository;
        this.userRepository = userRepository;
        this.currentUserService = currentUserService;
    }

    // TODO provezbaj lambda izraze
    public Board getOrCreateBoard(String otherUserId) {

        AppUser currentUser = currentUserService.getCurrentUser();

        AppUser otherUser = userRepository.findById(otherUserId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Optional<Board> board = boardRepository.findByUser1IdAndUser2Id(currentUser.getId(), otherUser.getId());

        if (board.isPresent()) {
            return board.get();
        }

        Optional<Board> reversed = boardRepository.findByUser2IdAndUser1Id(currentUser.getId(), otherUser.getId());

        if (reversed.isPresent()) {
            return reversed.get();
        }

        Board newBoard = new Board(currentUser.getId(), otherUser.getId());

        return boardRepository.save(newBoard);
    }

    // GET ALL
    public List<BoardResponseDTO> getMyBoards() {

        AppUser currentUser = currentUserService.getCurrentUser();

        List<Board> boards = boardRepository.findByUser1IdOrUser2Id(
                currentUser.getId(),
                currentUser.getId()
        );

        List<BoardResponseDTO> result = new ArrayList<>();

        for (Board board : boards) {
            String otherUserId;

            if (board.getUser1Id().equals(currentUser.getId())) {
                otherUserId = board.getUser2Id();
            } else {
                otherUserId = board.getUser1Id();
            }

            AppUser otherUser = userRepository.findById(otherUserId)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            BoardResponseDTO dto = new BoardResponseDTO(
                    board.getId(),
                    otherUserId,  // izvukli u if-u
                    otherUser.getUsername(),
                    board.getCreatedAt()

            );

            result.add(dto);
        }

        return result;

//        return boardRepository.findByUser1IdOrUser2Id(
//                currentUser.getId(),
//                currentUser.getId()
//        );
    }

    // CREATE new board
    public Board getOrCreateBoardByUsername(String username) {

        AppUser otherUser = userRepository.findByUsername(username);

        if (otherUser == null) {
            throw new RuntimeException("User not found");
        }

        return getOrCreateBoard(otherUser.getId());
    }
}
