package com.example.demo;

import com.example.demo.Agendamento;
import com.example.demo.AgendamentoRepository;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/agendamentos")
public class AgendamentoController {

    @Autowired
    private AgendamentoRepository repository;

    @PostMapping
    public Agendamento criarAgendamento(@RequestBody @Valid Agendamento agendamento) {
        return repository.save(agendamento);
    }

    @GetMapping
    public List<Agendamento> listarAgendamentos() {
        return repository.findAll();
    }
}
