package com.ifb.integra.ifbintegra.integra.model;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
public class Docente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String campus;
    private String email;
    private String lattes;
    private String orcid;
    private String resumo;
    private String urlPagina;

    @OneToMany(mappedBy = "docente", cascade = CascadeType.ALL)
    private List<FormacaoAcademica> formacoes;

    @OneToMany(mappedBy = "docente", cascade = CascadeType.ALL)
    private List<AreaAtuacao> areasAtuacao;

    @OneToMany(mappedBy = "docente", cascade = CascadeType.ALL)
    private List<ProducaoBibliografica> producoesBibliograficas;

    @OneToMany(mappedBy = "docente", cascade = CascadeType.ALL)
    private List<ProducaoTecnica> producoesTecnicas;
}
