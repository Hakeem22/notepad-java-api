package app.repository;

import app.entity.Notes;
import app.entity.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NoteRepository extends CrudRepository<Notes, Integer> {
    List<Notes> findAllByUser(User user);
    Notes findById(int id);
}