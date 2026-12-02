package org.demo;

import jakarta.persistence.*;

@Entity
public class Branches {

    @Id
    private int b_id;
    private String b_name;
    private String b_code;
    private Faculty faculty;

    public Faculty getFaculty() {
        return faculty;
    }

    public void setFaculty(Faculty faculty) {
        this.faculty = faculty;
    }



    public int getId(){
        return b_id;
    }

    public String getName(){
        return b_name;
    }

    public String getBranchCode(){
        return b_code;
    }

    public void setId(int b_id){
        this.b_id=b_id;
    }

    public void setName(String b_name){
        this.b_name=b_name;
    }

    public void setBranchCode(String b_code){
        this.b_code=b_code;
    }

    @Override
    public String toString() {
        return "Branches{id=" + b_id + ", name='" + b_name + "', Branch code=" + b_code + "}";
    }
}

