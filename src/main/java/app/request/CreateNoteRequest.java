package app.request;

import lombok.Getter;

@Getter
public class CreateNoteRequest {

    private int userId;
    private String subject;
    private String note;

}