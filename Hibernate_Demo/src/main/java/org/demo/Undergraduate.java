package org.demo;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name="UGDemo")  //To change name of table
public class Undergraduate {

    @Id
    private int ug_id;

    @Column(name="ug_fullName")  //To change column name
    private String ug_name;
    private LocalDate admission_date;

    @Transient  //If this data not to be added in db
    private LocalDate dob;

    public int getId(){
        return ug_id;
    }

    public String getName(){
        return ug_name;
    }

    public LocalDate getAdmissiondate(){
        return admission_date;
    }

    public LocalDate getDob(){
        return dob;
    }

    public void setId(int ug_id){
        this.ug_id=ug_id;
    }

    public void setUg_name(String ug_name){
        this.ug_name=ug_name;
    }

    public void setDob(LocalDate dob){
        this.dob=dob;
    }

    public void setAdmission_date(LocalDate admission_date){
        this.admission_date=admission_date;
    }

    @Override
    public String toString() {
        return "Undergraduate{id=" + ug_id + ", name='" + ug_name + "', admissionDate=" + admission_date + "}";
    }
}
