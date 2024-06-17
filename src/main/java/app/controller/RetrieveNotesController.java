package app.controller;

import app.entity.Notes;
import app.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class RetrieveNotesController {

    private final UserService userService;

    @Autowired
    public RetrieveNotesController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping(value = "/note/retrieve/{userId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Notes>> createNote(@PathVariable("userId") int userId) {
        List<Notes> notes = userService.retrieveAllNotes(userId);
        return ResponseEntity.ok(notes);
    }

}
