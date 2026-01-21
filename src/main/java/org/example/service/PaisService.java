package org.example.service;

import org.example.model.Pais;
import org.example.repository.PaisRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PaisService {

    private final PaisRepository paisRepository;

    public PaisService(PaisRepository paisRepository) {
        this.paisRepository = paisRepository;
    }

    // Crear país
    public Pais crearPais(Pais pais) {
        return paisRepository.save(pais);
    }

    // Buscar país por ID
    public Pais buscarPais(String id) {
        return paisRepository.findById(id).orElse(null);
    }

    // Buscar todos los países
    public List<Pais> buscarTodosPaises() {
        return paisRepository.findAll();
    }

    // Modificar país
    public Pais modificarPais(String id, Pais paisActualizado) {
        Optional<Pais> paisOptional = paisRepository.findById(id);
        if (paisOptional.isPresent()) {
            Pais paisExistente = paisOptional.get();

            if (paisActualizado.getNome() != null) {
                paisExistente.setNome(paisActualizado.getNome());
            }
            if (paisActualizado.getOrganizacion() != null) {
                paisExistente.setOrganizacion(paisActualizado.getOrganizacion());
            }
            if (paisActualizado.getPartidos() != null) {
                paisExistente.setPartidos(paisActualizado.getPartidos());
            }
            if (paisActualizado.getIdPresidente() != null) {
                paisExistente.setIdPresidente(paisActualizado.getIdPresidente());
            }

            return paisRepository.save(paisExistente);
        }
        return null;
    }

    // Eliminar país
    public boolean eliminarPais(String id) {
        if (paisRepository.existsById(id)) {
            paisRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // Eliminar todos los países
    public void eliminarTodosPaises() {
        paisRepository.deleteAll();
    }
}