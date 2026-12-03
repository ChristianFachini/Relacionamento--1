package br.com.mi81.api_biblioteca.Entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "aluno")
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nome", length = 60, nullable = false)
    private String nome;

    @Column(name = "email", length = 30, nullable = false, unique = true)
    private String email;

    @Column(name = "fone", length = 20)
    private String telefone;

    @Column(name = "celular", length = 20)
    private String celular;

    @OneToMany(mappedBy = "aluno")
    private List<Emprestimo> emprestimos = new ArrayList<>();
}