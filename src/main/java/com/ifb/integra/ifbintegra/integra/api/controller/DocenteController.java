package com.ifb.integra.ifbintegra.integra.api.controller;

import com.ifb.integra.ifbintegra.integra.api.dto.DocenteResponse;
import com.ifb.integra.ifbintegra.integra.service.DocenteService;
import lombok.RequiredArgsConstructor;
import org.hibernate.query.Page;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.awt.print.Pageable;

@RestController
@RequestMapping("/api/docentes")
@RequiredArgsConstructor
public class DocenteController {
    private final DocenteService service;

    @GetMapping
    public Page<DocenteResponse> listar(
            @RequestParam(required = false) String query,
            @PageableDefault(size = 20, sort = "nome") Pageable pageable
    ) {
        return service.listar(query, pageable);
    }
}
