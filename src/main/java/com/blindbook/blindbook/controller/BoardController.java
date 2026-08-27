package com.blindbook.blindbook.controller;

import com.blindbook.blindbook.dto.BoardResponseDTO;
import com.blindbook.blindbook.model.Board;
import com.blindbook.blindbook.service.BoardService;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/boards")
public class BoardController {

    private final BoardService boardService;

    public BoardController(BoardService boardService) {
        this.boardService = boardService;
    }

    @PostMapping
    public Board createOrGetBoard(@RequestParam String otherUserId) {
        return boardService.getOrCreateBoard(otherUserId);
    }

    @GetMapping
    public List<BoardResponseDTO> getMyBoards() {
        return boardService.getMyBoards();
    }

    // kreiranje nove table sa username-om
    @PostMapping("/by-username")
    public Board createOrGetBoardByUsername(@RequestParam String username) {
        return boardService.getOrCreateBoardByUsername(username);
    }
}
