package app.request;

import lombok.Getter;

@Getter
public class CreateUserRequest {

    private String firstName;
    private String secondName;
    private String emailAddress;
    private String password;

}