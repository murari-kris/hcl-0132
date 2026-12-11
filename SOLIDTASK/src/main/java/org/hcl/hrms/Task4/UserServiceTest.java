package org.hcl.hrms.Task4;

import org.hcl.hrms.Task1.UserRepository;
import org.hcl.hrms.Task1.UserValidator;

public class UserServiceTest {
    public static void main(String[] args) {
        FakeNotifier fakeNotifier = new FakeNotifier();
        UserService service = new UserService(new UserValidator(), new UserRepository(), fakeNotifier);

        service.register("test@example.com", "secret123");
        System.out.println("Notification triggered: " + fakeNotifier.wasCalled); // true
    }
}