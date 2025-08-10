package com.ifb.integra.ifbintegra.integra.model;

import jakarta.persistence.*;

@Entity
public class FormacaoAcademica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String curso;
    private String instituicao;
    private String anoConclusao;

    @ManyToOne
    @JoinColumn(name = "docente_id")
    private Docente docente;

}
