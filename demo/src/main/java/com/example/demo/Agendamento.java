package com.example.demo;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
public class Agendamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 2, max = 100, message = "Nome deve ter entre 2 e 100 caracteres")
    private String nome;

    @NotBlank(message = "Telefone é obrigatório")
    @Pattern(regexp = "\\(\\d{2}\\)\\s\\d{4,5}-\\d{4}", message = "Formato de telefone inválido. Ex: (11) 91234-5678")
    private String telefone;

    @NotNull(message = "Horário é obrigatório")
    @Future(message = "Horário deve ser no futuro")
    private LocalDateTime horario;

    @NotBlank(message = "Serviço é obrigatório")
    private String servico;

    // Getters e Setters
}
