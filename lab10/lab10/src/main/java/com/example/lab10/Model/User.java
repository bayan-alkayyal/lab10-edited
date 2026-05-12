package com.example.lab10.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id ;

    @NotEmpty(message = "Name is required")
    @Size(min = 5)
    @Pattern(regexp = "^[a-zA-Z\\s]+$" , message = "Name must contain only characters")
    private String name ;

    @Email
    @Column(columnDefinition = "varchar(20) unique")
    private String email ;

    @NotEmpty(message = "Password is required")
    private String password ;

    @NotNull(message = "Age is required")
    @Min(22)
    private Integer age ;

    @NotEmpty(message = "Role is required")
    @Pattern(regexp = "^(job_Seeker|employer)$" , message = "Role must be either job seeker or employer")
    private String role ;
}
