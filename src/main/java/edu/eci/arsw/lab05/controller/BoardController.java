package edu.eci.arsw.lab05.controller;

import edu.eci.arsw.lab05.dto.BoardState;
import edu.eci.arsw.lab05.dto.ClearBoardRequest;
import edu.eci.arsw.lab05.dto.DrawPointRequest;
import edu.eci.arsw.lab05.dto.StrokePoint;
import edu.eci.arsw.lab05.dto.UserSession;
import edu.eci.arsw.lab05.service.BoardService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class BoardController {

    private final BoardService boardService;

    public BoardController(BoardService boardService) {
        this.boardService = boardService;
    }

    @PostMapping("/users")
    @ResponseStatus(HttpStatus.CREATED)
    public UserSession join() {
        return boardService.join();
    }

    @GetMapping("/board")
    public BoardState state() {
        return boardService.getState();
    }

    @PostMapping("/board/points")
    @ResponseStatus(HttpStatus.CREATED)
    public StrokePoint draw(@Valid @RequestBody DrawPointRequest request) {
        return boardService.addPoint(request);
    }

    @PostMapping("/board/clear")
    public BoardState clear(@Valid @RequestBody ClearBoardRequest request) {
        return boardService.clear(request.userId());
    }
}
