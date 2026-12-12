package org.hqldemo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;

public class Main {

    public static void main(String[] args){

//        Laptop l1=new Laptop();
//        l1.setLid(3);
//        l1.setBrand("HP");
//        l1.setModel("XPS");
//        l1.setRAM(32);

        Configuration cfg=new Configuration();
        cfg.addAnnotatedClass(org.hqldemo.Laptop.class);
        cfg.configure();

        SessionFactory sf=cfg.buildSessionFactory();

        Session ss=sf.openSession();
        Transaction tn=ss.beginTransaction();
        //ss.persist(l1);
//        l1=ss.find(Laptop.class,3);

        //Now when we wanted to fetch data we had to use primary key but with help of hql we can fetch name by any properties
//        Query q1=ss.createQuery("from Laptop where brand='Dell'");
//        List<Laptop> lp=q1.getResultList();

//        String brand="Dell";
//        Query q1=ss.createQuery("from Laptop where brand=?1");
//        q1.setParameter(1,brand);
//        List<Laptop> lp=q1.getResultList();

        //see ss.find() runs immediately and returns null if no row exists
        //load()/getReference() used for lazy fetching and if no data found throws EntityNotFoundException
        Laptop l1=ss.getReference(Laptop.class,2);  //Can be used for lazy fetching

        System.out.println(l1);


        tn.commit();
        ss.close();
    }
}
