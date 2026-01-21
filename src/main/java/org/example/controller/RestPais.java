package org.example.controller;

import org.example.model.Pais;
import org.example.service.PaisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mongodb/pais")
public class RestPais {

    private final PaisService paisService;

    @Autowired
    public RestPais(PaisService paisService) {
        this.paisService = paisService;
    }

    // Crear país
    @PostMapping("/crear")
    public ResponseEntity<Pais> crearPais(@RequestBody Pais pais) {
        Pais nuevoPais = paisService.crearPais(pais);
        return new ResponseEntity<>(nuevoPais, HttpStatus.CREATED);
    }

    // Buscar país por ID
    @GetMapping("/buscar/{id}")
    public ResponseEntity<Pais> buscarPais(@PathVariable String id) {
        Pais pais = paisService.buscarPais(id);
        if (pais == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(pais);
    }

    // Listar todos los países
    @GetMapping("/listar")
    public ResponseEntity<List<Pais>> listarPaises() {
        List<Pais> paises = paisService.buscarTodosPaises();
        return ResponseEntity.ok(paises);
    }

    // Modificar país
    @PutMapping("/modificar/{id}")
    public ResponseEntity<Pais> modificarPais(@PathVariable String id, @RequestBody Pais pais) {
        Pais paisModificado = paisService.modificarPais(id, pais);
        if (paisModificado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(paisModificado);
    }

    // Eliminar país
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminarPais(@PathVariable String id) {
        boolean eliminado = paisService.eliminarPais(id);
        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}