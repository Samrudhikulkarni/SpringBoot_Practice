package org.springproj;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springproj.config.AppConfig;


public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);

        //desk is method name specified in AppConfig file
//        Desktop dt=context.getBean("desk",Desktop.class);
//        Desktop dt=context.getBean(Desktop.class);
//        dt.compile();

        //We the help of the getBean and using prototype scope we can make as many objects we want
//        Desktop dt1=context.getBean(Desktop.class);
//        dt.compile();

        Coder cd1=context.getBean(Coder.class);
        System.out.println(cd1.getAge());   //24
        cd1.code();

    }
}
