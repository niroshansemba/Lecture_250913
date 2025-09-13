package com.example.demo;
import jakarta.persistence.Id;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.sql.Date;


@Data
@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor

public class Student {
    @Id
    private String indexno;
    private String name;
    private Date dob;
    private double gpa;
}
