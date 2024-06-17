package app.request;

import lombok.Getter;

@Getter
public class NoteRequest {

    private int userId;
    private String subject;
    private String note;

}