package com.example.restaurant.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull; // Para cumplir con @Valid
import lombok.Data;

@Data
@Entity
@Table(name = "pedido")
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "El número de mesa es obligatorio")
    @Column(name = "numero_mesa")
    private String numeroMesa;

    // Relación con Cliente (Muchos pedidos pueden ser de un cliente)
    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    // Relación con Plato (Muchos pedidos pueden ser de un plato)
    @ManyToOne
    @JoinColumn(name = "plato_id", nullable = false)
    private Plato plato;
}