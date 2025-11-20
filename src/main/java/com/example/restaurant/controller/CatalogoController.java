package com.example.restaurant.controller;


import com.example.restaurant.entity.Cliente;
import com.example.restaurant.entity.Plato;
import com.example.restaurant.repository.ClienteRepository;
import com.example.restaurant.repository.PlatoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/catalogos")
@CrossOrigin(origins = "*")
public class CatalogoController {

    @Autowired
    private ClienteRepository clienteRepo;
    @Autowired
    private PlatoRepository platoRepo;

    @GetMapping("/clientes")
    public List<Cliente> listarClientes() { return clienteRepo.findAll(); }

    @GetMapping("/platos")
    public List<Plato> listarPlatos() { return platoRepo.findAll(); }
}