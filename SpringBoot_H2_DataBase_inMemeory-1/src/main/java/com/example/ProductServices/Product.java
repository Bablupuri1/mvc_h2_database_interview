package com.example.ProductServices;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Product {

    @Id
    private int pid;
    private String pname;
    private Double pprice;

    public int getPid() {
        return pid;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public String getPname() {
        return pname;
    }

    public void setPname(String pname) {
        this.pname = pname;
    }

    public Double getPprice() {
        return pprice;
    }

    public void setPprice(Double pprice) {
        this.pprice = pprice;
    }

    public Product() {} // default constructor required

    public Product(int pid, String pname, Double pprice) {
        this.pid = pid;
        this.pname = pname;
        this.pprice = pprice;
    }
}
