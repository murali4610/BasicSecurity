package com.springsecurity.springsecurity.Entity;

public class Student {

    private Integer id;
    private String name;
    private double fee;

    public Student() {

    }

    public Student(Integer id, String name, double fee) {
        this.id = id;
        this.name = name;
        this.fee = fee;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getFee() {
        return fee;
    }

    public void setFee(double fee) {
        this.fee = fee;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", fee=" + fee +
                '}';
    }
}
