package org.springproj;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Coder {

    @Autowired
    @Qualifier("laptop")
    Computer comp;

    public Computer getComp() {
        return comp;
    }

    public void setComp(Computer comp) {
        this.comp = comp;
    }

    @Value("24")        //To specify value of the variable
    int age;
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        System.out.println("Setter called");
        this.age = age;
    }

    public Coder(int age,Computer comp){
        this.age=age;
//        this.lap=lap;
    }

    public Coder(){}


    public void code(){
        System.out.println("Coding");
        comp.compile();
    }
}
