package com.example.spring_kafka.Model;

import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class User {
    
    private int id;
    private String firstname;
    private String lastname;
}
