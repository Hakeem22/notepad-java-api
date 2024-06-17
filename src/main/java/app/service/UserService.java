package app.service;

import app.entity.Notes;
import app.entity.User;
import app.repository.NoteRepository;
import app.repository.UserRepository;
import app.request.CreateNoteRequest;
import app.request.CreateUserRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final NoteRepository noteRepository;

    @Autowired
    public UserService(UserRepository userRepository, NoteRepository noteRepository) {
        this.userRepository = userRepository;
        this.noteRepository = noteRepository;
    }

    public void createAndSaveUser(CreateUserRequest createUserRequest) {
        User user = User.builder().firstName(createUserRequest.getFirstName()).firstName(createUserRequest.getFirstName()).
                secondName(createUserRequest.getSecondName()).emailAddress(createUserRequest.getEmailAddress()).build();

        userRepository.save(user);
    }

    public void createAndSaveNote(CreateNoteRequest createNoteRequest) {
        User user = userRepository.findById(createNoteRequest.getUserId());

        //TODO if user returns a null, then need to return status code to reflect this.

        Notes notes = Notes.builder().user(user).text(createNoteRequest.getNote()).subject(createNoteRequest.getSubject()).build();

        noteRepository.save(notes);
    }

    public List<Notes> retrieveAllNotes(int userId) {
        //TODO null checks to see if the below values are returning data

        User user = userRepository.findById(userId);

        List<Notes> notes = noteRepository.findAllByUser(user);

        return notes;
    }

}