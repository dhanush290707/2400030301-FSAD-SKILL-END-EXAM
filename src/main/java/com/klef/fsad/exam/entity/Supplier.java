package com.klef.fsad.exam.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "supplier")
public class Supplier {

    @Id
    @Column(name = "supplier_id")
    private int id;

    @Column(name = "supplier_name", length = 100)
    private String name;

    @Column(name = "supplier_description", length = 255)
    private String description;

    @Column(name = "supplier_date", length = 50)
    private String date;

    @Column(name = "supplier_status", length = 50)
    private String status;

    // Default Constructor
    public Supplier() {
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Supplier [id=" + id + ", name=" + name + ", description=" + description
                + ", date=" + date + ", status=" + status + "]";
    }
}
