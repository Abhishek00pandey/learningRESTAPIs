package com.abhishek.pandey.learningRESTAPIs.DTO;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDTO     {
    private long id;
    private String name;
    private String email;
}
