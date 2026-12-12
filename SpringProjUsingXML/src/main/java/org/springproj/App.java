package org.springproj;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );

//        Coder cd=new Coder();
//        cd.code();  //We don't want to make obj spring will make

        //Spring make obj with help of ApplicationContext/BeanFactory.

        //ClassPathXmlApplicationContext this gets container
        ApplicationContext context=new ClassPathXmlApplicationContext("config.xml");
        //The above  line is responsible to make object it goes to config.xml and check how many times bean tag is written and that many times that class object is created


        // Returns java.lang.Object, requiring an explicit cast to Coder
        Coder obj= (Coder) context.getBean("coder");  //This line just calls object
        Coder obj2=context.getBean("coder", Coder.class); //When we write type we don't need to typecast
        obj.code();

        //2 types of scopes singleton (default) and prototype
        //In prototype how many time getBean() is written that many times obj is created and ApplicationContext line here is not responsible to make obj
//        Coder obj1=(Coder) context.getBean("coder");
//        obj1.code();

        //Setter injection
       // obj.setAge(23);  //Instead we will make in config.xml using property tag
        System.out.println(obj.getAge());  //Set the age in config.xml and get here





    }
}
