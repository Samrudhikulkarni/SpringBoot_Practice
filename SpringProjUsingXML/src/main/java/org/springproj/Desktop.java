package org.springproj;

public class Desktop implements  Computer {

    @Override
    public void compile(){
        System.out.println("Overriding Computer by Desktop");
    }
}
