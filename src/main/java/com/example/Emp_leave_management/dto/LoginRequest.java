package com.example.Emp_leave_management.dto;

public class LoginRequest {

    private String username;
    private String password;

    public LoginRequest(){}

    // Getter and Setter
    public String getUsername(){
        return username;
    }

    public void setUsername(String username){
        this.username = username;
    }

    public String getPassword(){
        return password;
    }

    public void setPassword(String password){
        this.password = password;
    }
}
