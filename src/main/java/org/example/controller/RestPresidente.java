package org.example.controller;

import org.example.model.Presidente;
import org.example.service.PresidenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mongodb/presidente")
public class RestPresidente {

    private final PresidenteService presidenteService;

    @Autowired
    public RestPresidente(PresidenteService presidenteService) {
        this.presidenteService = presidenteService;
    }

    // Crear presidente
    @PostMapping("/crear")
    public ResponseEntity<Presidente> crearPresidente(@RequestBody Presidente presidente) {
        Presidente nuevoPresidente = presidenteService.crearPresidente(presidente);
        return new ResponseEntity<>(nuevoPresidente, HttpStatus.CREATED);
    }

    // Buscar presidente por ID
    @GetMapping("/buscar/{id}")
    public ResponseEntity<Presidente> buscarPresidente(@PathVariable String id) {
        Presidente presidente = presidenteService.buscarPresidente(id);
        if (presidente == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(presidente);
    }

    // Listar todos los presidentes
    @GetMapping("/listar")
    public ResponseEntity<List<Presidente>> listarPresidentes() {
        List<Presidente> presidentes = presidenteService.buscarTodosPresidentes();
        return ResponseEntity.ok(presidentes);
    }

    // Modificar presidente
    @PutMapping("/modificar/{id}")
    public ResponseEntity<Presidente> modificarPresidente(@PathVariable String id, @RequestBody Presidente presidente) {
        Presidente presidenteModificado = presidenteService.modificarPresidente(id, presidente);
        if (presidenteModificado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(presidenteModificado);
    }

    // Eliminar presidente
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminarPresidente(@PathVariable String id) {
        boolean eliminado = presidenteService.eliminarPresidente(id);
        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}