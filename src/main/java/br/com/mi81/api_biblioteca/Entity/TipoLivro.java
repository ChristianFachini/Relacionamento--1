package br.com.mi81.api_biblioteca.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "tipo_livro")
public class TipoLivro {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nome", length = 30, nullable = false)
    private String nome;

    @Column(name = "data_registro",nullable = false)
    private LocalDate dataRegistro;

    @OneToMany(mappedBy = "assuntoId")
    private List<Livro> livros = new ArrayList<>();
}
