package org.demo;

import jakarta.persistence.Embeddable;

@Embeddable   //Added because we are using this in differrnt class as param and is complex datatype
public class Faculty {

    private int f_id;
    private String name;
    private String allocated_branch;

    public int getF_id() {
        return f_id;
    }

    public void setF_id(int f_id) {
        this.f_id = f_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAllocated_branch() {
        return allocated_branch;
    }

    public void setAllocated_branch(String allocated_branch) {
        this.allocated_branch = allocated_branch;
    }

    @Override
    public String toString() {
        return "Faculty{" +
                "f_id=" + f_id +
                ", name='" + name + '\'' +
                ", allocated_branch='" + allocated_branch + '\'' +
                '}';
    }
}
