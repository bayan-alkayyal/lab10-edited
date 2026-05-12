package com.example.lab10.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class JobPost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id ;

    @NotEmpty(message = "Title is required")
    @Size(min = 5 , message = "Title must be more than 4 characters")
    private String title ;

    @NotEmpty(message = "Description is required")
    private String description ;

    @NotEmpty(message = "Location is required")
    private String location ;

    @NotNull(message = "Salary is required")
    @Positive
    private Double salary;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate postingDate ;

}
