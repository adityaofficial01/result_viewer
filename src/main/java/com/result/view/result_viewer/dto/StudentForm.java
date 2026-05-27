package com.result.view.result_viewer.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StudentForm {

    @NotBlank(message = "Name is required!")
    private String name;
    @NotBlank(message = "Roll number is required!")
    private String rollNumber;
    @Email(message = "Please enter a valid email")
    private String email;
    @NotBlank(message = "Father name is required!")
    private String fatherName;
    private String address;
    private String schoolName;
//    private String profilePic;
    @NotBlank(message = "Standard id required")
    private String standard;
    @NotBlank(message = "DOB is required")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateOfBirth;
    @NotBlank(message = "Genderis required!")
    private String gender;
}
