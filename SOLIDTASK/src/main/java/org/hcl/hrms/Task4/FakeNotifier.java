package org.hcl.hrms.Task4;

class FakeNotifier implements Notifier {
    public boolean wasCalled = false;

    @Override
    public void send(String recipient, String message) {
        this.wasCalled = true;
        System.out.println("[TEST] Fake notification logged for " + recipient);
    }
}