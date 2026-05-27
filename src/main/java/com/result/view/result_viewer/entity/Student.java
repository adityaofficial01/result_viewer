package com.result.view.result_viewer.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    @Id
    private  String id;
    private String name;
    private String rollNumber;
    private String email;
    private String fathersName;
    @Column(length = 1000)
    private String address;
    private String profilePic;
    private String standard;
    private LocalDate dateOfBirth;
    private String gender;

//    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<Mark> marks =  new ArrayList<>();

}
