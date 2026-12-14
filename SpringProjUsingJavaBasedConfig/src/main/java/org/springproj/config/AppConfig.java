package org.springproj.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.*;
import org.springproj.Coder;
import org.springproj.Computer;
import org.springproj.Desktop;
import org.springproj.Laptop;

@Configuration
@ComponentScan("org.springproj")  //It tells spring to scan component and check @Component is present on top of that classes to register as beans
public class AppConfig {



    //Example of Autowire
    //Qualifier used to refer to object we want to refer to bcz Computer is implemented by Laptop and Desktop as well and we have both bean created
    //If we don't specify any Qualifier name it gives error as No qualifying bean of type 'org.springproj.Computer' available
    //    @Bean
//    public Coder coding(@Qualifier("desk") Computer comp){
//        Coder obj=new Coder();
//        obj.setAge(24);
//        obj.setComp(comp);
//        return obj;
//    }


    //@Bean with name we can give multiple names to bean
//    @Bean(name={"desktop1","desk1"})
    //@Scope("prototype") with the help of prototype we can create multiple objects
//    @Bean
//    public Desktop desk(){
//        return new Desktop();
//    }
//
//    @Bean
//    @Primary  //Used to set this primary so that if qualifier is not given it will take primary one object
//    public Laptop laptop(){
//        return new Laptop();
//    }
}
