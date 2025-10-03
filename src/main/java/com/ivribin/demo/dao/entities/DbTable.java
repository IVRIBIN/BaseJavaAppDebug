package com.ivribin.demo.dao.entities;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "dbtable")
public class DbTable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    public String name;

    public DbTable(Long id, String name){
        this.id = id;
        this.name = name;

    }
    //геттеры, сеттеры
    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
}
