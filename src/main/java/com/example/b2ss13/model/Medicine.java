package com.example.b2ss13.model;

import jakarta.persistence.*;

@Entity
@Table(name = "medicines") // Giải quyết yêu cầu tên bảng số nhiều, viết thường
public class Medicine {

    @Id // Giải quyết lỗi "No identifier specified for entity"
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "unit")
    private String unit;

    public Medicine() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }
}