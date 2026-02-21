package com.kalema;

public class Alien {
    private int age;

    public Alien() {
        System.out.println("object created");
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        System.out.println("setter made");
        this.age = age;
    }

    public void code(){
        System.out.println("coding");
    }
}
