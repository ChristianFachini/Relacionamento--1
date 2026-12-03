package br.com.mi81.api_biblioteca.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.cglib.core.Local;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "livro")
public class Livro {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "titulo", length = 50, nullable = false)
    private String titulo;

    @Column(name = "autor", length = 50, nullable = false)
    private String autor;

    @ManyToOne
    @JoinColumn(name = "assunto_id")
    private TipoLivro assuntoId;

    @Column(name = "lancamento", nullable = false)
    private LocalDate lancamento;

    @Column(name = "copias")
    private Integer copias;

    @Column(name = "ISBN", length = 10)
    private String ISBN;

    @Column(name = "valor_pago", precision = 6, scale = 2)
    private BigDecimal valorPago;

    @OneToMany(mappedBy = "livro")
    private List<Emprestimo> emprestimos = new ArrayList<>();
}
