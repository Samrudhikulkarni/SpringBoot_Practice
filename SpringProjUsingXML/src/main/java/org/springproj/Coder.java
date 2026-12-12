package org.springproj;

public class Coder {

    //Made reference but if we write like this we will get null pointer exception
    //So we will write Laptop lap=new Laptop();
    //But we don't want to make obj like this as we are using spring we never create obj
    //We will inject it by using property tag in config.xml
//    Laptop lap;
//
//    public Laptop getLap() {
//        return lap;
//    }
//    public void setLap(Laptop lap) {
//        this.lap = lap;
//    }

    Computer comp;

    public Computer getComp() {
        return comp;
    }

    public void setComp(Computer comp) {
        this.comp = comp;
    }

    int age;
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        System.out.println("Setter called");
        this.age = age;
    }

    public Coder(int age,Computer comp){
        //For constructor injection we use <constructor args> in config.xml
        this.age=age;
//        this.lap=lap;
    }

    public Coder(){}


    public void code(){
        System.out.println("Coding");
//        lap.compile();
        comp.compile();
    }
}
