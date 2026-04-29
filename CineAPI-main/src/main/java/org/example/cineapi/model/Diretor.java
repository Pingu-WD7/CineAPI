package org.example.cineapi.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@Entity
public class Diretor {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long idDiretor;

    private String nome;

    private String nacionalidade;

    private Integer idade;

    private String biografia;

    @OneToMany(mappedBy = "Diretor")
    private List<Filme> filme = new ArrayList<>();

    public Diretor(){}
}
