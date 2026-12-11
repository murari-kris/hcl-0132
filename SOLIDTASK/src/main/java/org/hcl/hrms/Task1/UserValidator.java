package org.hcl.hrms.Task1;

public class UserValidator {

    public void validate(String email,String password){

        if(email==null || !email.contains("@")){
            throw new IllegalArgumentException("Invalid email");
        }

        if(password==null || password.length()<8){
            throw new IllegalArgumentException("password is too short");
        }
    }

}
