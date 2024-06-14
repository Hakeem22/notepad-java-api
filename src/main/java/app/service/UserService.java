package app.service;

import app.entity.User;
import app.repository.UserRepository;
import app.request.UserRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void createAndSaveUser(UserRequest userRequest) {
        User user = User.builder().firstName(userRequest.getFirstName()).firstName(userRequest.getFirstName()).
                secondName(userRequest.getSecondName()).emailAddress(userRequest.getEmailAddress()).build();

        userRepository.save(user);
    }

}