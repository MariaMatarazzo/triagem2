package com.ger_Triagem.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class triagem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String data;
    private String nivelRisco;
    private String resultado;
    private String orientacao;

    @ManyToOne
    @JoinColumn(name = "paciente_id")
    private paciente paciente;

    @ManyToOne
    @JoinColumn(name = "profissional_id")
    private profissional profissional;

    @OneToOne(mappedBy = "triagem")
    private alerta alerta;
}
