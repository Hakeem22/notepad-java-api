package app.controller;

import app.request.CreateNoteRequest;
import app.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/note/create")
public class CreateNoteController {

    private final UserService userService;

    @Autowired
    public CreateNoteController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<String> createNote(@RequestBody CreateNoteRequest createNoteRequest) {
        userService.createAndSaveNote(createNoteRequest);

        return ResponseEntity.ok("");
    }

}