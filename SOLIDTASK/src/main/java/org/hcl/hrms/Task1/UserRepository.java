package org.hcl.hrms.Task1;

public class UserRepository {

    public void save(String email,String password){

        System.out.println("INSERT INTO USER VALUES" +email + " "+ password);
    }
}
