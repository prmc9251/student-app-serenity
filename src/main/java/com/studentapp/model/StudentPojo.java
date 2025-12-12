package com.studentapp.model;

import lombok.Getter;

import java.util.List;

/**
 * Created by Jay
 */
@Getter
public class StudentPojo {

    private String firstName;
    private String lastName;
    private String email;
    private String programme;
    private List<String> courses;

}
