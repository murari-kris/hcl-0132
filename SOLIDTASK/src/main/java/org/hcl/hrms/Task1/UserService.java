package org.hcl.hrms.Task1;

public class UserService {

    private  final  UserValidator userValidator=new UserValidator();
    private  final UserRepository userRepository=new UserRepository();
    private final EmailNotifier emailNotifier=new EmailNotifier();

    public void register(String email,String password){
        userValidator.validate(email,password);
        userRepository.save(email,password);

        emailNotifier.sentWelcomeEmail(email);
    }

}
