package app.controller;

import app.request.NoteRequest;
import app.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UpdateNoteController {

    private final UserService userService;

    @Autowired
    public UpdateNoteController(UserService userService) {
        this.userService = userService;
    }
    @PutMapping("/note/update/{id}")
    public ResponseEntity<String> updateNote(
            @PathVariable("id") int id,
            @RequestBody NoteRequest updateNoteRequest
    ) {
        userService.updateNoteAndSave(id, updateNoteRequest);

        return ResponseEntity.ok("");
    }

}