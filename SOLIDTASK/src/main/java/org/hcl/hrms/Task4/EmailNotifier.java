package org.hcl.hrms.Task4;

class EmailNotifier implements Notifier {
    @Override
    public void send(String recipient, String message) {
        System.out.println("Real Email to " + recipient + ": " + message);
    }
}