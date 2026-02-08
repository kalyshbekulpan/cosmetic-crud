package com.example.cosmetic.model.dto;

import lombok.*;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDTO {
    private long id;
    private  String firstName;
    private String lastName;
    private int age;
}