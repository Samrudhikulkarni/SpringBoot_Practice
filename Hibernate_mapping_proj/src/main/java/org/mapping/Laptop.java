package org.mapping;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Laptop {

    @Id
    private int lid;
    private String brand;
    private String model;
    private int RAM;
//    @ManyToOne
//    @JoinColumn(name = "s_id")
//    private Student student;

    @ManyToMany(mappedBy = "laptop")
    private List<Student> student;

    public List<Student> getStudent() {
        return student;
    }

    public void setStudent(List<Student> student) {
        this.student = student;
    }
//    public Student getStudent() { return student; }
//    public void setStudent(Student student) { this.student = student; }

    public int getLid() {
        return lid;
    }

    public void setLid(int lid) {
        this.lid = lid;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getRAM() {
        return RAM;
    }


    public void setRAM(int RAM) {
        this.RAM = RAM;
    }



    @Override
    public String toString() {
        return "Laptop{" +
                "brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", RAM=" + RAM +
                '}';
    }


}
