package org.hcl.hrms.Task3;

public class Spparow implements Bird,Flyable{
    @Override
    public void eat() {
        System.out.println("spparow can eat");
    }

    @Override
    public void fly() {
        System.out.println("spparow can fly");
    }
}
