package com.example.connect.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Students {
    @Id
    private int rollno;
    private String name;
    private int tamil;
    private int english;
    private int maths;
    private int science;
    private int s_science;
}
