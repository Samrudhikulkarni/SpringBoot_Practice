package org.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args){

//        Student st=new Student();
//        st.setId(4);
//        st.setName("Priti");
//        st.setAdmissionDate(LocalDate.parse("2022-01-21"));
//        st.setDob(LocalDate.of(2003, 5, 14));
//        st.setPhoneNo("9876543211");
//        st.setAddress("Pune,Maharashtra");
//        System.out.println(st);

        Faculty f=new Faculty();
        f.setF_id(1);
        f.setName("Prof. Priti");
        f.setAllocated_branch("Computer");

        Branches b=new Branches();
        b.setId(2);
        b.setName("Electronics");
        b.setBranchCode("E-01");
        b.setFaculty(f);

        Configuration cf=new Configuration();
        cf.addAnnotatedClass(org.demo.Branches.class);
        cf.configure();

        SessionFactory sf=cf.buildSessionFactory();

        //Can write like this as well
        // SessionFactory sf=new Configuration().addAnnotatedClass(org.demo.Student.class).configure().buildSessionFactory();

        Session ss=sf.openSession();

        //To save/add  Data in database
//       ss.save(st);  //the save,update,delete() methods are removed in Hibernate 7
//
         Transaction ts=ss.beginTransaction();
        ss.persist(b);  //Replaces save() method and use to save/add data in database
        ts.commit();

        //How to fetch Records
//        Student st1=ss.find(Student.class,4);
//        System.out.println(st1);

        //How to update data
//        ss.merge(st);
//        ts.commit();

        //How to delete data
//        st=ss.find(Student.class,5);
//        ss.remove(st);


        ss.close();
        sf.close();


    }
}
