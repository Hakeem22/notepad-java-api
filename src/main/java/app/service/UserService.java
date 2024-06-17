package app.service;

import app.entity.Note;
import app.entity.User;
import app.repository.NoteRepository;
import app.repository.UserRepository;
import app.request.NoteRequest;
import app.request.UserRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final NoteRepository noteRepository;

    @Autowired
    public UserService(UserRepository userRepository, NoteRepository noteRepository) {
        this.userRepository = userRepository;
        this.noteRepository = noteRepository;
    }

    public void createAndSaveUser(UserRequest userRequest) {
        User user = User.builder().firstName(userRequest.getFirstName()).firstName(userRequest.getFirstName()).
                secondName(userRequest.getSecondName()).emailAddress(userRequest.getEmailAddress()).build();

        userRepository.save(user);
    }

    public void createAndSaveNote(NoteRequest noteRequest) {
        User user = userRepository.findById(noteRequest.getUserId());

        //TODO if user returns a null, then need to return status code to reflect this.

        Note note = Note.builder().user(user).text(noteRequest.getNote()).subject(noteRequest.getSubject()).build();

        noteRepository.save(note);
    }

}