package com.security.springSecurity_codesnippet.model;

import jakarta.persistence.Entity;
import lombok.Data;

@Data
public class Authentication_model {
private String username;
private	String password;
}
