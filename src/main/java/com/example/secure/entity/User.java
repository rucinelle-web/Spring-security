package com.example.secure.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="Users")
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String userName;
    private  String password;
    private  String role;

    public String getUsername() {
        return userName;
    }
}
