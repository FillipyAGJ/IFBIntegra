package com.ifb.integra.ifbintegra.integra.model;

import jakarta.persistence.*;

@Entity
public class ProducaoTecnica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String descricao;
    private String ano;

    @ManyToOne
    @JoinColumn(name = "docente_id")
    private Docente docente;
}
