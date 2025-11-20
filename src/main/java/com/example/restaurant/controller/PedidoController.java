package com.example.restaurant.controller;


import com.example.restaurant.entity.Pedido;
import com.example.restaurant.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
@CrossOrigin(origins = "*") // IMPORTANTE para Flutter
public class PedidoController {

    @Autowired
    private PedidoService service;

    @GetMapping
    public List<Pedido> listar() {
        return service.listar();
    }
    @PostMapping
    public ResponseEntity<Pedido> guardar(@Valid @RequestBody Pedido pedido) {
        return ResponseEntity.ok(service.guardar(pedido));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pedido> editar(@PathVariable Long id, @Valid @RequestBody Pedido pedido) {
        Pedido existente = service.obtenerPorId(id);
        if (existente != null) {
            // Actualizamos los datos
            pedido.setId(id);
            return ResponseEntity.ok(service.guardar(pedido));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}