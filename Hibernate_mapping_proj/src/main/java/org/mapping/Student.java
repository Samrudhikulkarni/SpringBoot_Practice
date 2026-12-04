package org.mapping;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
public class Student {


        @Id
        @Column(name = "s_id")
        private int sid;

        @Column(name = "s_name")
        private String sname;

        @Column(name="admission_date")
        private LocalDate admissionDate;

        @Column(name = "dob")
        private LocalDate dob;

        @Column(name = "phone_no")
        private String phoneNo;

        @Column(name = "address")
        private String address;

//        @OneToOne
//        private Laptop laptop;

//        @OneToMany(mappedBy = "student")
//        private List<Laptop> laptop;

    @ManyToMany
    private List<Laptop> laptop;

        public List<Laptop> getLaptop() {
            return laptop;
        }

        public void setLaptop(List<Laptop> laptop) {
            this.laptop = laptop;
        }

    public int getID(){
            return sid;
        }

        public String getName(){
            return sname;
        }

        public LocalDate getAdmissionDate(){
            return admissionDate;
        }

        public LocalDate getDob() { return dob; }

        public String getPhoneNo() { return phoneNo; }

        public String getAddress() { return address; }


        public void setId(int sid){
            this.sid=sid;
        }

        public void setName(String sname){
            this.sname=sname;
        }

        public void setAdmissionDate(LocalDate admissionDate){
            this.admissionDate=admissionDate;
        }

        public void setDob(LocalDate dob) { this.dob = dob; }

        public void setPhoneNo(String phoneNo) { this.phoneNo = phoneNo;}


        public void setAddress(String address) { this.address = address; }


         @Override
        public String toString() {
            return "Student{" +
                    "sid=" + sid +
                    ", sname='" + sname + '\'' +
                    ", admissionDate=" + admissionDate +
                    ", dob=" + dob +
                    ", phoneNo='" + phoneNo + '\'' +
                    ", address='" + address + '\'' +
                    ", laptop=" + laptop +
                    '}';
        }

    }


