package org.hcl.hrms.Task4;

import org.hcl.hrms.Task1.UserRepository;
import org.hcl.hrms.Task1.UserValidator;

class UserService {
    private final UserValidator validator;
    private final UserRepository repository;
    private final Notifier notifier;

    public UserService(UserValidator validator, UserRepository repository, Notifier notifier) {
        this.validator = validator;
        this.repository = repository;
        this.notifier = notifier;
    }

    public void register(String email, String password) {
        validator.validate(email, password);
        repository.save(email, password);
        notifier.send(email, "Welcome!");
    }
}