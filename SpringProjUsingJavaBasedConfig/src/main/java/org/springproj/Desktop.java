package org.springproj;

import org.springframework.stereotype.Component;

@Component   //@Component tells spring to make obj of this class
public class Desktop implements Computer{

    public void compile(){
        System.out.println("Compiling by desktop");
    }
}
