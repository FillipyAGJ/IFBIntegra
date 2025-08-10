package com.ifb.integra.ifbintegra.integra.model;

import jakarta.persistence.*;

@Entity
public class AreaAtuacao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String descricao;

    @ManyToOne
    @JoinColumn(name = "docente_id")
    private Docente docente;
}
