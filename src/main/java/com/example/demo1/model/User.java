package com.example.demo1.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import  com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDate;

// Create model class (Jackson annotations demo)
//Now, let’s create a User model class and use Jackson annotations to customize JSON output
// (ignore fields, rename properties, format dates, etc.).

@JsonInclude(JsonInclude.Include.NON_NULL)

public class User {
    private Integer id;

    @JsonProperty("full_name")
    private String name;

    @JsonIgnore
    private String password;

    @JsonFormat(pattern = "YYYY-MM-dd")
    private LocalDate DOB;

    private String email;

    public User(){}

    public User(Integer id, String name, String password, LocalDate DOB, String email)
    {
        this.id = id;
        this.name = name;
        this.password= password;
        this.DOB = DOB;
        this.email = email;
    }

    public Integer getId(){return id;};
    public void setId (Integer id){this.id =id;};

    public String getName(){return name;};
    public void setName(String name){this.name=name;};

    public String getPassword(){return  password;};
    public void setPassword(String password) {this.password = password;}

    public String getEmail() { return email;};
    public void setEmail(String email) { this.email = email;}

    public LocalDate getDOB() { return DOB;};
    public void setDOB(LocalDate DOB) {this.DOB = DOB;}
}
