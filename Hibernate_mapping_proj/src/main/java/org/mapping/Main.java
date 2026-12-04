package org.mapping;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.sql.DriverManager;
import java.time.LocalDate;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        Laptop l1=new Laptop();
        l1.setLid(1);
        l1.setBrand("Apple");
        l1.setModel("MacBook Neo");
        l1.setRAM(16);


        Laptop l2=new Laptop();
        l2.setLid(2);
        l2.setBrand("Dell");
        l2.setModel("Inspiron");
        l2.setRAM(16);

        Student st=new Student();
        st.setId(6);
        st.setName("Priya");
        st.setAdmissionDate(LocalDate.parse("2022-01-21"));
        st.setDob(LocalDate.of(2003, 5, 18));
        st.setPhoneNo("9876843211");
        st.setAddress("Pune,Maharashtra");
        st.setLaptop(Arrays.asList(l1,l2));
        System.out.println(st);

        Student st2=new Student();
        st2.setId(7);
        st2.setName("Shriya");
        st2.setAdmissionDate(LocalDate.parse("2022-01-21"));
        st2.setDob(LocalDate.of(2003, 8, 18));
        st2.setPhoneNo("9886843211");
        st2.setAddress("Pune,Maharashtra");
        st2.setLaptop(Arrays.asList(l1,l2));
        System.out.println(st);

        l1.setStudent(Arrays.asList(st,st2));
        l2.setStudent(Arrays.asList(st2));


        Configuration cf = new Configuration();
        cf.addAnnotatedClass(org.mapping.Laptop.class);
        cf.addAnnotatedClass(org.mapping.Student.class);
        cf.configure();

        SessionFactory sf = cf.buildSessionFactory();
        Session ss = sf.openSession();

        Transaction ts=ss.beginTransaction();
        ss.persist(st);
        ss.persist(st2);
        ss.persist(l1);
        ss.persist(l2);
        ts.commit();
    }
}