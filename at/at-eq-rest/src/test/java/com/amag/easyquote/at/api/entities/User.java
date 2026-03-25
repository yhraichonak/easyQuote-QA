package com.amag.easyquote.at.api.entities;


public class User extends  BasicEntity {

    public String firstName;
    public String lastName;
    public String username;
    public String authToken;
    public String password;
    public String email;

    public User() {
    }
    public User(String email, String password) {
        this.email=email;
        this.password=password;
    }

  public  User withFirstName(String firstNameVal){
       this.firstName=firstName;
       return this;
  }

    public  User withLastName(String lastNameVal){
          this.lastName=lastNameVal;
          return this;
    }

    public  User withEmail(String emailVal){
        this.email=emailVal;
        return this;
    }

    public  User withUsername(String usernameVal){
        this.username=usernameVal;
        return this;
    }
    public  User withPassword(String passwordVal){
        this.password=passwordVal;
        return this;
    }
    public  User withAuthToken(String authTokenVal){
        this.authToken=authTokenVal;
        return this;
    }


}