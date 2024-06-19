package app.service;

import app.entity.Notes;
import app.entity.User;
import app.repository.NoteRepository;
import app.repository.UserRepository;
import app.request.NoteRequest;
import app.request.UserRequest;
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

    public void createAndSaveUser(UserRequest userRequest) {
        User user = User.builder().firstName(userRequest.getFirstName()).firstName(userRequest.getFirstName()).
                secondName(userRequest.getSecondName()).emailAddress(userRequest.getEmailAddress()).build();

        userRepository.save(user);
    }

    public void createAndSaveNote(NoteRequest noteRequest) {
        User user = userRepository.findById(noteRequest.getUserId());

        //TODO if user returns a null, then need to return status code to reflect this.

        Notes notes = Notes.builder().user(user).text(noteRequest.getNote()).
                subject(noteRequest.getSubject()).build();

        noteRepository.save(notes);
    }

    public void updateNoteAndSave(int id, NoteRequest updateNoteRequest) {
        //TODO if user returns a null, then need to return status code to reflect this.
        User user = userRepository.findById(updateNoteRequest.getUserId());

        Notes note = noteRepository.findById(id);

        //TODO if user returns a null, then need to return status code to reflect this.
        if (note == null) {
            return;
        }

        note =  Notes.builder().id(id).text(updateNoteRequest.getNote()).user(user).
                subject(updateNoteRequest.getSubject()).build();

        noteRepository.save(note);
    }

    public List<Notes> retrieveAllNotes(int userId) {
        //TODO null checks to see if the below values are returning data

        User user = userRepository.findById(userId);

        List<Notes> notes = noteRepository.findAllByUser(user);

        return notes;
    }

}